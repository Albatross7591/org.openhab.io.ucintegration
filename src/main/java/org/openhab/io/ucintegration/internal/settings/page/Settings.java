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

import static org.openhab.io.ucintegration.internal.mapping.Mappings.ITEM_TYPE_POSSIBLE_FEATURES;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.Mappings;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.cover.Cover;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.Mediaplayer;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.number.Number;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteConfig;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.Sensor;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.Switch;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchDeviceClass;

/**
 * collect properties used by page builder for integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Settings {
    public static final Map<String, String> getPropertiesItemIsEntity(MappingData mappingData) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Visible.SECTION_CONFIG_TYPE, Templates.Values.HIDDEN);
        properties.put(Templates.Tags.CONFIG_TYPE_ENTITY, Templates.Values.CHECKED);
        properties.put(Templates.Visible.ENTITY, Templates.Values.HIDDEN);
        properties.put(Templates.Tags.BUTTON_LINK, Templates.Values.HIDDEN);

        // add features from metadata
        if (mappingData.hasEntity() && !mappingData.mappedEntity().getEntity().entityType.equals(EntityType.SENSOR)) {
            // mappingData.mappedMetadata().getEntityFeatures()
            for (EntityFeatures feature : mappingData.mappedMetadata().getEntityFeatures()) {
                properties.put(feature.getTemplateFeatureText(), Templates.Values.CHECKED);
                properties.put(feature.getTemplateVisibleTag(), Templates.Values.SHOWN);
            }
        }

        // show all features possible for item
        final Set<EntityFeatures> features = Mappings.getFeaturesForEntityFromItem(
                mappingData.mappedEntity().getEntity().entityType, mappingData.mappedItem().getItem().getClass());
        if (!features.isEmpty()) {
            for (EntityFeatures feature : features) {
                properties.put(feature.getTemplateVisibleTag(), Templates.Values.SHOWN);
            }
        }
        switch (mappingData.mappedEntity().getEntity().entityType) {
            case EntityType.BUTTON:
                properties.put(Templates.Visible.FEATURE_BUTTON, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                if (!mappingData.mappedItem().isStringItem()) {
                    properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                }
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.CLIMATE:
                properties.put(Templates.Visible.FEATURE_CLIMATE, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                if (mappingData.mappedItem().isStringItem()) {
                    properties.remove(EntityFeatures.TARGET_TEMPERATURE.getTemplateVisibleTag());
                    properties.put(EntityFeatures.ON_OFF.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    properties.put(EntityFeatures.HEAT.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    properties.put(EntityFeatures.COOL.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    // not yet implemented by UC
                    // properties.put(EntityFeatures.FAN.getTemplateVisibleTag() , Templates.Values.SHOWN);
                }
                if (mappingData.mappedItem().isNumberItem()) {
                    properties.put(EntityFeatures.CURRENT_TEMPERATURE.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    // not yet implemented by UC
                    // properties.put(EntityFeatures.TARGET_TEMPERATURE_RANGE.getTemplateVisibleTag() ,
                    // Templates.Values.SHOWN);
                }
                if (mappingData.mappedItem().isSwitchItem()) {
                    properties.put(EntityFeatures.ON_OFF.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    properties.remove(EntityFeatures.TARGET_TEMPERATURE.getTemplateVisibleTag());
                }
                break;
            case EntityType.COVER:
                properties.put(Templates.Visible.FEATURE_COVER, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                if (mappingData.mappedItem().isDimmerItem() || mappingData.mappedItem().isNumberItem()) {
                    properties.put(EntityFeatures.STOP.getTemplateVisibleTag(), Templates.Values.HIDDEN);
                }
                if (mappingData.mappedItem().isSwitchItem()) {
                    properties.put(EntityFeatures.STOP.getTemplateVisibleTag(), Templates.Values.HIDDEN);
                    properties.put(EntityFeatures.POSITION.getTemplateVisibleTag(), Templates.Values.HIDDEN);
                }
                break;
            case EntityType.IR_EMITTER:
                properties.put(Templates.Visible.FEATURE_IR_EMITTER, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.LIGHT:
                properties.put(Templates.Visible.FEATURE_LIGHT, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                if (mappingData.mappedItem().isColorItem()) {
                    properties.put(EntityFeatures.DIM.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    properties.put(EntityFeatures.COLOR.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    properties.put(EntityFeatures.COLOR_TEMPERATURE.getTemplateVisibleTag(), Templates.Values.SHOWN);
                }
                if (mappingData.mappedItem().isNumberItem()) {
                    properties.remove(EntityFeatures.ON_OFF.getTemplateFeatureText());
                    properties.remove(EntityFeatures.TOGGLE.getTemplateFeatureText());
                    properties.put(EntityFeatures.ON_OFF.getTemplateVisibleTag(), Templates.Values.HIDDEN);
                    properties.put(EntityFeatures.TOGGLE.getTemplateVisibleTag(), Templates.Values.HIDDEN);
                    properties.put(EntityFeatures.COLOR_TEMPERATURE.getTemplateVisibleTag(), Templates.Values.SHOWN);
                }
                if (mappingData.mappedItem().isDimmerItem()) {
                    properties.put(EntityFeatures.COLOR_TEMPERATURE.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    properties.put(EntityFeatures.DIM.getTemplateVisibleTag(), Templates.Values.SHOWN);
                    properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                }
                if (mappingData.mappedItem().isSwitchItem()) {
                    properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                }
                break;
            case EntityType.MEDIA_PLAYER:
                // Commands only supported on advanced mediaplayer config (group item)
                properties.put(Templates.Visible.FEATURE_MEDIAPLAYER, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.NUMBER:
                // Commands only supported on advanced mediaplayer config (group item)
                properties.put(Templates.Visible.FEATURE_NUMBER, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.REMOTE:
                properties.put(Templates.Visible.FEATURE_REMOTE, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                properties.put(RemoteConfig.COMMANDS,
                        mappingData.mappedMetadata().getConfigSettingOrDefault(RemoteConfig.COMMANDS, ""));
                properties.put(RemoteConfig.COMMAND_PREFIX,
                        mappingData.mappedMetadata().getConfigSettingOrDefault(RemoteConfig.COMMAND_PREFIX, ""));
                break;
            case EntityType.SELECT:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.FEATURE_SELECT, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_FEATURES, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                if (!mappingData.mappedItem().hasItemCommands()) {
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                }
                break;
            case EntityType.SENSOR:
                properties.put(Templates.Visible.FEATURE_SENSOR, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_FEATURES, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.SWITCH:
                properties.put(Templates.Visible.FEATURE_SWITCH, Templates.Values.SHOWN);
                properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.VOICE_ASSISTANT:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_FEATURES, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.WEBVIEW:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_FEATURES, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            default:
                // not an entity ???
                break;
        }
        properties.put(Templates.Tags.CONFIG_TYPE_ENTITY_TEXT,
                String.format("%s'%s'", Templates.Texts.SIMPLE_ENTITY, mappingData.getItemLabel()));
        properties.put(Templates.Tags.CONFIG_TYPE_GROUP_TEXT,
                String.format("%s'%s'", Templates.Texts.ADVANCED_ENTITY, mappingData.getItemLabel()));

        if (mappingData.hasMappingDataParents()) {
            properties.put(Templates.Tags.CONFIG_TYPE_MEMBER_TEXT,
                    Templates.Texts.MEMBER_OF + Builder.buildListLinkedItems(mappingData.getMappingDataParentsAll()));
            properties.put(Templates.Tags.CONFIG_TYPE_EXCLUDE_TEXT, String.format("%s'%s'",
                    Templates.Texts.EXCLUDE_FROM, Builder.buildListNames(mappingData.getMappingDataParentsAll())));
        } else {
            properties.put(Templates.Visible.CONFIG_TYPE_EXCLUDE, Templates.Values.HIDDEN);
            properties.put(Templates.Visible.CONFIG_TYPE_MEMBER, Templates.Values.HIDDEN);
        }
        return properties;
    }

    public static final Map<String, String> getPropertiesItemIsGroup(MappingData mappingData) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.CONFIG_TYPE_GROUP, Templates.Values.CHECKED); // all options visible
        properties.put(Templates.Visible.GROUP, Templates.Values.HIDDEN);

        switch (mappingData.mappedEntity().getEntity().entityType) {
            case EntityType.BUTTON:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.CLIMATE:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.COVER:
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.IR_EMITTER:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.LIGHT:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.MEDIA_PLAYER:
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.REMOTE:
                properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.SELECT:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_FEATURES, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                if (!mappingData.mappedItem().hasItemCommands()) {
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                }
                break;
            case EntityType.SENSOR:
                properties.put(Templates.Visible.SECTION_FEATURES, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.SWITCH:
                properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.VOICE_ASSISTANT:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_FEATURES, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            case EntityType.WEBVIEW:
                properties.put(Templates.Visible.SECTION_DEVICE_CLASS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_FEATURES, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
                properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                break;
            default:
                // not an entity ???
                break;
        }
        properties.put(Templates.Tags.CONFIG_TYPE_ENTITY_TEXT,
                String.format("%s'%s'", Templates.Texts.SIMPLE_ENTITY, mappingData.getItemLabel()));
        properties.put(Templates.Tags.CONFIG_TYPE_GROUP_TEXT,
                String.format("%s'%s'", Templates.Texts.ADVANCED_ENTITY, mappingData.getItemLabel()));
        if (mappingData.hasMappingDataParents()) {
            properties.put(Templates.Tags.CONFIG_TYPE_MEMBER_TEXT, String.format("%s'%s'", Templates.Texts.MEMBER_OF,
                    Builder.buildListLinkedItems(mappingData.getMappingDataParentsAll())));
            properties.put(Templates.Tags.CONFIG_TYPE_EXCLUDE_TEXT, String.format("%s'%s'",
                    Templates.Texts.EXCLUDE_FROM, Builder.buildListNames(mappingData.getMappingDataParentsAll())));
        } else {
            properties.put(Templates.Visible.SECTION_CONFIG_TYPE, Templates.Values.HIDDEN);
            properties.put(Templates.Visible.CONFIG_TYPE_EXCLUDE, Templates.Values.HIDDEN);
            properties.put(Templates.Visible.CONFIG_TYPE_MEMBER, Templates.Values.HIDDEN);
        }

        return properties;
    }

    public static final Map<String, String> getPropertiesItemIsMember(MappingData mappingData) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.CONFIG_TYPE_MEMBER, Templates.Values.CHECKED); // all options visible
        properties.put(Templates.Visible.MEMBER, Templates.Values.HIDDEN);
        properties.put(Templates.Tags.BUTTON_LINK, Templates.Values.HIDDEN);

        for (EntityFeatures feature : mappingData.mappedMetadata().getEntityFeatures()) {
            properties.put(feature.getTemplateFeatureText(), Templates.Values.CHECKED);
        }

        if (!mappingData.mappedMetadata().getEntityFeatures().contains(EntityFeatures.SEND_CMD)) {
            properties.put(Templates.Visible.SECTION_COMMANDS, Templates.Values.HIDDEN);
        }
        for (MappingData parent : mappingData.getMappingDataParents()) {
            switch (parent.mappedEntity().getEntity().entityType) {
                case EntityType.BUTTON:
                    properties.put(Templates.Visible.FEATURE_BUTTON, Templates.Values.SHOWN);
                    // added
                    if (!mappingData.mappedItem().isStringItem()) {
                        properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                    }
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.CLIMATE:
                    properties.put(Templates.Visible.FEATURE_CLIMATE, Templates.Values.SHOWN);
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.COVER:
                    properties.put(Templates.Visible.FEATURE_COVER, Templates.Values.SHOWN);
                    if (mappingData.mappedItem().isDimmerItem() || mappingData.mappedItem().isNumberItem()) {
                        properties.put(EntityFeatures.STOP.getTemplateVisibleTag(), Templates.Values.HIDDEN);
                    }
                    if (mappingData.mappedItem().isSwitchItem()) {
                        properties.put(EntityFeatures.STOP.getTemplateVisibleTag(), Templates.Values.HIDDEN);
                        properties.put(EntityFeatures.POSITION.getTemplateVisibleTag(), Templates.Values.HIDDEN);
                    }
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.IR_EMITTER:
                    properties.put(Templates.Visible.FEATURE_IR_EMITTER, Templates.Values.SHOWN);
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.LIGHT:
                    if (mappingData.mappedItem().isColorItem()) {
                        properties.put(EntityFeatures.DIM.getTemplateVisibleTag(), Templates.Values.SHOWN);
                        properties.put(EntityFeatures.COLOR.getTemplateVisibleTag(), Templates.Values.SHOWN);
                        properties.put(EntityFeatures.COLOR_TEMPERATURE.getTemplateVisibleTag(),
                                Templates.Values.SHOWN);
                    }
                    if (mappingData.mappedItem().isNumberItem()) {
                        properties.remove(EntityFeatures.ON_OFF.getTemplateFeatureText());
                        properties.remove(EntityFeatures.TOGGLE.getTemplateFeatureText());
                        properties.put(EntityFeatures.COLOR_TEMPERATURE.getTemplateVisibleTag(),
                                Templates.Values.SHOWN);
                    }
                    if (mappingData.mappedItem().isDimmerItem()) {
                        properties.put(EntityFeatures.COLOR_TEMPERATURE.getTemplateVisibleTag(),
                                Templates.Values.SHOWN);
                        properties.put(EntityFeatures.DIM.getTemplateVisibleTag(), Templates.Values.SHOWN);
                        properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                    }
                    if (mappingData.mappedItem().isSwitchItem()) {
                        properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                    }
                    properties.put(Templates.Visible.FEATURE_LIGHT, Templates.Values.SHOWN);
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.MEDIA_PLAYER:
                    properties.put(Templates.Visible.FEATURE_MEDIAPLAYER, Templates.Values.SHOWN);
                    if (!mappingData.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)
                            && !mappingData.mappedMetadata().hasFeature(EntityFeatures.BROWSE_MEDIA)
                            && !mappingData.mappedMetadata().hasFeature(EntityFeatures.SEARCH_MEDIA)
                            && !mappingData.mappedMetadata().hasFeature(EntityFeatures.PLAY_MEDIA)) {
                        properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                    }
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.REMOTE:
                    properties.put(Templates.Visible.FEATURE_REMOTE, Templates.Values.SHOWN);
                    if (!mappingData.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)) {
                        properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                    }
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.SELECT:
                    properties.put(Templates.Visible.FEATURE_SELECT, Templates.Values.SHOWN);
                    break;
                case EntityType.SENSOR:
                    properties.put(Templates.Visible.FEATURE_SENSOR, Templates.Values.SHOWN);
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.SWITCH:
                    properties.put(Templates.Visible.SECTION_ENTITY_CONFIG, Templates.Values.HIDDEN);
                    properties.put(Templates.Visible.FEATURE_SWITCH, Templates.Values.SHOWN);
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.VOICE_ASSISTANT:
                    properties.put(Templates.Visible.FEATURE_VOICE_ASSISTANT, Templates.Values.SHOWN);
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                case EntityType.WEBVIEW:
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                    break;
                default:
                    // not an entity ???
                    break;
            }
        }

        Set<EntityFeatures> features = ITEM_TYPE_POSSIBLE_FEATURES.get(mappingData.mappedItem().getItem().getClass());
        if (Objects.nonNull(features)) {
            for (EntityFeatures feature : features) {
                properties.put(feature.getTemplateVisibleTag(), Templates.Values.SHOWN);
            }
        }
        properties.put(Templates.Tags.CONFIG_TYPE_ENTITY_TEXT,
                String.format("%s'%s'", Templates.Texts.SIMPLE_ENTITY, mappingData.getItemLabel()));
        properties.put(Templates.Tags.CONFIG_TYPE_GROUP_TEXT,
                String.format("%s'%s'", Templates.Texts.ADVANCED_ENTITY, mappingData.getItemLabel()));
        properties.put(Templates.Tags.CONFIG_TYPE_MEMBER_TEXT, String.format("%s'%s'", Templates.Texts.MEMBER_OF,
                Builder.buildListLinkedItems(mappingData.getMappingDataParents())));
        properties.put(Templates.Tags.CONFIG_TYPE_EXCLUDE_TEXT, String.format("%s'%s'", Templates.Texts.EXCLUDE_FROM,
                Builder.buildListNames(mappingData.getMappingDataParents())));

        return properties;
    }

    public static final Map<String, String> getPropertiesItemIsExcluded(MappingData mappingData) {
        Map<String, String> properties = new HashMap<>();
        properties.put(Templates.Tags.CONFIG_TYPE_EXCLUDE, Templates.Values.CHECKED);
        properties.put(Templates.Visible.CONFIG_TYPE_GROUP, Templates.Values.HIDDEN);
        properties.put(Templates.Visible.EXCLUDE, Templates.Values.HIDDEN);
        properties.put(Templates.Tags.BUTTON_LINK, Templates.Values.HIDDEN);

        properties.put(Templates.Tags.CONFIG_TYPE_ENTITY_TEXT,
                String.format("%s'%s'", Templates.Texts.SIMPLE_ENTITY, mappingData.getItemLabel()));
        properties.put(Templates.Tags.CONFIG_TYPE_GROUP_TEXT,
                String.format("%s'%s'", Templates.Texts.ADVANCED_ENTITY, mappingData.getItemLabel()));
        properties.put(Templates.Tags.CONFIG_TYPE_MEMBER_TEXT, String.format("%s'%s'", Templates.Texts.MEMBER_OF,
                Builder.buildListLinkedItems(mappingData.getMappingDataParentsAll())));
        properties.put(Templates.Tags.CONFIG_TYPE_EXCLUDE_TEXT, String.format("%s'%s'", Templates.Texts.EXCLUDE_FROM,
                Builder.buildListNames(mappingData.getMappingDataParentsAll())));

        return properties;
    }

    public static final Map<String, Object> getConfigValues(MappingData mappingData) {
        Map<String, Object> configValues = new HashMap<>();
        configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_FOR_ITEM,
                mappingData.mappedItem().getItem().getClass());
        configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_VALUE,
                mappingData.mappedEntity().getEntity().entityType);
        if (mappingData.mappedItem().hasGroupFunction()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_ITEM_HAS_FUNCTION, Boolean.TRUE);
        }
        if (mappingData.mappedItem().isReadOnlyItem()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_ITEM_IS_READONLY, Boolean.TRUE);
        }

        if (mappingData.mappedMetadata().isCoverEntity()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_COVER, Objects.requireNonNullElse(
                    (((Cover) mappingData.mappedEntity().getEntity()).deviceClass), CoverDeviceClass.NONE));
        }
        if (mappingData.mappedMetadata().isMediaplayerEntity()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_MEDIAPLAYER, Objects.requireNonNullElse(
                    ((Mediaplayer) mappingData.mappedEntity().getEntity()).deviceClass, MediaplayerDeviceClass.NONE));
        }
        if (mappingData.mappedMetadata().isNumberEntity()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_NUMBER, Objects.requireNonNullElse(
                    ((Number) mappingData.mappedEntity().getEntity()).deviceClass, NumberDeviceClass.CUSTOM));
        }
        if (mappingData.mappedMetadata().isSensorEntity()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_SENSOR, Objects.requireNonNullElse(
                    ((Sensor) mappingData.mappedEntity().getEntity()).deviceClass, SensorDeviceClass.NONE));
        }
        if (mappingData.mappedMetadata().isSwitchEntity()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_DEVICE_SWITCH, Objects.requireNonNullElse(
                    ((Switch) mappingData.mappedEntity().getEntity()).deviceClass, SwitchDeviceClass.NONE));
        }
        return configValues;
    }
}
