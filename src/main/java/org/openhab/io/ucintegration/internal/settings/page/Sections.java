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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.WEBVIEW_ID;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.TreeMap;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.Item;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataConfigKeys;
import org.openhab.io.ucintegration.internal.remote.RemoteFactory;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;
import org.openhab.io.ucintegration.internal.settings.controls.Dropdown;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.button.ButtonConfig;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateOption;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateTemperatureUnit;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverConfig;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitterOption;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightOption;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerConfig;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerOption;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberDisplayMode;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberOption;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteConfig;
import org.openhab.io.ucintegration.internal.uc.entity.select.Select;
import org.openhab.io.ucintegration.internal.uc.entity.select.SelectConfig;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.Sensor;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorOption;
import org.openhab.io.ucintegration.internal.uc.entity.webview.AuthenticationMethod;
import org.openhab.io.ucintegration.internal.uc.entity.webview.WebviewOption;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * build sections for the integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Sections {

    public static final String buildFeaturesSection(MappingData mappingData) {
        if (mappingData.mappedMetadata().isGroup()) {
            String features = "";
            for (EntityFeatures feature : mappingData.mappedEntity().getEntity().getFeaturesSorted()) {
                Map<String, String> featureproperties = new HashMap<>();
                featureproperties.put(Templates.Tags.NAME, feature.getDescription());
                featureproperties.put(Templates.Tags.MEMBERS,
                        Builder.buildListLinkedItems(mappingData.getMappingDataMembersByFeature(feature)));
                features += Builder.buildPagePart(Templates.METADATA_FEATURE, featureproperties);
            }
            return features;
        } else if (mappingData.mappedMetadata().isMember()) {
            return Builder.buildPagePart(Templates.METADATA_FEATURES_MEMBER,
                    Settings.getPropertiesItemIsMember(mappingData));
        }
        return Builder.buildPagePart(Templates.METADATA_FEATURES, Settings.getPropertiesItemIsEntity(mappingData));
    }

    public static final String buildConfigSection(MappingData mappingData) {
        Map<String, String> properties = new HashMap<>();
        Map<String, Object> entityConfig = mappingData.mappedMetadata().getEntityConfiguration();
        Map<String, Object> configValues = Settings.getConfigValues(mappingData);

        switch (mappingData.mappedEntity().getEntity().entityType) {
            case EntityType.BUTTON:
                if (mappingData.mappedItem().isStringItem()) {
                    properties.put(Templates.Visible.ENTITY_TYPE_BUTTON, Templates.Values.SHOWN);
                    properties.put(Templates.Visible.ITEM_TYPE_STRING, Templates.Values.SHOWN);
                    properties.put(ButtonConfig.COMMAND, getSetting(entityConfig, ButtonConfig.COMMAND));
                }
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_BUTTON, configValues, properties);
            case EntityType.CLIMATE:
                if (mappingData.mappedItem().isNumberItem() || mappingData.mappedItem().isDimmerItem()) {
                    properties.put(Templates.Visible.ENTITY_TYPE_CLIMATE, Templates.Values.SHOWN);
                }

                if (entityConfig.containsKey(ClimateOption.TEMPERATURE_UNIT)
                        && ClimateTemperatureUnit.parse(entityConfig.get(ClimateOption.TEMPERATURE_UNIT))
                                .equals(ClimateTemperatureUnit.CELSIUS)) {
                    properties.put(ClimateOption.TEMPERATURE_UNIT + "_celsius", Templates.Values.CHECKED);
                } else if (entityConfig.containsKey(ClimateOption.TEMPERATURE_UNIT)
                        && ClimateTemperatureUnit.parse(entityConfig.get(ClimateOption.TEMPERATURE_UNIT))
                                .equals(ClimateTemperatureUnit.FAHRENHEIT)) {
                    properties.put(ClimateOption.TEMPERATURE_UNIT + "_fahrenheit", Templates.Values.CHECKED);
                }

                properties.put(ClimateOption.TARGET_TEMPERATURE_STEP,
                        getSetting(entityConfig, ClimateOption.TARGET_TEMPERATURE_STEP));
                properties.put(ClimateOption.MIN_TEMPERATURE, getSetting(entityConfig, ClimateOption.MIN_TEMPERATURE));
                properties.put(ClimateOption.MAX_TEMPERATURE, getSetting(entityConfig, ClimateOption.MAX_TEMPERATURE));

                return Builder.buildPagePart(Templates.METADATA_OPTIONS_CLIMATE, configValues, properties);
            case EntityType.COVER:
                if (!mappingData.mappedItem().isGroupItem()) {
                    properties.put(Templates.Visible.ENTITY_TYPE_COVER, Templates.Values.SHOWN);
                    properties.put(CoverConfig.TRESHOLD, getSetting(entityConfig, CoverConfig.TRESHOLD));
                    if (Boolean.parseBoolean(getSetting(entityConfig, CoverConfig.INVERT))) {
                        properties.put(CoverConfig.INVERT, Templates.Values.CHECKED);
                    }
                    properties.put(CoverConfig.OPEN_VALUE, getSetting(entityConfig, CoverConfig.OPEN_VALUE));
                    properties.put(CoverConfig.CLOSE_VALUE, getSetting(entityConfig, CoverConfig.CLOSE_VALUE));
                }
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_COVER, configValues, properties);
            case EntityType.IR_EMITTER:
                properties.put(IrEmitterOption.PORTS, getSetting(entityConfig, IrEmitterOption.PORTS));
                properties.put(IrEmitterOption.IR_FORMATS, getSetting(entityConfig, IrEmitterOption.IR_FORMATS));
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_IR_EMITTER, configValues, properties);
            case EntityType.LIGHT:
                if (!mappingData.mappedItem().isGroupItem()
                        && mappingData.mappedEntity().getEntity().features.contains(EntityFeatures.COLOR_TEMPERATURE)) {
                    properties.put(Templates.Visible.ENTITY_TYPE_LIGHT, Templates.Values.SHOWN);
                    properties.put(LightOption.COLOR_TEMPERATURE_STEPS,
                            getSetting(entityConfig, LightOption.COLOR_TEMPERATURE_STEPS));
                }
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_LIGHT, configValues, properties);
            case EntityType.MEDIA_PLAYER:
                properties.put(MediaplayerOption.VOLUME_STEPS,
                        getSetting(entityConfig, MediaplayerOption.VOLUME_STEPS));
                properties.put(MediaplayerOption.SIMPLE_COMMANDS,
                        getSetting(entityConfig, MediaplayerOption.SIMPLE_COMMANDS));
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_MEDIAPLAYER, configValues, properties);
            case EntityType.NUMBER:
                properties.put(NumberOption.MIN, getSetting(entityConfig, NumberOption.MIN));
                properties.put(NumberOption.MAX, getSetting(entityConfig, NumberOption.MAX));
                properties.put(NumberOption.STEP, getSetting(entityConfig, NumberOption.STEP));
                properties.put(NumberOption.DECIMALS, getSetting(entityConfig, NumberOption.DECIMALS));
                properties.put(NumberOption.UNIT, getSetting(entityConfig, NumberOption.UNIT));
                properties.put(Templates.Controls.CONTROL_DROPDOWN_DISPLAY_MODE,
                        Dropdown.buildDisplayModeNumberDropdown(
                                NumberDisplayMode.parse(getSetting(entityConfig, NumberOption.DISPLAY_MODE))));
                properties.put(NumberOption.READABLE, getSetting(entityConfig, NumberOption.READABLE));
                properties.put(Templates.Visible.ENTITY_TYPE_NUMBER, Templates.Values.SHOWN);
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_NUMBER, configValues, properties);
            case EntityType.REMOTE:
                properties.put(RemoteConfig.COMMANDS, getSetting(entityConfig, RemoteConfig.COMMANDS));
                properties.put(RemoteConfig.COMMAND_PREFIX, getSetting(entityConfig, RemoteConfig.COMMAND_PREFIX));

                if (mappingData.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)) {
                    if (mappingData.mappedItem().getItemCommands().isEmpty()) {
                        properties.put(Templates.Visible.OPTIONS_COMMANDS, Templates.Values.SHOWN);
                    }
                }
                properties.put(Templates.Visible.OPTIONS_COMMAND_PREFIX, Templates.Values.SHOWN);

                return Builder.buildPagePart(Templates.METADATA_OPTIONS_REMOTE, configValues, properties);
            case EntityType.SELECT:
                if (mappingData.mappedItem().hasItemCommands()) {
                    properties.put(Templates.Visible.OPTIONS_SELECT_LIST, Templates.Values.HIDDEN);
                } else {
                    properties.put(SelectConfig.OPTIONS, getSetting(entityConfig, SelectConfig.OPTIONS));
                    properties.put(Templates.Visible.OPTIONS_SELECT_LIST, Templates.Values.SHOWN);
                    properties.put(Templates.Visible.SECTION_OPTIONS, Templates.Values.HIDDEN);
                }
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_SELECT, configValues, properties);
            case EntityType.SENSOR:
                if (!mappingData.mappedItem().isNumberItem()) {
                    properties.put(Templates.Visible.OPTIONS_SENSOR_NUMBER, Templates.Values.HIDDEN);
                }
                if (!((Sensor) mappingData.mappedEntity().getEntity()).deviceClass
                        .equals(SensorDeviceClass.TEMPERATURE)) {
                    properties.put(Templates.Visible.OPTIONS_SENSOR_TEMPERATURE, Templates.Values.HIDDEN);
                }
                if (!((Sensor) mappingData.mappedEntity().getEntity()).deviceClass.equals(SensorDeviceClass.CUSTOM)) {
                    properties.put(Templates.Visible.OPTIONS_SENSOR_CUSTOM, Templates.Values.HIDDEN);
                }
                properties.put(SensorOption.CUSTOM_LABEL, getSetting(entityConfig, SensorOption.CUSTOM_LABEL));
                properties.put(SensorOption.CUSTOM_UNIT, getSetting(entityConfig, SensorOption.CUSTOM_UNIT));
                properties.put(SensorOption.NATIVE_UNIT, getSetting(entityConfig, SensorOption.NATIVE_UNIT));
                properties.put(SensorOption.DECIMALS, getSetting(entityConfig, SensorOption.DECIMALS));
                properties.put(SensorOption.MIN_VALUE, getSetting(entityConfig, SensorOption.MIN_VALUE));
                properties.put(SensorOption.MAX_VALUE, getSetting(entityConfig, SensorOption.MAX_VALUE));
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_SENSOR, configValues, properties);
            case EntityType.SWITCH:
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_SWITCH, configValues, properties);
            case EntityType.VOICE_ASSISTANT:
                // no config options for Voice Assistants
                return "";
            case EntityType.WEBVIEW:
                if (mappingData.mappedEntity().getId().equals(WEBVIEW_ID)) {
                    properties.put(Templates.Visible.OPTIONS_WEBVIEW, Templates.Values.HIDDEN);
                } else {
                    properties.put(Templates.Visible.OPTIONS_WEBVIEW, Templates.Values.SHOWN);
                }

                properties.put(WebviewOption.URL, getSetting(entityConfig, WebviewOption.URL));
                properties.put(WebviewOption.Authentication.METHOD,
                        getSetting(entityConfig, WebviewOption.Authentication.METHOD));

                properties.put(WebviewOption.Tls.CERTIFICATE_SHA256,
                        getSetting(entityConfig, WebviewOption.Tls.CERTIFICATE_SHA256));
                properties.put(WebviewOption.Tls.ALLOW_INVALID_CERTIFICATE,
                        getSetting(entityConfig, WebviewOption.Tls.ALLOW_INVALID_CERTIFICATE));
                properties.put(WebviewOption.ZOOM, getSetting(entityConfig, WebviewOption.ZOOM));
                properties.put(WebviewOption.BACKGROUND_COLOR,
                        getSetting(entityConfig, WebviewOption.BACKGROUND_COLOR));
                properties.put(WebviewOption.USER_AGENT, getSetting(entityConfig, WebviewOption.USER_AGENT));
                properties.put(WebviewOption.SHOW_NAVIGATION, getSetting(entityConfig, WebviewOption.SHOW_NAVIGATION));
                properties.put(WebviewOption.RELOAD_INTERVAL, getSetting(entityConfig, WebviewOption.RELOAD_INTERVAL));
                properties.put(WebviewOption.DEVICE_API, getSetting(entityConfig, WebviewOption.DEVICE_API));

                properties.put(Templates.Visible.OPTIONS_WEBVIEW_URL, Templates.Values.SHOWN);
                switch (AuthenticationMethod.parse(getSetting(entityConfig, WebviewOption.Authentication.METHOD))) {
                    case AuthenticationMethod.NONE:
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_USERNAME, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_PASSWORD, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_TOKEN, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_HEADER_NAME, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_HEADER_VALUE, Templates.Values.HIDDEN);
                        properties.put("authentication_method_none", Templates.Values.CHECKED);
                        break;
                    case AuthenticationMethod.BASIC:
                        properties.put("authentication_method_basic", Templates.Values.CHECKED);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_USERNAME, Templates.Values.SHOWN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_PASSWORD, Templates.Values.SHOWN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_TOKEN, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_HEADER_NAME, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_HEADER_VALUE, Templates.Values.HIDDEN);
                        properties.put(WebviewOption.Authentication.USERNAME,
                                getSetting(entityConfig, WebviewOption.Authentication.USERNAME));
                        properties.put(WebviewOption.Authentication.PASSWORD,
                                getSetting(entityConfig, WebviewOption.Authentication.PASSWORD));
                        break;
                    case AuthenticationMethod.BEARER:
                        properties.put("authentication_method_bearer", Templates.Values.CHECKED);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_USERNAME, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_PASSWORD, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_TOKEN, Templates.Values.SHOWN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_HEADER_NAME, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_HEADER_VALUE, Templates.Values.HIDDEN);
                        properties.put(WebviewOption.Authentication.TOKEN,
                                getSetting(entityConfig, WebviewOption.Authentication.TOKEN));
                        break;
                    case AuthenticationMethod.HEADER:
                        properties.put("authentication_method_header", Templates.Values.CHECKED);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_USERNAME, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_PASSWORD, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_TOKEN, Templates.Values.HIDDEN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_HEADER_NAME, Templates.Values.SHOWN);
                        properties.put(Templates.Visible.OPTIONS_WEBVIEW_HEADER_VALUE, Templates.Values.SHOWN);
                        properties.put(WebviewOption.Authentication.HEADER_NAME,
                                getSetting(entityConfig, WebviewOption.Authentication.HEADER_NAME));
                        properties.put(WebviewOption.Authentication.HEADER_VALUE,
                                getSetting(entityConfig, WebviewOption.Authentication.HEADER_VALUE));
                        break;
                    default:
                        break;
                }

                properties.put(Templates.Visible.OPTIONS_WEBVIEW_CERTIFICATE_SHA256, Templates.Values.SHOWN);
                properties.put(Templates.Visible.OPTIONS_WEBVIEW_ALLOW_INVALID_CERTIFICATE, Templates.Values.SHOWN);
                properties.put(Templates.Visible.OPTIONS_WEBVIEW_ZOOM, Templates.Values.SHOWN);
                properties.put(Templates.Visible.OPTIONS_WEBVIEW_BACKGROUND_COLOR, Templates.Values.SHOWN);
                properties.put(Templates.Visible.OPTIONS_WEBVIEW_USER_AGENT, Templates.Values.SHOWN);
                properties.put(Templates.Visible.OPTIONS_WEBVIEW_SHOW_NAVIGATION, Templates.Values.SHOWN);
                properties.put(Templates.Visible.OPTIONS_WEBVIEW_RELOAD_INTERVAL, Templates.Values.SHOWN);
                properties.put(Templates.Visible.OPTIONS_WEBVIEW_DEVICE_API, Templates.Values.SHOWN);

                return Builder.buildPagePart(Templates.METADATA_OPTIONS_WEBVIEW, configValues, properties);

            default:
                if (mappingData.mappedMetadata().isMember()) {
                    for (MappingData parent : mappingData.getMappingDataParents()) {
                        switch (parent.mappedEntity().getEntity().entityType) {
                            case EntityType.BUTTON:
                                properties.put(Templates.Visible.ENTITY_TYPE_BUTTON, Templates.Values.SHOWN);
                                if (mappingData.mappedItem().isStringItem()) {
                                    properties.put(ButtonConfig.COMMAND,
                                            getSetting(entityConfig, ButtonConfig.COMMAND));
                                }
                                break;
                            case EntityType.CLIMATE:
                                if (mappingData.mappedItem().isNumberItem()
                                        || mappingData.mappedItem().isDimmerItem()) {
                                    properties.put(Templates.Visible.ENTITY_TYPE_CLIMATE, Templates.Values.SHOWN);
                                }

                                if (entityConfig.containsKey(ClimateOption.TEMPERATURE_UNIT) && ClimateTemperatureUnit
                                        .parse(entityConfig.get(ClimateOption.TEMPERATURE_UNIT))
                                        .equals(ClimateTemperatureUnit.CELSIUS)) {
                                    properties.put(ClimateOption.TEMPERATURE_UNIT + "_celsius",
                                            Templates.Values.CHECKED);
                                } else if (entityConfig.containsKey(ClimateOption.TEMPERATURE_UNIT)
                                        && ClimateTemperatureUnit
                                                .parse(entityConfig.get(ClimateOption.TEMPERATURE_UNIT))
                                                .equals(ClimateTemperatureUnit.FAHRENHEIT)) {
                                    properties.put(ClimateOption.TEMPERATURE_UNIT + "_fahrenheit",
                                            Templates.Values.CHECKED);
                                }

                                properties.put(ClimateOption.TARGET_TEMPERATURE_STEP,
                                        getSetting(entityConfig, ClimateOption.TARGET_TEMPERATURE_STEP));
                                properties.put(ClimateOption.MIN_TEMPERATURE,
                                        getSetting(entityConfig, ClimateOption.MIN_TEMPERATURE));
                                properties.put(ClimateOption.MAX_TEMPERATURE,
                                        getSetting(entityConfig, ClimateOption.MAX_TEMPERATURE));

                                break;
                            case EntityType.COVER:
                                properties.put(Templates.Visible.ENTITY_TYPE_COVER, Templates.Values.SHOWN);
                                properties.put(CoverConfig.TRESHOLD, getSetting(entityConfig, CoverConfig.TRESHOLD));
                                if (Boolean.parseBoolean(getSetting(entityConfig, CoverConfig.INVERT))) {
                                    properties.put(CoverConfig.INVERT, Templates.Values.CHECKED);
                                }

                                properties.put(CoverConfig.OPEN_VALUE,
                                        getSetting(entityConfig, CoverConfig.OPEN_VALUE));
                                properties.put(CoverConfig.CLOSE_VALUE,
                                        getSetting(entityConfig, CoverConfig.CLOSE_VALUE));
                                break;
                            case EntityType.IR_EMITTER:
                                break;
                            case EntityType.LIGHT:
                                if (mappingData.mappedMetadata().hasFeature(EntityFeatures.COLOR_TEMPERATURE)) {
                                    properties.put(Templates.Visible.ENTITY_TYPE_LIGHT, Templates.Values.SHOWN);
                                    properties.put(LightOption.COLOR_TEMPERATURE_STEPS,
                                            getSetting(entityConfig, LightOption.COLOR_TEMPERATURE_STEPS));
                                }
                                break;
                            case EntityType.MEDIA_PLAYER:
                                properties.put(MediaplayerConfig.COMMANDS,
                                        getSetting(entityConfig, MediaplayerConfig.COMMANDS));
                                properties.put(MediaplayerConfig.COMMAND_PREFIX,
                                        getSetting(entityConfig, MediaplayerConfig.COMMAND_PREFIX));
                                if (mappingData.mappedMetadata().hasFeature(EntityFeatures.BROWSE_MEDIA)
                                        || mappingData.mappedMetadata().hasFeature(EntityFeatures.PLAY_MEDIA)
                                        || mappingData.mappedMetadata().hasFeature(EntityFeatures.SEARCH_MEDIA)) {
                                    properties.put(Templates.Controls.CONTROL_DROPDOWN_MEDIA_CLASS,
                                            Dropdown.buildMediaClassMediaplayerDropdown(
                                                    org.openhab.io.ucintegration.internal.openhab.media.MediaClasses
                                                            .parse(getSetting(entityConfig,
                                                                    MediaplayerConfig.MEDIA_CLASS))));
                                    properties.put(Templates.Visible.OPTIONS_MEDIA_CLASS, Templates.Values.SHOWN);
                                }
                                properties.put(Templates.Visible.ENTITY_TYPE_MEDIAPLAYER, Templates.Values.SHOWN);
                                break;
                            case EntityType.NUMBER:
                                // Advanced config for Number Entity not supported (yet)?
                                properties.put(NumberOption.MIN, getSetting(entityConfig, NumberOption.MIN));
                                properties.put(NumberOption.MAX, getSetting(entityConfig, NumberOption.MAX));
                                properties.put(NumberOption.STEP, getSetting(entityConfig, NumberOption.STEP));
                                properties.put(NumberOption.DECIMALS, getSetting(entityConfig, NumberOption.DECIMALS));
                                properties.put(NumberOption.UNIT, getSetting(entityConfig, NumberOption.UNIT));
                                properties.put(Templates.Controls.CONTROL_DROPDOWN_DISPLAY_MODE,
                                        Dropdown.buildDisplayModeNumberDropdown(NumberDisplayMode
                                                .parse(getSetting(entityConfig, NumberOption.DISPLAY_MODE))));
                                properties.put(NumberOption.READABLE, getSetting(entityConfig, NumberOption.READABLE));
                                properties.put(Templates.Visible.ENTITY_TYPE_NUMBER, Templates.Values.SHOWN);

                            case EntityType.REMOTE:
                                properties.put(Templates.Visible.ENTITY_TYPE_REMOTE, Templates.Values.SHOWN);
                                properties.put(RemoteConfig.COMMANDS, getSetting(entityConfig, RemoteConfig.COMMANDS));
                                properties.put(RemoteConfig.COMMAND_PREFIX,
                                        getSetting(entityConfig, RemoteConfig.COMMAND_PREFIX));
                                break;
                            case EntityType.SELECT:
                                break;
                            case EntityType.SENSOR:
                                break;
                            case EntityType.SWITCH:
                                break;
                            case EntityType.VOICE_ASSISTANT:
                                break;
                            case EntityType.WEBVIEW:
                                break;
                            default:
                                break;
                        }
                    }
                }
                if (mappingData.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)) {
                    if (mappingData.mappedItem().getItemCommands().isEmpty()) {
                        properties.put(Templates.Visible.OPTIONS_COMMANDS, Templates.Values.SHOWN);
                        properties.put(Templates.Visible.OPTIONS_COMMAND_PREFIX, Templates.Values.SHOWN);
                    } else {
                        // if channel has list of commands, only make send command available as feature
                        properties.put(Templates.Visible.OPTIONS_COMMAND_PREFIX, Templates.Values.SHOWN);
                    }
                }

                if (mappingData.mappedItem().isStringItem()) {
                    properties.put(Templates.Visible.ITEM_TYPE_STRING, Templates.Values.SHOWN);
                }
                if (mappingData.mappedItem().isDimmerItem()) {
                    properties.put(Templates.Visible.ITEM_TYPE_DIMMER, Templates.Values.SHOWN);
                }
                if (mappingData.mappedItem().isNumberItem()) {
                    properties.put(Templates.Visible.ITEM_TYPE_NUMBER, Templates.Values.SHOWN);
                }
                if (mappingData.mappedItem().isSwitchItem()) {
                    properties.put(Templates.Visible.ITEM_TYPE_SWITCH, Templates.Values.SHOWN);
                }
                if (mappingData.mappedItem().isRollershutterItem()) {
                    properties.put(Templates.Visible.ITEM_TYPE_ROLLERSHUTTER, Templates.Values.SHOWN);
                }
                return Builder.buildPagePart(Templates.METADATA_OPTIONS_MEMBER, properties);
        }
    }

    public static final String buildCommandsSection(MappingData mappingData) {
        switch (mappingData.mappedEntity().getEntity().entityType) {
            case EntityType.MEDIA_PLAYER:
                return buildSimpleCommandsList(mappingData);
            case EntityType.REMOTE:
                return buildSimpleCommandsList(mappingData);
            default:
                if (mappingData.mappedMetadata().isMember()) {
                    TreeMap<String, String> listSimpleCommands = new TreeMap<>();
                    for (MappingData parent : mappingData.getMappingDataParents()) {
                        if (parent.mappedEntity().getEntity().entityType.equals(EntityType.MEDIA_PLAYER)
                                || parent.mappedEntity().getEntity().entityType.equals(EntityType.REMOTE)) {
                            listSimpleCommands
                                    .putAll(parent.mappedEntity().getEntity().getSimpleCommands(mappingData.getId()));
                        }
                    }

                    if (!listSimpleCommands.isEmpty()) {
                        return buildSimpleCommandsList(listSimpleCommands);
                    }
                }
                break;
        }
        return "";
    }

    public static final String buildOptionsSection(MappingData mappingData) {
        switch (mappingData.mappedEntity().getEntity().entityType) {
            case EntityType.SELECT:
                return buildOptionsList(mappingData);
            default:
                // code not used (configuration of advanced entity SELECT not supported yet)
                if (mappingData.mappedMetadata().isMember()) {
                    for (MappingData parent : mappingData.getMappingDataParents()) {
                        if (parent.mappedEntity().getEntity().entityType.equals(EntityType.SELECT)) {
                            return buildOptionsList(mappingData);
                        }
                    }
                }
                break;
        }
        return "";
    }

    public static final String buildRemotesSection() {
        String remotes = "";
        for (RemoteHandler remote : RemoteFactory.getRemotes()) {
            Map<String, String> attributes = new HashMap<>();
            attributes.put(Templates.Tags.ID, remote.getId());
            attributes.put(Templates.Tags.NAME, remote.getLabel());
            attributes.put(Templates.Visible.CLASS,
                    remote.hasApiKey() ? Templates.Values.HIDDEN : Templates.Values.SHOWN);
            remotes += Builder.buildPagePart(Templates.REMOTE, attributes);
        }
        return remotes;
    }

    private static final String getSetting(Map<String, Object> config, String setting) {
        if (config.containsKey(setting)) {
            return config.getOrDefault(setting, "").toString();
        }
        return "";
    }

    private static final String buildSimpleCommandsList(MappingData mappingData) {
        return buildSimpleCommandsList(mappingData.mappedEntity().getEntity().getSimpleCommands());
    }

    private static final String buildSimpleCommandsList(TreeMap<String, String> listSimpleCommands) {
        String commands = "";

        for (Entry<String, String> simpleCommand : listSimpleCommands.entrySet()) {
            Map<String, String> commandProperties = new HashMap<>();
            final Item item = ItemFunctions.getItemById(simpleCommand.getValue());
            commandProperties.put(Templates.Tags.NAME, simpleCommand.getKey());
            if (Objects.nonNull(item)) {
                commandProperties.put(Templates.Tags.VALUE, Builder.buildLinkedItem(item));
            } else {
                commandProperties.put(Templates.Tags.VALUE, Builder.buildLinkedItem(simpleCommand.getValue(),
                        simpleCommand.getValue(), Templates.Icons.QUESTION));
            }
            commands += Builder.buildPagePart(Templates.METADATA_COMMAND, commandProperties);
        }

        return commands;
    }

    private static final String buildOptionsList(MappingData mappingData) {
        Map<String, String> optionsProperties = new HashMap<>();
        optionsProperties.put(Templates.Tags.ID, "select_all_options");
        optionsProperties.put(Templates.Tags.NAME, Templates.Texts.SELECT_OPTIONS_ALL);

        List<String> selectedOptions = new ArrayList<>();
        if (mappingData.mappedMetadata().hasConfigSetting(MetadataConfigKeys.SELECTED_OPTIONS)) {
            selectedOptions = Utils.stringToList(
                    mappingData.mappedMetadata().getConfigSettingOrDefault(MetadataConfigKeys.SELECTED_OPTIONS, ""),
                    ",");
            if (selectedOptions.isEmpty()) {
                optionsProperties.put(Templates.Tags.VALUE, Templates.Values.CHECKED);
            }
        } else {
            optionsProperties.put(Templates.Tags.VALUE, Templates.Values.CHECKED);
        }

        String options = Builder.buildPagePart(Templates.METADATA_OPTION, optionsProperties);

        List<String> listOptions = ((Select) mappingData.mappedEntity().getEntity()).getOptions();
        listOptions.sort(Comparator.naturalOrder());
        for (String option : listOptions) {
            optionsProperties = new HashMap<>();
            optionsProperties.put(Templates.Tags.ID, Utils.removeSpecialCharacters(option.toLowerCase()));
            optionsProperties.put(Templates.Tags.NAME, option);
            if (selectedOptions.contains(option)) {
                optionsProperties.put(Templates.Tags.VALUE, Templates.Values.CHECKED);
            }
            options += Builder.buildPagePart(Templates.METADATA_OPTION, optionsProperties);
        }
        return options;
    }
}
