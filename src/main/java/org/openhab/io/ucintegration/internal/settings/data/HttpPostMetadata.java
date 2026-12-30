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
package org.openhab.io.ucintegration.internal.settings.data;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.ITEM_TREE;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.Metadata;
import org.openhab.core.items.MetadataKey;
import org.openhab.io.ucintegration.internal.config.ConfigStore;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataParameterNames;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataValues;
import org.openhab.io.ucintegration.internal.settings.page.Templates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;

/**
 * metadata posted by integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class HttpPostMetadata {
    private String itemId = "";
    private String value = "";
    private String activeView = "";
    private HashMap<String, Object> config = new HashMap<>();

    public HttpPostMetadata(HttpServletRequest request) {
        activeView = Objects.requireNonNullElse(request.getParameter(HttpPostParameters.ACTIVE_VIEW), "");
        itemId = Objects.requireNonNullElse(request.getParameter(HttpPostParameters.ITEM_ID), "");
        final String configtype = Objects.requireNonNullElse(request.getParameter(HttpPostParameters.CONFIG_TYPE), "");
        final String customName = Objects.requireNonNullElse(request.getParameter(HttpPostParameters.CUSTOM_NAME), "");
        final EntityType entityType = EntityType
                .parse(Objects.requireNonNullElse(request.getParameter(HttpPostParameters.ENTITY_TYPE_ID), ""));
        final String deviceClass = Objects.requireNonNullElse(request.getParameter(HttpPostParameters.DEVICE_CLASS_ID),
                "");
        final String mediaClass = Objects.requireNonNullElse(request.getParameter(HttpPostParameters.MEDIA_CLASS_ID),
                "");
        final String[] features = request.getParameterValues(HttpPostParameters.FEATURE);
        final String[] selectedOptions = request.getParameterValues(HttpPostParameters.SELECTED_OPTION);

        value = MetadataParameterNames.Values.ERROR;
        switch (MetadataValues.parse(configtype)) {
            case MetadataValues.GROUP:
                if (!entityType.equals(EntityType.OTHER)) {
                    value = MetadataParameterNames.Values.GROUP;
                    config.put(MetadataParameterNames.ConfigKeys.TYPE, entityType);
                }
                break;
            case MetadataValues.MEMBER:
                value = MetadataParameterNames.Values.MEMBER;
                break;
            case MetadataValues.EXCLUDE:
                value = MetadataParameterNames.Values.EXCLUDE;
                break;
            case MetadataValues.NONE:
                if (!entityType.equals(EntityType.OTHER)) {
                    value = entityType.toString();
                }
                break;
            default:
                break;
        }
        if (!customName.isEmpty()) {
            config.put(MetadataParameterNames.ConfigKeys.NAME, customName);
        }
        if (!deviceClass.isEmpty()) {
            config.put(MetadataParameterNames.ConfigKeys.DEVICE, deviceClass);
        }
        if (!mediaClass.isEmpty()) {
            config.put(MetadataParameterNames.ConfigKeys.MEDIA_CLASS, mediaClass);
        }
        if (Objects.nonNull(features)) {
            config.put(MetadataParameterNames.ConfigKeys.FEATURES, String.join(",", features));
        }
        if (Objects.nonNull(selectedOptions)
                && !Arrays.asList(selectedOptions).contains(Templates.Texts.SELECT_OPTIONS_ALL)) {
            config.put(MetadataParameterNames.ConfigKeys.SELECTED_OPTIONS, String.join(",", selectedOptions));
        }

        config.putAll(request.getParameterMap().entrySet().stream()
                .filter(e -> !HttpPostParameters.allFields().contains(e.getKey()) && Objects.nonNull(e.getValue())
                        && !e.getValue()[0].isEmpty())
                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue()[0])));
    }

    public String getItemId() {
        return itemId;
    }

    public String getHideView() {
        if (!activeView.equals(ITEM_TREE)) {
            return Templates.Visible.VIEW_ITEM_TREE;
        } else {
            return Templates.Visible.VIEW_ENTITY_LIST;
        }
    }

    public Metadata getMetadata() {
        return new Metadata(new MetadataKey(ConfigStore.getNamespace(), itemId), value, config);
    }

    public Boolean isGroup() {
        return (value.equals(MetadataParameterNames.Values.GROUP));
    }

    public Boolean isMember() {
        return (value.equals(MetadataParameterNames.Values.MEMBER));
    }

    public Boolean isEntity() {
        return (!value.equals(MetadataParameterNames.Values.GROUP)
                && !value.equals(MetadataParameterNames.Values.MEMBER)
                && !value.equals(MetadataParameterNames.Values.EXCLUDE)
                && !value.equals(MetadataParameterNames.Values.ERROR));
    }
}
