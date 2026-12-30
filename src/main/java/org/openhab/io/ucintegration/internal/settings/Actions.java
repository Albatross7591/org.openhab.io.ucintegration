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

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jetty.http.HttpStatus;
import org.openhab.core.items.Metadata;
import org.openhab.io.ucintegration.internal.config.SaveConfig;
import org.openhab.io.ucintegration.internal.connection.ManualDriverRegistration;
import org.openhab.io.ucintegration.internal.examples.ExampleModelStructure;
import org.openhab.io.ucintegration.internal.monitoring.UpdateFunctions;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataParameterNames;
import org.openhab.io.ucintegration.internal.remote.RemoteFactory;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;
import org.openhab.io.ucintegration.internal.settings.data.HttpPostData;
import org.openhab.io.ucintegration.internal.settings.data.HttpPostMetadata;
import org.openhab.io.ucintegration.internal.settings.data.HttpResultData;
import org.openhab.io.ucintegration.internal.settings.page.Builder;
import org.openhab.io.ucintegration.internal.settings.page.Templates;

/**
 * handles actions request by the integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Actions {
    public static final HttpResultData doAction(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String actionParameter = request.getParameter(HttpPostData.Parameters.ACTION);
        if (Objects.isNull(actionParameter)) {
            return new HttpResultData("Not a valid action", HttpStatus.METHOD_NOT_ALLOWED_405);
        }

        actionParameter = Objects.requireNonNull(actionParameter);
        switch (actionParameter) {
            case HttpPostData.Actions.ADD_ITEM_LINK:
                addItemLink(new HttpPostData(request));
                return new HttpResultData("Metadata added");
            case HttpPostData.Actions.DELETE_METADATA:
                deleteMetadata(new HttpPostData(request));
                return new HttpResultData("Metadata deleted");
            case HttpPostData.Actions.INSTALL_INTEGRATION:
                final HttpPostData data = new HttpPostData(request);
                final String remoteId = data.getRemoteId();
                final String pincode = data.getPincode();

                final RemoteHandler remote = RemoteFactory.getRemote(remoteId);

                if (Objects.isNull(remote)) {
                    return new HttpResultData("Unknown remote", HttpStatus.BAD_REQUEST_400);
                } else if (remote.hasApiKey()) {
                    ManualDriverRegistration.startRegistration(remoteId, remote.getApiKey());
                    return new HttpResultData("Driver registration done");
                } else if (pincode.length() == 4) {
                    ManualDriverRegistration.startRegistration(remoteId, pincode);
                    return new HttpResultData("Driver registration done");
                }
                return new HttpResultData("Not a valid pincode", HttpStatus.BAD_REQUEST_400);
            case HttpPostData.Actions.SAVE_METADATA:
                return new HttpResultData(saveMetadata(new HttpPostMetadata(request)));
            case HttpPostData.Actions.SHOW_EXAMPLES:
                String result = "Examples removed";
                final Boolean showExamples = Boolean.parseBoolean(new HttpPostData(request).data);
                ExampleModelStructure.deleteModelStructure(); // delete also when showing (to get a clean start)
                if (showExamples) {
                    ExampleModelStructure.buildModelStructure();
                    result = "Examples build";
                }
                SaveConfig.setExamplesVisible(showExamples);
                return new HttpResultData(result);
            case HttpPostData.Actions.DARK_MODE:
                final Boolean darkMode = Boolean.parseBoolean(new HttpPostData(request).data);
                SaveConfig.setDarkMode(darkMode);
                return new HttpResultData("Darkmode changed");
            default:
                return new HttpResultData("Not a valid action", HttpStatus.METHOD_NOT_ALLOWED_405);

        }
    }

    public static final HttpResultData doActionRemote(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String actionParameter = request.getParameter(HttpPostData.Parameters.ACTION);
        Map<String, String> properties = new HashMap<>();

        if (Objects.isNull(actionParameter)) {
            return new HttpResultData("Not a valid action", HttpStatus.METHOD_NOT_ALLOWED_405);
        }

        actionParameter = Objects.requireNonNull(actionParameter);
        switch (actionParameter) {
            case HttpPostData.Actions.ADD_ITEM_LINK:
                addItemLink(new HttpPostData(request));
                return new HttpResultData("Metadata added");
            case HttpPostData.Actions.DELETE_METADATA:
                deleteMetadata(new HttpPostData(request));
                return new HttpResultData("Metadata deleted");
            case HttpPostData.Actions.SAVE_METADATA:
                HttpPostMetadata postMetadata = new HttpPostMetadata(request);

                if (MetadataFunctions.itemHasIntegrationMetadata(postMetadata.getItemId())) {
                    final Metadata oldMetadata = MetadataFunctions.updateMetadata(postMetadata.getMetadata());
                    UpdateFunctions.processUpdatedMetadata(oldMetadata, postMetadata.getMetadata());
                    properties.put(Templates.Tags.SHOW_MESSAGE_ACTION, String.format("showMessage('%s', 'info');",
                            "Metadata updated for item " + ItemFunctions.getItemName(postMetadata.getItemId())));
                } else {
                    MetadataFunctions.addMetadata(postMetadata.getMetadata());
                    UpdateFunctions.processNewMetadata(postMetadata.getMetadata());
                    properties.put(Templates.Tags.SHOW_MESSAGE_ACTION, String.format("showMessage('%s', 'info');",
                            "Metadata added to item " + ItemFunctions.getItemName(postMetadata.getItemId())));
                }

                String page = "";
                page += Builder.buildPagePart(Templates.REMOTE_HEADER, properties);
                page += Builder.fillAttributes(
                        Builder.fillSections(Builder.getTemplate(Templates.REMOTE_BODY_ENTITY_LIST)), properties);
                page += Builder.getTemplate(Templates.REMOTE_FOOTER);
                return new HttpResultData(Builder.clearTags(page));
            default:
                return new HttpResultData("Not a valid action", HttpStatus.METHOD_NOT_ALLOWED_405);

        }
    }

    private static final void addItemLink(HttpPostData postData) {
        HashMap<String, Object> config = new HashMap<>();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, postData.getFeature());
        MetadataFunctions.addMetadata(postData.getItemId(), MetadataParameterNames.Values.MEMBER, config);
    }

    private static final String saveMetadata(HttpPostMetadata postMetadata) {
        if (MetadataFunctions.itemHasIntegrationMetadata(postMetadata.getItemId())) {
            final Metadata oldMetadata = MetadataFunctions.updateMetadata(postMetadata.getMetadata());
            UpdateFunctions.processUpdatedMetadata(oldMetadata, postMetadata.getMetadata());
            return Responses.getPageWithItem(postMetadata.getItemId(), postMetadata.getHideView(),
                    "Metadata updated for item " + ItemFunctions.getItemName(postMetadata.getItemId()));
        } else {
            MetadataFunctions.addMetadata(postMetadata.getMetadata());
            UpdateFunctions.processNewMetadata(postMetadata.getMetadata());
            return Responses.getPageWithItem(postMetadata.getItemId(), postMetadata.getHideView(),
                    "Metadata added to item " + ItemFunctions.getItemName(postMetadata.getItemId()));
        }
    }

    private static final void deleteMetadata(HttpPostData postData) {
        Metadata oldMetadata = MetadataFunctions.deleteMetadata(postData.getItemId());
        if (Objects.nonNull(oldMetadata)) {
            UpdateFunctions.processRemovedMetadata(oldMetadata);
        }
    }
}
