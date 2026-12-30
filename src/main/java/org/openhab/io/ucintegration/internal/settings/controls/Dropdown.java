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
package org.openhab.io.ucintegration.internal.settings.controls;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.library.items.StringItem;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.mapping.Mappings;
import org.openhab.io.ucintegration.internal.openhab.media.MediaClasses;
import org.openhab.io.ucintegration.internal.settings.data.HttpPostParameters;
import org.openhab.io.ucintegration.internal.settings.data.ItemData;
import org.openhab.io.ucintegration.internal.settings.page.Builder;
import org.openhab.io.ucintegration.internal.settings.page.Templates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberDisplayMode;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchDeviceClass;
import org.openhab.io.ucintegration.internal.utils.Enums;

/**
 * build dropdowns for the integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Dropdown {
    public static final String buildDropdownControl(String control, Map<String, String> properties,
            LinkedHashSet<ItemData> items) {
        String itemList = "";
        for (ItemData item : items) {
            HashMap<String, String> itemProperties = new HashMap<>();
            itemProperties.putAll(item.getData());
            itemList += Builder.fillAttributes(Builder.getTemplate(control + "_item"), itemProperties);
        }
        properties.put(Templates.Sections.ITEMS, itemList);
        return Builder.fillAttributes(Builder.getTemplate(control), properties);
    }

    public static final String buildEntityDropdown(Map<String, Object> values) {
        final Class<?> itemClass = (Class<?>) values
                .getOrDefault(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_FOR_ITEM, StringItem.class);
        EntityType value = (EntityType) values.getOrDefault(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_VALUE,
                EntityType.OTHER);
        final Boolean hasFunction = (Boolean) values
                .getOrDefault(Templates.Controls.CONTROL_DROPDOWN_ENTITY_ITEM_HAS_FUNCTION, Boolean.FALSE);
        final Boolean isReadOnly = (Boolean) values
                .getOrDefault(Templates.Controls.CONTROL_DROPDOWN_ENTITY_ITEM_IS_READONLY, Boolean.FALSE);
        Map<String, String> properties = new HashMap<>();

        properties.put(Templates.Tags.ID, HttpPostParameters.ENTITY_TYPE_ID);

        EnumSet<EntityType> mapping = Mappings.ITEM_TYPE_ENTITY_TYPE.get(itemClass);
        if (Objects.nonNull(mapping) && !mapping.contains(value)) {
            value = EntityType.OTHER;
        }
        properties.put(Templates.Tags.VALUE, value.toString());
        properties.put(Templates.Tags.TEXT, value.getDescription());

        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        if (hasFunction || isReadOnly) {
            items.add(new ItemData(EntityType.SENSOR, value));
        } else if (Objects.nonNull(mapping)) {
            for (EntityType entityType : mapping) {
                items.add(new ItemData(entityType, value));
            }
        }

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }

    public static final String buildDeviceClassCoverDropdown(@Nullable CoverDeviceClass value) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.ID, HttpPostParameters.DEVICE_CLASS_ID);
        if (Objects.isNull(value)) {
            value = CoverDeviceClass.NONE;
            properties.put(Templates.Tags.TEXT, "Select devicetype");
        } else {
            value = Objects.requireNonNull(value);
            properties.put(Templates.Tags.VALUE, value.toString());
            properties.put(Templates.Tags.TEXT, value.getDescription());
        }

        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        items.add(new ItemData(CoverDeviceClass.BLIND, value));
        items.add(new ItemData(CoverDeviceClass.CURTAIN, value));
        items.add(new ItemData(CoverDeviceClass.GARAGE, value));
        items.add(new ItemData(CoverDeviceClass.SHADE, value));
        items.add(new ItemData(CoverDeviceClass.DOOR, value));
        items.add(new ItemData(CoverDeviceClass.GATE, value));
        items.add(new ItemData(CoverDeviceClass.WINDOW, value));

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }

    public static final String buildDeviceClassMediaplayerDropdown(@Nullable MediaplayerDeviceClass value) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.ID, HttpPostParameters.DEVICE_CLASS_ID);
        if (Objects.isNull(value)) {
            value = MediaplayerDeviceClass.NONE;
            properties.put(Templates.Tags.TEXT, "Select devicetype");
        } else {
            value = Objects.requireNonNull(value);
            properties.put(Templates.Tags.VALUE, value.toString());
            properties.put(Templates.Tags.TEXT, value.getDescription());
        }

        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        items.add(new ItemData(MediaplayerDeviceClass.RECEIVER, value));
        items.add(new ItemData(MediaplayerDeviceClass.SET_TOP_BOX, value));
        items.add(new ItemData(MediaplayerDeviceClass.SPEAKER, value));
        items.add(new ItemData(MediaplayerDeviceClass.STREAMING_BOX, value));
        items.add(new ItemData(MediaplayerDeviceClass.TV, value));

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }

    public static final String buildDeviceClassNumberDropdown(@Nullable NumberDeviceClass value) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.ID, HttpPostParameters.DEVICE_CLASS_ID);
        if (Objects.isNull(value)) {
            value = NumberDeviceClass.NONE;
            properties.put(Templates.Tags.TEXT, "Select devicetype");
        } else {
            value = Objects.requireNonNull(value);
            properties.put(Templates.Tags.VALUE, value.toString());
            properties.put(Templates.Tags.TEXT, value.getDescription());
        }

        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        items.add(new ItemData(NumberDeviceClass.CUSTOM, value));
        items.add(new ItemData(NumberDeviceClass.AUDIO_LEVEL, value));
        items.add(new ItemData(NumberDeviceClass.BATTERY, value));
        items.add(new ItemData(NumberDeviceClass.CURRENT, value));
        items.add(new ItemData(NumberDeviceClass.DURATION, value));
        items.add(new ItemData(NumberDeviceClass.ENERGY, value));
        items.add(new ItemData(NumberDeviceClass.HUMIDITY, value));
        items.add(new ItemData(NumberDeviceClass.ILLUMINANCE, value));
        items.add(new ItemData(NumberDeviceClass.POWER, value));
        items.add(new ItemData(NumberDeviceClass.TEMPERATURE, value));
        items.add(new ItemData(NumberDeviceClass.VOLTAGE, value));

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }

    public static final String buildDeviceClassSensorDropdown(@Nullable SensorDeviceClass value) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.ID, HttpPostParameters.DEVICE_CLASS_ID);
        if (Objects.isNull(value)) {
            value = SensorDeviceClass.NONE;
            properties.put(Templates.Tags.TEXT, "Select devicetype");
        } else {
            value = Objects.requireNonNull(value);
            properties.put(Templates.Tags.VALUE, value.toString());
            properties.put(Templates.Tags.TEXT, value.getDescription());
        }

        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        items.add(new ItemData(SensorDeviceClass.CUSTOM, value));
        items.add(new ItemData(SensorDeviceClass.AUDIO_LEVEL, value));
        items.add(new ItemData(SensorDeviceClass.BATTERY, value));
        items.add(new ItemData(SensorDeviceClass.BINARY, value));
        items.add(new ItemData(SensorDeviceClass.CURRENT, value));
        items.add(new ItemData(SensorDeviceClass.DURATION, value));
        items.add(new ItemData(SensorDeviceClass.ENERGY, value));
        items.add(new ItemData(SensorDeviceClass.HUMIDITY, value));
        items.add(new ItemData(SensorDeviceClass.ILLUMINANCE, value));
        items.add(new ItemData(SensorDeviceClass.POWER, value));
        items.add(new ItemData(SensorDeviceClass.TEMPERATURE, value));
        items.add(new ItemData(SensorDeviceClass.VOLTAGE, value));

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }

    public static final String buildDeviceClassSwitchDropdown(@Nullable SwitchDeviceClass value) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.ID, HttpPostParameters.DEVICE_CLASS_ID);
        if (Objects.isNull(value)) {
            value = SwitchDeviceClass.NONE;
            properties.put(Templates.Tags.TEXT, "Select devicetype");
        } else {
            value = Objects.requireNonNull(value);
            properties.put(Templates.Tags.VALUE, value.toString());
            properties.put(Templates.Tags.TEXT, value.getDescription());
        }

        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        items.add(new ItemData(SwitchDeviceClass.OUTLET, value));
        items.add(new ItemData(SwitchDeviceClass.SWITCH, value));

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }

    public static final String buildDisplayModeNumberDropdown(@Nullable NumberDisplayMode value) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.ID, HttpPostParameters.DISPLAY_MODE);
        if (Objects.isNull(value)) {
            value = NumberDisplayMode.AUTO;
            properties.put(Templates.Tags.TEXT, "Select display mode");
        } else {
            value = Objects.requireNonNull(value);
            properties.put(Templates.Tags.VALUE, value.toString());
            properties.put(Templates.Tags.TEXT, value.getDescription());
        }
        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        items.add(new ItemData(NumberDisplayMode.AUTO, value));
        items.add(new ItemData(NumberDisplayMode.SLIDER, value));
        items.add(new ItemData(NumberDisplayMode.STEPPER, value));

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }

    public static final String buildMediaClassMediaplayerDropdown(@Nullable MediaClasses value) {

        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.ID, HttpPostParameters.MEDIA_CLASS_ID);
        if (Objects.isNull(value)) {
            value = MediaClasses.GENERIC_MEDIA;
            properties.put(Templates.Tags.TEXT, "Select mediaclass");
        } else {
            value = Objects.requireNonNull(value);
            properties.put(Templates.Tags.VALUE, value.toString());
            properties.put(Templates.Tags.TEXT, value.getDescription());
        }

        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        for (MediaClasses mediaclass : MediaClasses.values()) {
            items.add(new ItemData(mediaclass, value));
        }

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }

    public static final String buildFeaturesDropdown(String itemId) {
        return buildFeaturesDropdown(itemId, EntityFeatures.NONE);
    }

    public static final String buildFeaturesDropdown(@Nullable String itemId, @Nullable EntityFeatures value) {
        value = Objects.requireNonNullElse(value, EntityFeatures.NONE);

        MappingData mappingData = null;
        if (Objects.nonNull(itemId)) {
            mappingData = MappingRegistry.getMappingData(itemId);
        }

        TreeSet<EntityFeatures> listFeatures = new TreeSet<>();
        if (Objects.nonNull(mappingData) && mappingData.mappedMetadata().isGroup()) {
            listFeatures = mappingData.mappedEntity().getEntity().getPossibleFeaturesSorted();
        } else if (Objects.nonNull(mappingData) && mappingData.mappedMetadata().isMember()) {
            for (MappingData parent : mappingData.getMappingDataParents()) {
                listFeatures.addAll(parent.mappedEntity().getEntity().getFeaturesSorted());
            }
        } else {
            listFeatures = Enums.getFeaturesSorted();
        }

        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.ID, HttpPostParameters.FEATURE_VALUE_ID);
        properties.put(Templates.Tags.TEXT, "Select feature");

        LinkedHashSet<ItemData> items = new LinkedHashSet<>();
        for (EntityFeatures entityFeatures : listFeatures) {
            if (entityFeatures.equals(value)) {
                properties.put(Templates.Tags.TEXT, entityFeatures.getDescription());
                properties.put(Templates.Tags.VALUE, entityFeatures.toString());
                items.add(new ItemData(entityFeatures.toString(), Templates.Values.SELECTED,
                        entityFeatures.getDescription()));
            } else {
                items.add(new ItemData(entityFeatures.toString(), "", entityFeatures.getDescription()));
            }
        }

        return buildDropdownControl(Templates.CONTROL_DROPDOWN, properties, items);
    }
}
