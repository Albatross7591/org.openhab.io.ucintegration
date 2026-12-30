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
package org.openhab.io.ucintegration.internal.settings.page;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.RESOURCE_TEMPLATES;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.io.ucintegration.internal.UcIntegrationService;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingMetadata;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.settings.Responses;
import org.openhab.io.ucintegration.internal.settings.controls.Dropdown;
import org.openhab.io.ucintegration.internal.settings.controls.ListView;
import org.openhab.io.ucintegration.internal.settings.controls.TreeView;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchDeviceClass;

/**
 * build pageparts for integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Builder {
    private static Map<String, String> templates = new HashMap<>();

    public static final String buildPagePart(String template, Map<String, String> properties) {
        return clearTags(fillAttributes(getTemplate(template), properties));
    }

    public static final String buildPagePart(String template, Map<String, Object> values,
            Map<String, String> properties) {
        return clearTags(fillAttributes(fillControls(getTemplate(template), values), properties));
    }

    public static final String buildPagePart(String template, @Nullable MappingData mappingData,
            Map<String, String> properties) {
        return clearTags(fillAttributes(fillSections(getTemplate(template), mappingData), properties));
    }

    public static final String buildPagePart(String template, MappingData mappingData, Map<String, Object> values,
            Map<String, String> properties) {
        return clearTags(
                fillAttributes(fillControls(fillSections(getTemplate(template), mappingData), values), properties));
    }

    public static final String clearTags(String page) {
        // clear remaining tags
        if (page.contains("~{")) {
            return page.replaceAll("\\Q~{\\E[^~]*}", "");
        } else {
            return page;
        }
    }

    public static final String getTemplate(String template) {
        if (templates.containsKey(template)) {
            return templates.getOrDefault(template, "");
        }

        String content = "";

        final String file = String.format("%s/%s.html", RESOURCE_TEMPLATES, template);
        ClassLoader cl = UcIntegrationService.class.getClassLoader();
        if (Objects.nonNull(cl)) {
            try (InputStream inputStream = cl.getResourceAsStream(file)) {
                if (Objects.nonNull(inputStream)) {
                    content = new BufferedReader(new InputStreamReader(inputStream)).lines()
                            .collect(Collectors.joining("\n"));
                    templates.put(template, content);
                }
            } catch (IOException ignore) {
            }
        }
        return content;
    }

    public static final String fillPage(String page) {
        String result = "";

        return result;
    }

    public static final String fillAttributes(String page, Map<String, String> properties) {
        if (!page.contains("~{")) {
            // no replacement necessary
            return page;
        }
        return fill(page, properties);
    }

    public static final String fillControls(String page, Map<String, Object> values) {
        Map<String, String> controls = new HashMap<>();
        if (page.contains(String.format("~{%s}", Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_FOR_ITEM))
                && values.containsKey(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_FOR_ITEM)) {
            controls.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_FOR_ITEM,
                    Dropdown.buildEntityDropdown(values));
        }
        if (page.contains(String.format("~{%s}", Templates.Controls.CONTROL_DROPDOWN_DEVICE_COVER))
                && values.containsKey(Templates.Controls.CONTROL_DROPDOWN_DEVICE_COVER)) {
            controls.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_COVER, Dropdown.buildDeviceClassCoverDropdown(
                    (CoverDeviceClass) values.get((Templates.Controls.CONTROL_DROPDOWN_DEVICE_COVER))));
        }
        if (page.contains(String.format("~{%s}", Templates.Controls.CONTROL_DROPDOWN_DEVICE_MEDIAPLAYER))
                && values.containsKey(Templates.Controls.CONTROL_DROPDOWN_DEVICE_MEDIAPLAYER)) {
            controls.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_MEDIAPLAYER,
                    Dropdown.buildDeviceClassMediaplayerDropdown((MediaplayerDeviceClass) values
                            .get((Templates.Controls.CONTROL_DROPDOWN_DEVICE_MEDIAPLAYER))));
        }
        if (page.contains(String.format("~{%s}", Templates.Controls.CONTROL_DROPDOWN_DEVICE_NUMBER))
                && values.containsKey(Templates.Controls.CONTROL_DROPDOWN_DEVICE_NUMBER)) {
            controls.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_NUMBER, Dropdown.buildDeviceClassNumberDropdown(
                    (NumberDeviceClass) values.get((Templates.Controls.CONTROL_DROPDOWN_DEVICE_NUMBER))));
        }
        if (page.contains(String.format("~{%s}", Templates.Controls.CONTROL_DROPDOWN_DEVICE_SENSOR))
                && values.containsKey(Templates.Controls.CONTROL_DROPDOWN_DEVICE_SENSOR)) {
            controls.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_SENSOR, Dropdown.buildDeviceClassSensorDropdown(
                    (SensorDeviceClass) values.get((Templates.Controls.CONTROL_DROPDOWN_DEVICE_SENSOR))));
        }
        if (page.contains(String.format("~{%s}", Templates.Controls.CONTROL_DROPDOWN_DEVICE_SWITCH))
                && values.containsKey(Templates.Controls.CONTROL_DROPDOWN_DEVICE_SWITCH)) {
            controls.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_SWITCH, Dropdown.buildDeviceClassSwitchDropdown(
                    (SwitchDeviceClass) values.get((Templates.Controls.CONTROL_DROPDOWN_DEVICE_SWITCH))));
        }
        if (page.contains(String.format("~{%s}", Templates.Controls.CONTROL_DROPDOWN_FEATURES_FOR_ITEM))
                && values.containsKey(Templates.Controls.CONTROL_DROPDOWN_FEATURES_FOR_ITEM)) {
            controls.put(Templates.Controls.CONTROL_DROPDOWN_FEATURES_FOR_ITEM,
                    Dropdown.buildFeaturesDropdown(
                            String.valueOf(values.get((Templates.Controls.CONTROL_DROPDOWN_FEATURES_FOR_ITEM))),
                            (EntityFeatures) values.get((Templates.Controls.CONTROL_DROPDOWN_FEATURES_VALUE))));
        }

        String result = page;
        for (Map.Entry<String, String> control : controls.entrySet()) {
            result = result.replaceAll(java.util.regex.Pattern.quote(String.format("~{%s}", control.getKey())),
                    control.getValue());
        }
        return result;
    }

    public static final String fillSections(String page) {
        return fillSections(page, null);
    }

    public static final String fillSections(String page, @Nullable MappingData mappingData) {
        Map<String, String> sections = new HashMap<>();
        if (page.contains(String.format("~{%s}", Templates.Sections.REMOTES))) {
            sections.put(Templates.Sections.REMOTES, Sections.buildRemotesSection());
        }
        if (page.contains(String.format("~{%s}", Templates.Sections.ENTITIES_LIST))) {
            sections.put(Templates.Sections.ENTITIES_LIST, ListView.buildEntityListSection());
        }
        if (page.contains(String.format("~{%s}", Templates.Sections.ITEMS_TREE))) {
            sections.put(Templates.Sections.ITEMS_TREE, TreeView.buildTreeSection());
        }
        if (Objects.nonNull(mappingData) && page.contains(String.format("~{%s}", Templates.Sections.METADATA))) {
            sections.put(Templates.Sections.METADATA, Responses.getMetadataPart(mappingData.getId()));
        }
        if (Objects.nonNull(mappingData) && page.contains(String.format("~{%s}", Templates.Sections.ENTITY_CONFIG))) {
            sections.put(Templates.Sections.ENTITY_CONFIG, Sections.buildConfigSection(mappingData));
        }
        if (Objects.nonNull(mappingData) && page.contains(String.format("~{%s}", Templates.Sections.ENTITY_FEATURES))) {
            sections.put(Templates.Sections.ENTITY_FEATURES, Sections.buildFeaturesSection(mappingData));
        }
        if (Objects.nonNull(mappingData) && page.contains(String.format("~{%s}", Templates.Sections.ENTITY_COMMANDS))) {
            sections.put(Templates.Sections.ENTITY_COMMANDS, Sections.buildCommandsSection(mappingData));
        }
        if (Objects.nonNull(mappingData) && page.contains(String.format("~{%s}", Templates.Sections.ENTITY_OPTIONS))) {
            sections.put(Templates.Sections.ENTITY_OPTIONS, Sections.buildOptionsSection(mappingData));
        }

        return fill(page, sections);
    }

    public static final String buildLinkedItem(MappingBase mappingBase) {
        return buildLinkedItem(mappingBase.getId(), mappingBase.getItemLabel(), Builder.getIcon(mappingBase));
    }

    public static final String buildLinkedItem(Item item) {
        return buildLinkedItem(item.getName(), Objects.requireNonNullElse(item.getLabel(), item.getName()),
                Builder.getIcon(item));
    }

    public static final String buildLinkedItem(String itemId, String itemName, @Nullable String icon) {
        Map<String, String> itemproperties = new HashMap<>();
        itemproperties.put(Templates.Tags.ID, itemId);
        itemproperties.put(Templates.Tags.NAME, itemName);
        if (Objects.nonNull(icon)) {
            itemproperties.put(Templates.Tags.ICON, icon);
        }
        return clearTags(Builder.buildPagePart(Templates.CONTROL_ITEM_LINKED, itemproperties));
    }

    public static final String buildListLinkedItems(Set<MappingData> listMappingData) {
        String listLinkedItems = "";
        for (MappingData mappingData : listMappingData) {
            listLinkedItems += Builder.buildLinkedItem(mappingData);
        }
        return listLinkedItems;
    }

    public static final String buildListLinkedItems(List<Item> items) {
        String listLinkedItems = "";
        for (Item item : items) {
            listLinkedItems += Builder.buildLinkedItem(item);
        }
        return listLinkedItems;
    }

    public static final String buildListNames(Set<MappingData> listMappingData) {
        HashSet<String> parentNames = new HashSet<>();
        for (MappingData mappingData : listMappingData) {
            parentNames.add(mappingData.getItemLabel());
        }
        return String.join(", ", parentNames);
    }

    public static final String buildListNames(List<Item> items) {
        HashSet<String> parentNames = new HashSet<>();
        for (Item item : items) {
            parentNames.add(ItemFunctions.getItemName(item));
        }
        return String.join(", ", parentNames);
    }

    private static final String fill(String page, Map<String, String> properties) {
        if (!page.contains("~{")) {
            // no replacement necessary
            return page;
        }

        String result = page;
        for (Map.Entry<String, String> property : properties.entrySet()) {
            result = result.replaceAll(java.util.regex.Pattern.quote(String.format("~{%s}", property.getKey())),
                    getValue(properties, property.getKey()));
        }
        return result;
    }

    public static final String getIcon(Item item) {
        String semantics = "";
        final Metadata metadataItem = MetadataFunctions.getMetadataItemSemantics(item);
        if (Objects.nonNull(metadataItem)) {
            semantics = metadataItem.getValue().split("_")[0];
        }
        MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        return getIcon(item, semantics, metadata);
    }

    public static final String getIcon(MappingBase mappingBase) {
        return getIcon(mappingBase.mappedItem().getItem(), "", mappingBase.mappedMetadata());
    }

    public static final String getIcon(Item item, String semantics, MappingMetadata metadata) {
        if (metadata.isError()) {
            return Templates.Icons.ERROR;
        } else if (metadata.isExcluded()) {
            return Templates.Icons.EXCLUDED;
        } else if (metadata.isMember()) {
            return Templates.MAP_ITEM_ICON.getOrDefault(item.getClass(), Templates.Icons.MEMBER);
        } else if (!metadata.isEntityTypeEmpty()) {
            return metadata.getEntityType().getIcon();
        } else if (semantics.toLowerCase().equals("equipment")) {
            return Templates.Icons.EQUIPEMENT;
        } else if (semantics.toLowerCase().equals("location")) {
            return Templates.Icons.LOCATION;
        }
        return Templates.Icons.POINT;
    }

    private static final String getValue(Map<String, String> properties, String attribute) {
        String value = properties.getOrDefault(attribute, "");
        return value;
    }
}
