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

import java.util.Map;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.GroupItem;
import org.openhab.core.library.items.CallItem;
import org.openhab.core.library.items.ColorItem;
import org.openhab.core.library.items.ContactItem;
import org.openhab.core.library.items.DateTimeItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.ImageItem;
import org.openhab.core.library.items.LocationItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.PlayerItem;
import org.openhab.core.library.items.RollershutterItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;

/**
 * tags used in the templates for building pages for integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Templates {

    public static final String ERROR = "error";

    public static final String HEADER = "main_header";
    public static final String BODY = "main_body";
    public static final String FOOTER = "main_footer";
    public static final String METADATA_HEADER = "metadata_header";
    public static final String METADATA_BODY = "metadata_body";
    public static final String METADATA_FOOTER = "metadata_footer";

    public static final String METADATA_COMMAND = "metadata_command";
    public static final String METADATA_OPTION = "metadata_option";
    public static final String METADATA_FEATURE = "metadata_feature";
    public static final String METADATA_FEATURES = "metadata_features";
    public static final String METADATA_FEATURES_MEMBER = "metadata_features_member";

    public static final String REMOTE_HEADER = "remote_header";
    // public static final String REMOTE_BODY = "remote_body";
    public static final String REMOTE_BODY_ENTITY_LIST = "remote_body_entity_list";
    public static final String REMOTE_BODY_METADATA = "remote_body_metadata";

    public static final String REMOTE_FOOTER = "remote_footer";

    public static final String REMOTE = "remote";

    public static final String METADATA_OPTIONS_BUTTON = "metadata_options_button";
    public static final String METADATA_OPTIONS_CLIMATE = "metadata_options_climate";
    public static final String METADATA_OPTIONS_COVER = "metadata_options_cover";
    public static final String METADATA_OPTIONS_IR_EMITTER = "metadata_options_iremitter";
    public static final String METADATA_OPTIONS_LIGHT = "metadata_options_light";
    public static final String METADATA_OPTIONS_MEDIAPLAYER = "metadata_options_mediaplayer";
    public static final String METADATA_OPTIONS_NUMBER = "metadata_options_number";
    public static final String METADATA_OPTIONS_REMOTE = "metadata_options_remote";
    public static final String METADATA_OPTIONS_SELECT = "metadata_options_select";
    public static final String METADATA_OPTIONS_SENSOR = "metadata_options_sensor";
    public static final String METADATA_OPTIONS_SWITCH = "metadata_options_switch";
    public static final String METADATA_OPTIONS_WEBVIEW = "metadata_options_webview";

    public static final String METADATA_OPTIONS_MEMBER = "metadata_options_member";

    public static final String CONTROL_DROPDOWN = "control_dropdown";
    public static final String CONTROL_DROPDOWN_ITEM = "control_dropdown_item";
    public static final String CONTROL_ITEM_LINKED = "control_item_linked";
    public static final String CONTROL_LISTITEM = "control_listitem";
    public static final String CONTROL_TREEITEM = "control_treeitem";

    public static final String POPUP_ITEM_SEARCH = "popup_item_search";

    public class Tags {
        public static final String METADATA_TITLE = "metadatatitle";
        public static final String METADATA_ITEM_ID = "metadataitemid";
        public static final String METADATA_ITEM_NAME = "metadataitemname";
        public static final String METADATA_ITEM_DETAILS = "metadataitemdetails";
        public static final String METADATA_CONFIG_TYPE = "metadataconfigtype";

        public static final String ENTITY_STATE = "entitystate";

        public static final String CSS_COLOR = "csscolors";

        public static final String ERROR_MESSAGE = "errormessage";

        public static final String ID = "id";
        public static final String ICON = "icon";
        public static final String NAME = "name";
        public static final String TYPE = "type";
        public static final String VALUE = "value";
        public static final String TEXT = "text";
        public static final String STATUS = "status";
        public static final String NODE_STATUS = "nodestatus";
        public static final String VISIBLE = "visible";
        public static final String SEMANTICS = "semantics";
        public static final String GROUP = "group";
        public static final String MEMBERS = "members";
        public static final String SUGGESTED = "suggested";

        public static final String BUTTON_NEW = "buttonnew";
        public static final String BUTTON_SAVE = "buttonsave";
        public static final String BUTTON_DELETE = "buttondelete";
        public static final String BUTTON_LINK = "buttonlink";

        public static final String CONFIG_TYPE_ENTITY = "configtypeentity";
        public static final String CONFIG_TYPE_GROUP = "configtypegroup";
        public static final String CONFIG_TYPE_MEMBER = "configtypemember";
        public static final String CONFIG_TYPE_EXCLUDE = "configtypeexclude";

        public static final String CONFIG_TYPE_ENTITY_TEXT = "configtypeentitytext";
        public static final String CONFIG_TYPE_GROUP_TEXT = "configtypegrouptext";
        public static final String CONFIG_TYPE_MEMBER_TEXT = "configtypemembertext";
        public static final String CONFIG_TYPE_EXCLUDE_TEXT = "configtypeexcludetext";

        public static final String DEVICECLASS_COVER = "deviceclasscover";
        public static final String DEVICECLASS_MEDIAPLAYER = "deviceclassmediaplayer";
        public static final String DEVICECLASS_SENSOR = "deviceclasssensor";
        public static final String DEVICECLASS_SWITCH = "deviceclassswitch";

        public static final String SHOW_MESSAGE_ACTION = "showmessageaction";

        public static final String POPUP_TREEVIEW = "popuptreeview";
        public static final String POPUP_LISTVIEW = "popuplistview";
        public static final String POPUP_BUTTON_TREEVIEW = "buttonviewtree";
        public static final String POPUP_BUTTON_LISTVIEW = "buttonviewlist";

        public static final String OPTION_MEMBER_COMMAND = "optioncommand";
        public static final String OPTION_MEMBER_REMOTE_COMMAND_PREFIX = "optionremotecommandprefix";

        public static final String SETTING_DARK_MODE = "isdarkmode";
        public static final String SETTING_SHOW_EXAMPLES = "showexamples";
    }

    public class Visible {
        public static final String ENTITY = "entityVisible";
        public static final String GROUP = "groupVisible";
        public static final String MEMBER = "memberVisible";
        public static final String EXCLUDE = "excludeVisible";

        public static final String ERROR_MESSAGE = "errormessageVisible";

        public static final String ENTITY_STATE = "entitystateVisible";

        public static final String ENTITY_TYPE_BUTTON = "entitytypebuttonVisible";
        public static final String ENTITY_TYPE_CLIMATE = "entitytypeclimateVisible";
        public static final String ENTITY_TYPE_COVER = "entitytypecoverVisible";
        public static final String ENTITY_TYPE_IR_EMITTER = "entitytypeiremitterVisible";
        public static final String ENTITY_TYPE_LIGHT = "entitytypelightVisible";
        public static final String ENTITY_TYPE_MEDIAPLAYER = "entitytypemediaplayerVisible";
        public static final String ENTITY_TYPE_NUMBER = "entitytypenumberVisible";
        public static final String ENTITY_TYPE_REMOTE = "entitytyperemoteVisible";
        public static final String ENTITY_TYPE_SELECT = "entitytypeselectVisible";
        public static final String ENTITY_TYPE_SENSOR = "entitytypesensorVisible";
        public static final String ENTITY_TYPE_SWITCH = "entitytypeswitchVisible";
        public static final String ENTITY_TYPE_VOICE_ASSISTANT = "entitytypevoiceassistantVisible";

        public static final String ITEM_TYPE_CALL = "itemtypecallvisible";
        public static final String ITEM_TYPE_COLOR = "itemtypecolorvisible";
        public static final String ITEM_TYPE_CONTACT = "itemtypecontactvisible";
        public static final String ITEM_TYPE_DATETIME = "itemtypedatetimevisible";
        public static final String ITEM_TYPE_DIMMER = "itemtypedimmervisible";
        public static final String ITEM_TYPE_GROUP = "itemtypegroupvisible";
        public static final String ITEM_TYPE_IMAGE = "itemtypeimagevisible";
        public static final String ITEM_TYPE_LOCATION = "itemtypelocationvisible";
        public static final String ITEM_TYPE_NUMBER = "itemtypenumbervisible";
        public static final String ITEM_TYPE_PLAYER = "itemtypeplayervisible";
        public static final String ITEM_TYPE_ROLLERSHUTTER = "itemtyperollershuttervisible";
        public static final String ITEM_TYPE_STRING = "itemtypestringvisible";
        public static final String ITEM_TYPE_SWITCH = "itemtypeswitchvisible";

        public static final String CONFIG_TYPE_ENTITY = "configoptionentityVisible";
        public static final String CONFIG_TYPE_GROUP = "configoptiongroupVisible";
        public static final String CONFIG_TYPE_MEMBER = "configoptionmemberVisible";
        public static final String CONFIG_TYPE_EXCLUDE = "configoptionexcludeVisible";

        public static final String FEATURE_BUTTON = "featurebuttonVisible";
        public static final String FEATURE_CLIMATE = "featureclimateVisible";
        public static final String FEATURE_COVER = "featurecoverVisible";
        public static final String FEATURE_IR_EMITTER = "featureiremitterVisible";
        public static final String FEATURE_LIGHT = "featurelightVisible";
        public static final String FEATURE_MEDIAPLAYER = "featuremediaplayerVisible";
        public static final String FEATURE_NUMBER = "featurenumberVisible";
        public static final String FEATURE_REMOTE = "featureremoteVisible";
        public static final String FEATURE_SENSOR = "featuresensorVisible";
        public static final String FEATURE_SELECT = "featureselectVisible";
        public static final String FEATURE_SWITCH = "featureswitchVisible";
        public static final String FEATURE_VOICE_ASSISTANT = "featurevoiceassistantVisible";

        public static final String OPTIONS_LIST = "optionsListVisible";
        public static final String OPTIONS_COMMANDS = "optionsCommandsVisible";
        public static final String OPTIONS_COMMAND_PREFIX = "optionsCommandPrefixVisible";
        public static final String OPTIONS_MEDIA_CLASS = "optionsMediaClassVisible";
        public static final String OPTIONS_SENSOR_CUSTOM = "optionssensorcustomVisible";
        public static final String OPTIONS_SENSOR_TEMPERATURE = "optionssensortemperatureVisible";
        public static final String OPTIONS_SENSOR_NUMBER = "optionssensornumberVisible";
        public static final String OPTIONS_SELECT_LIST = "optionsselectlistVisible";

        public static final String OPTIONS_WEBVIEW = "optionswebviewVisible";
        public static final String OPTIONS_WEBVIEW_URL = "optionswebviewurlVisible";
        public static final String OPTIONS_WEBVIEW_USERNAME = "optionswebviewusernameVisible";
        public static final String OPTIONS_WEBVIEW_PASSWORD = "optionswebviewpasswordVisible";
        public static final String OPTIONS_WEBVIEW_TOKEN = "optionswebviewtokenVisible";
        public static final String OPTIONS_WEBVIEW_HEADER_NAME = "optionswebviewheadernameVisible";
        public static final String OPTIONS_WEBVIEW_HEADER_VALUE = "optionswebviewheadervalueVisible";
        public static final String OPTIONS_WEBVIEW_CERTIFICATE_SHA256 = "optionswebviewcertificatesha256Visible";
        public static final String OPTIONS_WEBVIEW_ALLOW_INVALID_CERTIFICATE = "optionswebviewallowinvalidcertificateVisible";
        public static final String OPTIONS_WEBVIEW_ZOOM = "optionswebviewzoomVisible";
        public static final String OPTIONS_WEBVIEW_BACKGROUND_COLOR = "optionswebviewbackgroundcolorVisible";
        public static final String OPTIONS_WEBVIEW_USER_AGENT = "optionswebviewuseragentVisible";
        public static final String OPTIONS_WEBVIEW_SHOW_NAVIGATION = "optionswebviewshownavigationVisible";
        public static final String OPTIONS_WEBVIEW_RELOAD_INTERVAL = "optionswebviewreloadintervalVisible";
        public static final String OPTIONS_WEBVIEW_DEVICE_API = "optionswebviewdeviceapiVisible";

        public static final String VIEW_ITEM_TREE = "itemtreeVisible";
        public static final String VIEW_ENTITY_LIST = "entitylistVisible";

        public static final String SECTION_CONFIG_TYPE = "configTypeVisible";
        public static final String SECTION_ENTITY_CONFIG = "entityConfigVisible";
        public static final String SECTION_DEVICE_CLASS = "deviceclassVisible";
        public static final String SECTION_FEATURES = "featuresVisible";
        public static final String SECTION_COMMANDS = "commandsVisible";
        public static final String SECTION_OPTIONS = "optionsVisible";

        public static final String NEW = "newVisible";
        public static final String CLASS = "classVisible";
    }

    public class Sections {
        public static final String REMOTES = "section_remotes";
        public static final String ITEMS = "section_items";
        public static final String ITEMS_TREE = "section_items_tree";
        public static final String ITEMS_LIST = "section_items_list";
        public static final String ENTITIES_LIST = "section_entity_list";
        public static final String METADATA = "section_metadata";
        public static final String ENTITY_CONFIG = "section_entity_config";
        public static final String ENTITY_COMMANDS = "section_entity_commands_list";
        public static final String ENTITY_OPTIONS = "section_entity_options_list";
        public static final String ENTITY_FEATURES = "section_entity_features";
    }

    public class Controls {
        public static final String CONTROL_DROPDOWN_ENTITY_TYPE_FOR_ITEM = "control_dropdown_entity_type_for_item";
        public static final String CONTROL_DROPDOWN_ENTITY_TYPE_VALUE = "control_dropdown_entity_type_value";
        public static final String CONTROL_DROPDOWN_ENTITY_ITEM_HAS_FUNCTION = "control_dropdown_entity_item_has_function";
        public static final String CONTROL_DROPDOWN_ENTITY_ITEM_IS_READONLY = "control_dropdown_entity_item_is_readonly";
        public static final String CONTROL_DROPDOWN_DEVICE_COVER = "control_dropdown_device_cover";
        public static final String CONTROL_DROPDOWN_DEVICE_MEDIAPLAYER = "control_dropdown_device_mediaplayer";
        public static final String CONTROL_DROPDOWN_DEVICE_NUMBER = "control_dropdown_device_number";
        public static final String CONTROL_DROPDOWN_DEVICE_SENSOR = "control_dropdown_device_sensor";
        public static final String CONTROL_DROPDOWN_DEVICE_SWITCH = "control_dropdown_device_switch";
        public static final String CONTROL_DROPDOWN_FEATURES_FOR_ITEM = "control_dropdown_features_for_item";
        public static final String CONTROL_DROPDOWN_FEATURES_VALUE = "control_dropdown_features_value";
        public static final String CONTROL_DROPDOWN_DISPLAY_MODE = "control_dropdown_display_mode";
        public static final String CONTROL_DROPDOWN_MEDIA_CLASS = "control_dropdown_media_class";
    }

    public class Values {
        public static final String ON = "on";
        public static final String OFF = "off";
        public static final String SHOWN = "shown";
        public static final String HIDDEN = "hidden";
        public static final String COLLAPSED = "collapsed";
        public static final String EXPANDED = "expanded";
        public static final String SELECTED = "selected";
        public static final String CHECKED = "checked";
        public static final String DARK = "dark";
        public static final String LIGHT = "light";
        public static final String ENTITY = "entity";
        public static final String GROUP = "group";
        public static final String MEMBER = "member";
        public static final String EXCLUDE = "exclude";
    }

    public class Texts {
        public static final String SUGGESTED = "Suggested ";
        public static final String SIMPLE_ENTITY = "Simple entity</div><div>";
        public static final String ADVANCED_ENTITY = "Advanced entity</div><div>";
        public static final String MEMBER_OF = "Feature of</div><div>";
        public static final String EXCLUDE_FROM = "Exclude from</div><div>";
        public static final String SELECT_OPTIONS_ALL = "Select all options";
    }

    public class Titles {
        public static final String ENTITY = "Entity";
        public static final String ITEM = "Item";
    }

    public class Icons {
        public static final String ENTITY_BUTTON = "smallcircle_fill_circle";
        public static final String ENTITY_CLIMATE = "thermometer";
        public static final String ENTITY_COVER = "square_split_2x1";
        public static final String ENTITY_IR_EMITTER = "light_max";
        public static final String ENTITY_LIGHT = "lightbulb";
        public static final String ENTITY_MEDIAPLAYER = "film";
        public static final String ENTITY_NUMBER = "number"; // use textformat_123 ?/ number
        public static final String ENTITY_REMOTE = "device_phone_portrait";
        public static final String ENTITY_SELECT = "list_bullet_below_rectangle";
        public static final String ENTITY_SENSOR = "graph_square";
        public static final String ENTITY_SWITCH = "power";
        public static final String ENTITY_VOICEASSISTANT = "mic";
        public static final String ENTITY_WEBVIEW = "doc_richtext"; // book / doc / doc_richtext

        public static final String ITEM_CALL = "phone";
        public static final String ITEM_COLOR = "paintbrush";
        public static final String ITEM_CONTACT = "bell";
        public static final String ITEM_DATETIME = "calendar";
        public static final String ITEM_DIMMER = "dial";
        public static final String ITEM_GROUP = "folder";
        public static final String ITEM_IMAGE = "camera";
        public static final String ITEM_LOCATION = "map_pin_ellipse";
        public static final String ITEM_NUMBER = "textformat_123";
        public static final String ITEM_PLAYER = "music_note_2";
        public static final String ITEM_ROLLERSHUTTER = "square_split_1x2";
        public static final String ITEM_STRING = "textformat_abc";
        public static final String ITEM_SWITCH = "power";

        public static final String MEMBER = "checkmark";
        public static final String ERROR = "exclamationmark_triangle_fill";
        public static final String EXCLUDED = "nosign";
        public static final String EQUIPEMENT = "cube_box";
        public static final String LOCATION = "placemark";
        public static final String POINT = "bolt_fill";
        public static final String QUESTION = "question";
        public static final String MODEL = "list_bullet_indent";
        public static final String ITEMS = "square_on_circle";
    }

    public static final Map<Class<?>, String> MAP_ITEM_ICON = Map.ofEntries(
            Map.entry(CallItem.class, Templates.Icons.ITEM_CALL),
            Map.entry(ColorItem.class, Templates.Icons.ITEM_COLOR),
            Map.entry(ContactItem.class, Templates.Icons.ITEM_CONTACT),
            Map.entry(DateTimeItem.class, Templates.Icons.ITEM_DATETIME),
            Map.entry(DimmerItem.class, Templates.Icons.ITEM_DIMMER),
            Map.entry(GroupItem.class, Templates.Icons.ITEM_GROUP),
            Map.entry(ImageItem.class, Templates.Icons.ITEM_IMAGE),
            Map.entry(LocationItem.class, Templates.Icons.ITEM_LOCATION),
            Map.entry(NumberItem.class, Templates.Icons.ITEM_NUMBER),
            Map.entry(PlayerItem.class, Templates.Icons.ITEM_PLAYER),
            Map.entry(RollershutterItem.class, Templates.Icons.ITEM_ROLLERSHUTTER),
            Map.entry(StringItem.class, Templates.Icons.ITEM_STRING),
            Map.entry(SwitchItem.class, Templates.Icons.ITEM_SWITCH));
}
