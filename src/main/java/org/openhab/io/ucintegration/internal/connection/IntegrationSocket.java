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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.THREAD_POOL_NAME;

import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jetty.websocket.api.RemoteEndpoint;
import org.eclipse.jetty.websocket.api.Session;
import org.eclipse.jetty.websocket.api.annotations.OnWebSocketClose;
import org.eclipse.jetty.websocket.api.annotations.OnWebSocketConnect;
import org.eclipse.jetty.websocket.api.annotations.OnWebSocketError;
import org.eclipse.jetty.websocket.api.annotations.OnWebSocketMessage;
import org.eclipse.jetty.websocket.api.annotations.WebSocket;
import org.openhab.core.common.ThreadPoolManager;
import org.openhab.io.ucintegration.internal.remote.RemoteFactory;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;
import org.openhab.io.ucintegration.internal.uc.message.MessageBase;
import org.openhab.io.ucintegration.internal.uc.message.MessageKind;
import org.openhab.io.ucintegration.internal.uc.message.response.AuthenticationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.unfoldedcircle.integration.UcrIntegrationVoice.IntegrationMessage;

/**
 * The {@link IntegrationSocket} is responsible for websocket communication with UC Remote(s).
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
@WebSocket(maxIdleTime = Integer.MAX_VALUE)
public class IntegrationSocket {

    private final Logger logger = LoggerFactory.getLogger(IntegrationSocket.class);

    /** The scheduler to use to schedule event processing */
    private final ScheduledExecutorService scheduler = ThreadPoolManager.getScheduledPool(THREAD_POOL_NAME);

    public IntegrationSocket() {
    }

    @OnWebSocketMessage
    public void onMessage(Session session, String messageJson) throws IOException {
        final RemoteHandler remote = RemoteFactory.createRemote(session);
        remote.setStandbyMode(false);

        logger.debug("Received from {} message {}", remote.getId(), messageJson);
        final MessageBase message = new MessageBase(messageJson);
        switch (message.kind) {
            case MessageKind.EVENT:
                scheduler.execute(() -> EventHandler.processEventMessage(remote, messageJson));
                break;
            case MessageKind.REQUEST:
                // scheduler.execute(() -> RequestHandler.processRequestMessage(remote, messageJson));
                RequestHandler.processRequestMessage(remote, messageJson);
                break;
            case MessageKind.RESPONSE:
                break;
            default:
                logger.warn("Unknown message type from {}. Details: {}", remote.getRemoteAddress(), messageJson);
                break;
        }
    }

    @OnWebSocketMessage
    public void onMessage(Session session, byte[] buffer, int offset, int length) {
        // Handles binary
        logger.trace("Received binary data from {} ", session.getRemoteAddress());
        final RemoteHandler remote = RemoteFactory.createRemote(session);
        try {
            IntegrationMessage msg = IntegrationMessage.parseFrom(buffer);
            remote.processIntegrationMessage(msg);
        } catch (Exception e) {
            logger.warn("{} encountered an exception while parsing voice command integration message",
                    session.getRemoteAddress().toString(), e);
        }
    }

    @OnWebSocketConnect
    public void onConnect(Session session) throws IOException {
        logger.debug("Request from {}", session.getRemoteAddress().getHostString());
        final AuthenticationResponse response = new AuthenticationResponse();
        logger.debug("Response to {} message {}", session.getRemoteAddress().getHostString(), response.toJson());
        final RemoteEndpoint target = session.getRemote();
        try {
            target.sendString(response.toJson());
        } catch (IOException e) {
            logger.error("{} encountered an error while sending authentication message",
                    session.getRemoteAddress().toString(), e);
        }

        logger.trace("Connected to {}", session.getRemoteAddress().getHostString());
        RemoteFactory.createRemote(session);
    }

    public void disconnect() {
    }

    @OnWebSocketClose
    public void onClose(Session session, int status, String reason) {
        logger.trace("Disconnected from {}", session.getRemoteAddress().getHostString());
    }

    @OnWebSocketError
    public void onError(Session session, Throwable error) {
        logger.error("Websocker error", error);
    }
}
