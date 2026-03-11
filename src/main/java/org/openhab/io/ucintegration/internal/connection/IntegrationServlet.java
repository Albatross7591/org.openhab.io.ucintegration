/*
 * Copyright (c) 2010-2025 Contributors to the openHAB project
 *
 * See the NOTICE file(s) distributed with this work for additional
 * information.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package org.openhab.io.ucintegration.internal.connection;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_IMAGE_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_VOICE_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_WS_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.WS_PROTOCOL;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Collections;
import java.util.Objects;
import java.util.Optional;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.eclipse.jetty.websocket.servlet.ServletUpgradeRequest;
import org.eclipse.jetty.websocket.servlet.ServletUpgradeResponse;
import org.eclipse.jetty.websocket.servlet.WebSocketCreator;
import org.eclipse.jetty.websocket.servlet.WebSocketServlet;
import org.eclipse.jetty.websocket.servlet.WebSocketServletFactory;
import org.openhab.core.library.items.ImageItem;
import org.openhab.core.types.State;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.monitoring.EventMessages;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceCommandResults;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.event.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * {@link IntegrationServlet} servlet to register http endpoint (/uc) for UC integration
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
@WebServlet(name = "IntegrationServlet", urlPatterns = { INTEGRATION_WS_PATH, INTEGRATION_IMAGE_PATH + "/*",
        INTEGRATION_VOICE_PATH + "/*" })
@Component(service = HttpServlet.class)
public class IntegrationServlet extends WebSocketServlet {

    private static final long serialVersionUID = -1210354995091063207L;
    private final Logger logger = LoggerFactory.getLogger(IntegrationServlet.class);

    public IntegrationServlet() {
        final String wsUrl = WS_PROTOCOL + UcIntegrationServiceContext.getOpenhabAddress() + INTEGRATION_WS_PATH;
        logger.info("UC Remote integration service websocket for Remote created: {}", wsUrl);
    }

    @Activate
    protected void activate() {
    }

    @Modified
    protected void modified() {
    }

    @Deactivate
    protected void deactivate() {
    }

    @Override
    protected void service(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response)
            throws ServletException, IOException, IllegalArgumentException {
        if (Objects.isNull(request)) {
            logger.warn("IntegrationServlet.service unexpectedly received a null request. Request not processed");
            return;
        }
        request = Objects.requireNonNull(request);
        final String path = Objects.requireNonNullElse(request.getRequestURI(), "");

        if (path.equalsIgnoreCase(INTEGRATION_WS_PATH)) { // WebSocket
            if (Objects.nonNull(response)) {
                super.service(request, response);
            }
            return;
        }
        response = Objects.requireNonNull(response);
        if (path.toLowerCase().startsWith(INTEGRATION_IMAGE_PATH)) { // convert images
            final String itemId = path.replace(INTEGRATION_IMAGE_PATH, "").split("/")[1];
            final Optional<ImageItem> imageItem = Optional.ofNullable((ImageItem) ItemFunctions.getItemById(itemId));
            if (imageItem.isEmpty()) {
                return;
            }
            final State imageState = imageItem.get().getState();
            final String[] encodedString = imageState.toFullString().split(",");
            final byte[] decodedBytes = Base64.getDecoder().decode(encodedString[1]);
            final Optional<BufferedImage> sourceImage = Optional
                    .ofNullable(ImageIO.read(new ByteArrayInputStream(decodedBytes)));
            if (sourceImage.isPresent()) {
                ImageIO.write(sourceImage.get(), "jpeg", response.getOutputStream());
            } else {
                ImageIO.write(new BufferedImage(420, 420, BufferedImage.TYPE_INT_RGB), "jpeg",
                        response.getOutputStream());
            }
            // code for resizing images:
            // Image scaledImage;
            // Integer sizeLarge = 420;
            // Integer sizeMedium = 100;
            // Integer sizeSmall = 60;

            // if (sourceImage.getHeight() > sourceImage.getWidth()){
            // scaledImage = sourceImage.getScaledInstance(-1,sizeLarge, Image.SCALE_SMOOTH);
            // } else {
            // scaledImage = sourceImage.getScaledInstance(sizeLarge, -1, Image.SCALE_SMOOTH);
            // }

            // BufferedImage bufferedScaledImage = new BufferedImage(scaledImage.getWidth(null),
            // scaledImage.getHeight(null), BufferedImage.TYPE_INT_RGB);
            // bufferedScaledImage.getGraphics().drawImage(scaledImage, 0, 0, null);
            // ImageIO.write(bufferedScaledImage, "jpeg", resp.getOutputStream());
        }
        if (path.toLowerCase().startsWith(INTEGRATION_VOICE_PATH)) { // convert images
            final Long resultId = Long.valueOf(path.replace(INTEGRATION_VOICE_PATH + "/", "").split("\\.")[0]);
            VoiceCommandResults.serveResultInAudio(resultId, response);
        }
    }

    @Override
    public void configure(@Nullable WebSocketServletFactory factory) {
        logger.debug("Uc integration websocket is available on ws://{}/{}",
                UcIntegrationServiceContext.getOpenhabAddress(), INTEGRATION_WS_PATH);

        if (Objects.nonNull(factory)) {
            factory.getPolicy().setIdleTimeout(15000);
            factory.setCreator(new IntegrationWebSocketCreator());
            factory.register(IntegrationSocket.class);
            UcIntegrationServiceContext.getEventAdmin()
                    .sendEvent(new Event(EventMessages.WEBSOCKET_READY, Collections.emptyMap()));
        }
    }

    public static class IntegrationWebSocketCreator implements WebSocketCreator {

        public IntegrationWebSocketCreator() {
        }

        @Override
        public Object createWebSocket(@Nullable ServletUpgradeRequest req, @Nullable ServletUpgradeResponse resp) {
            return new IntegrationSocket();
        }
    }
}
