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
package org.openhab.io.ucintegration.internal;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.library.types.PercentType;
import org.openhab.core.thing.ThingTypeUID;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * The {@link UcIntegrationServiceConstants} class defines common constants, which are
 * used across the whole service.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UcIntegrationServiceConstants {

    public static final String DEFAULT_NAMESPACE_METADATA = "UcIntegration";

    public static final String THREAD_POOL_NAME = "ucintegration";
    public static final String CONFIG_PID = "org.openhab.ucintegration";
    public static final ThingTypeUID THING_TYPE_UID_REMOTE = new ThingTypeUID("ucremote:remote");
    public static final ThingTypeUID THING_TYPE_UID_DOCK = new ThingTypeUID("ucremote:dock");

    public static final String THING_PROPERTIES_DOCK_PORT1 = "externalPort1";
    public static final String THING_PROPERTIES_DOCK_PORT2 = "externalPort2";

    // List of all model ids of UC devices
    public static final String UC_MODEL_ID_REMOTE_2 = "UCR2";
    public static final String UC_MODEL_ID_REMOTE_3 = "UCR3";
    public static final String UC_MODEL_ID_DOCK_2 = "UCD2";
    public static final String UC_MODEL_ID_DOCK_3 = "UCD3";

    public static final String DEFAULT_LANGUAGE_V2 = "en";
    public static final String DEFAULT_LANGUAGE_V3 = "en_US";
    public static final String UTF_8 = StandardCharsets.UTF_8.toString();

    public static final String HTTP_PROTOCOL = "http";
    public static final String WS_PROTOCOL = "ws://";

    public static final String INTEGRATION_VERSION = "0.2.0";
    public static final String INTEGRATION_NAME = "openHAB";
    public static final LocalDate INTEGRATION_RELEASE_DATE = LocalDate.of(2026, 12, 30);
    public static final String INTEGRATION_DEVELOPER = "Marijn Clarijs";
    public static final String INTEGRATION_DESCRIPTION = "Integration with openHAB for controlling openHAB items";
    public static final String INTEGRATION_PATH_BASE = "/uc";
    public static final String INTEGRATION_WS_PATH = INTEGRATION_PATH_BASE + "/ws";
    public static final String INTEGRATION_IMAGE_PATH = INTEGRATION_PATH_BASE + "/image";
    public static final String INTEGRATION_VOICE_PATH = INTEGRATION_PATH_BASE + "/voice";
    public static final String INTEGRATION_SETTINGS_PATH = INTEGRATION_PATH_BASE + "/settings";
    public static final String INTEGRATION_SETTINGS_REMOTE_PATH = INTEGRATION_SETTINGS_PATH + "/remote/";
    public static final String INTEGRATION_SETTINGS_CSS_PATH = INTEGRATION_SETTINGS_PATH + "/css/";
    public static final String INTEGRATION_SETTINGS_FONTS_PATH = INTEGRATION_SETTINGS_PATH + "/fonts/";
    public static final String INTEGRATION_SETTINGS_IMAGES_PATH = INTEGRATION_SETTINGS_PATH + "/images/";
    public static final String INTEGRATION_SETTINGS_SCRIPTS_PATH = INTEGRATION_SETTINGS_PATH + "/scripts/";
    public static final String INTEGRATION_SETTINGS_METADATA_PATH = INTEGRATION_SETTINGS_PATH + "/metadata/";
    public static final String INTEGRATION_SETTINGS_METADATA_CONFIG_PATH = INTEGRATION_SETTINGS_PATH + "/config/";
    public static final String INTEGRATION_SETTINGS_VIEW_TREE_PATH = INTEGRATION_SETTINGS_PATH + "/treeview/";
    public static final String INTEGRATION_SETTINGS_VIEW_TREENODE_PATH = INTEGRATION_SETTINGS_PATH + "/treenode/";
    public static final String INTEGRATION_SETTINGS_VIEW_LIST_PATH = INTEGRATION_SETTINGS_PATH + "/listview/";
    public static final String INTEGRATION_SETTINGS_POPUP_PATH = INTEGRATION_SETTINGS_PATH + "/popup/";
    // public static final String INTEGRATION_SETTINGS_VIEW_LIST_ITEM_PATH = INTEGRATION_SETTINGS_PATH+
    // "/uc/settings/listview/";

    public static final String MDNS_SERVICE_NAME = "remotetwo-integration-openhab";
    public static final String MDNS_SERVICE_TYPE = "_uc-integration._tcp.local.";
    public static final String MDNS_SERVICE_PROTOCOL = WS_PROTOCOL;
    public static final String MDNS_PROPERTY_WS_PATH = INTEGRATION_WS_PATH;
    public static final String MDNS_PROPERTY_NAME = INTEGRATION_NAME;
    public static final String MDNS_PROPERTY_VERSION = INTEGRATION_VERSION;
    public static final String MDNS_PROPERTY_DEVELOPER = INTEGRATION_DEVELOPER;

    public static final String METADATA_DRIVER_ID = "openhab";
    public static final HashMap<String, String> METADATA_DRIVER_NAME = Utils.setLanguageText(INTEGRATION_NAME);
    public static final String METADATA_DRIVER_API = "0.10.0-beta";
    public static final String METADATA_DRIVER_VERSION = INTEGRATION_VERSION;
    public static final LocalDate METADATA_RELEASE_DATE = INTEGRATION_RELEASE_DATE;
    public static final String METADATA_DEVELOPER = INTEGRATION_DEVELOPER;
    public static final HashMap<String, String> METADATA_DESCRIPTION = Utils.setLanguageText(INTEGRATION_DESCRIPTION);

    public static final String RESOURCE_TEMPLATES = "templates";
    public static final String RESOURCE_IMAGES = "images";
    public static final String RESOURCE_CSS = "css";

    public static final String VIEWS_LIST = "listview";
    public static final String VIEWS_TREE = "treeview";
    public static final String ITEM_TREE = "itemtree";
    public static final String TREE_ROOTITEM_ID_MODEL = "rootitem_model";
    public static final String TREE_ROOTITEM_ID_NOT_IN_MODEL = "rootitem_not_in_model";
    public static final String CONFIGTYPE_ENTITY = "entity";

    public static final Double HUE_FACTOR = 65535 / 360.0;
    public static final Integer HUE_MIN = 0;
    public static final Integer HUE_MAX = 360;
    public static final Integer SATURATION_MIN = 0;
    public static final Integer SATURATION_MAX = 255;
    public static final Double SATURATION_FACTOR = PercentType.HUNDRED.doubleValue() / SATURATION_MAX;
    public static final Integer BRIGHTNESS_MIN = 0;
    public static final Integer BRIGHTNESS_MAX = 255;
    public static final Double BRIGHTNESS_FACTOR = PercentType.HUNDRED.doubleValue() / BRIGHTNESS_MAX;
    public static final Double KELVIN_TEMPERATURE_MIN = 2000d;
    public static final Double KELVIN_TEMPERATURE_MAX = 6500d;

    // Open/close values for different rollershutter/cover/curtain bindings:
    // Herzborg Binding: 0 - fully closed; 100 - fully open
    // OH Rollershutter UP = 0, DOWN = 100 (0 = open, 100 = close)
    // UC Cover 0 = closed, 100 = open
    // Slide: OPEN=0 , CLOSED = 1
    // Deconz: OPEN=0 , CLOSED = 100
    public static final Integer DEFAULT_VALUE_OPEN = 100;
    public static final Integer DEFAULT_VALUE_CLOSE = 0;
    public static final Integer DEFAULT_VALUE_TRESHOLD = 0;

    public static final String EXAMPLES_ROOT_NODE = "UcIntegrationExample";

    public final static String SEMANTICS_NAMESPACE = "semantics";
    public static final String SEMANTICS_VALUE_LOCATION = "Location";
    public static final String SEMANTICS_VALUE_POINT = "Point";
    public static final String SEMANTICS_VALUE_EQUIPEMENT = "Equipment";

    public static final String VOICE_ASSISTANT_ID = "VoiceAssistant_openHAB";
    public static final String VOICE_ASSISTANT_TYPE = "VoiceAssistant";

    public static final String WEBVIEW_ID = "Webview_openHAB";
    public static final String WEBVIEW_TYPE = "Webview";
    public static final String WEBVIEW_NAME = "openHAB setup";
}
