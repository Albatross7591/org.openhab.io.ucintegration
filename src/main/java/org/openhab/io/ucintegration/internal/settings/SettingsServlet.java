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

package org.openhab.io.ucintegration.internal.settings;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_CSS_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_FONTS_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_IMAGES_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_METADATA_CONFIG_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_METADATA_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_POPUP_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_REMOTE_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_SCRIPTS_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_VIEW_LIST_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_VIEW_TREENODE_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_VIEW_TREE_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.UTF_8;

import java.io.IOException;
import java.util.Collections;
import java.util.Objects;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.eclipse.jetty.http.HttpStatus;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.monitoring.EventMessages;
import org.openhab.io.ucintegration.internal.settings.controls.ListView;
import org.openhab.io.ucintegration.internal.settings.controls.Popup;
import org.openhab.io.ucintegration.internal.settings.controls.TreeView;
import org.openhab.io.ucintegration.internal.settings.data.HttpPostData;
import org.openhab.io.ucintegration.internal.settings.data.HttpResultData;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.event.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * {@link SettingsServlet} servlet for the integration configurator webpage
 * 
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
@WebServlet(name = "SettingsServlet", urlPatterns = INTEGRATION_SETTINGS_PATH + "/*")
@Component(service = HttpServlet.class) // , configurationPolicy = ConfigurationPolicy.OPTIONAL)
public class SettingsServlet extends HttpServlet {
    private static final long serialVersionUID = -1210354955091063207L;
    private final Logger logger = LoggerFactory.getLogger(SettingsServlet.class);

    public SettingsServlet() {
        logger.trace("SettingsServlet created: {}", INTEGRATION_SETTINGS_PATH);
    }

    @Activate
    protected void activate() {
        UcIntegrationServiceContext.getEventAdmin()
                .sendEvent(new Event(EventMessages.WEBSITE_READY, Collections.emptyMap()));
    }

    @Override
    protected void doGet(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response)
            throws ServletException, IOException {
        if (Objects.isNull(request)) {
            logger.warn("IntegrationServlet.service unexpectedly received a null request. Request not processed");
            return;
        }
        if (Objects.isNull(response)) {
            logger.warn("IntegrationServlet.service unexpectedly received a null response. Request not processed");
            return;
        }
        request = Objects.requireNonNull(request);
        response = Objects.requireNonNull(response);
        logger.trace("Settings servlet (GET) request: {}", request.getRequestURI());

        String path = Objects.requireNonNullElse(request.getRequestURI(), "");
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_CSS_PATH)) {
            Files.serveCssFile(path, response);
            return;
        }
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_IMAGES_PATH)) {
            Files.serveImageFile(path, response);
            return;
        }
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_FONTS_PATH)) {
            Files.serveFontFile(path, response);
            return;
        }
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_SCRIPTS_PATH)) {
            Files.serveScriptFile(path, response);
            return;
        }

        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_REMOTE_PATH)) {
            response.setCharacterEncoding(UTF_8);
            response.getWriter()
                    .write(Responses.getRemoteSetupPage(path.replace(INTEGRATION_SETTINGS_REMOTE_PATH, "")));
            return;
        }

        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_METADATA_PATH)) {
            response.setCharacterEncoding(UTF_8);
            response.getWriter().write(Responses.getMetadataPart(path.replace(INTEGRATION_SETTINGS_METADATA_PATH, "")));
            return;
        }
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_METADATA_CONFIG_PATH)) {
            response.setCharacterEncoding(UTF_8);
            response.getWriter().write(
                    Responses.getMetadataConfigPart(path.replace(INTEGRATION_SETTINGS_METADATA_CONFIG_PATH, "")));
            return;
        }
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_VIEW_TREE_PATH)) {
            response.setCharacterEncoding(UTF_8);
            response.getWriter()
                    .write(TreeView.buildTreeSection(path.replace(INTEGRATION_SETTINGS_VIEW_TREE_PATH, "")));
            return;
        }
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_VIEW_TREENODE_PATH)) {
            response.setCharacterEncoding(UTF_8);
            response.getWriter()
                    .write(TreeView.buildNodeMembersSection(path.replace(INTEGRATION_SETTINGS_VIEW_TREENODE_PATH, "")));
            return;
        }

        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_VIEW_LIST_PATH)) {
            response.setCharacterEncoding(UTF_8);
            response.getWriter()
                    .write(ListView.buildEntityListSection(path.replace(INTEGRATION_SETTINGS_VIEW_LIST_PATH, "")));
            return;
        }
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_POPUP_PATH)) {
            response.setCharacterEncoding(UTF_8);
            response.getWriter().write(Popup.buildPopup(path.replace(INTEGRATION_SETTINGS_POPUP_PATH, "")));
            return;
        }

        response.setCharacterEncoding(UTF_8);
        response.getWriter().write(Responses.getDefaultPage());
    }

    @Override
    protected void doPost(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response)
            throws ServletException, IOException {
        if (Objects.isNull(request)) {
            logger.warn("IntegrationServlet.service unexpectedly received a null request. Request not processed");
            return;
        }
        if (Objects.isNull(response)) {
            logger.warn("IntegrationServlet.service unexpectedly received a null response. Request not processed");
            return;
        }
        request = Objects.requireNonNull(request);
        response = Objects.requireNonNull(response);

        logger.trace("Settings servlet received (POST): parameters: {}", Utils.mapToString(request.getParameterMap()));

        String path = Objects.requireNonNullElse(request.getRequestURI(), "");
        if (path.toLowerCase().startsWith(INTEGRATION_SETTINGS_REMOTE_PATH)) {
            HttpResultData result = Actions.doActionRemote(request, response);
            if (result.getCode().equals(HttpStatus.OK_200)) {
                response.setCharacterEncoding(UTF_8);
                response.getWriter().write(result.getPage());
            }
            return;
        } else if (Objects.nonNull(request.getParameter(HttpPostData.Parameters.ACTION))) {
            HttpResultData result = Actions.doAction(request, response);
            if (result.getCode().equals(HttpStatus.OK_200)) {
                response.setCharacterEncoding(UTF_8);
                response.getWriter().write(result.getPage());
            }
            return;
        }
    }

    @Override
    protected void doHead(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doPut(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doDelete(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response)
            throws ServletException, IOException {
    }
}
