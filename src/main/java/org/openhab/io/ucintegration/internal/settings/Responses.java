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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.CONFIGTYPE_ENTITY;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.TREE_ROOTITEM_ID_MODEL;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.TREE_ROOTITEM_ID_NOT_IN_MODEL;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.core.items.MetadataKey;
import org.openhab.io.ucintegration.internal.config.ConfigStore;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.mapping.Mappings;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataParameterNames;
import org.openhab.io.ucintegration.internal.settings.controls.ListView;
import org.openhab.io.ucintegration.internal.settings.controls.TreeView;
import org.openhab.io.ucintegration.internal.settings.page.Builder;
import org.openhab.io.ucintegration.internal.settings.page.Sections;
import org.openhab.io.ucintegration.internal.settings.page.Settings;
import org.openhab.io.ucintegration.internal.settings.page.Templates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * build response for the integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Responses {
    private static final Logger LOGGER = LoggerFactory.getLogger(Responses.class);

    public static String getDefaultPage() {
        String page = "";
        Map<String, String> properties = new HashMap<>();
        if (ConfigStore.getDarkMode()) {
            properties.put(Templates.Tags.SETTING_DARK_MODE, Templates.Values.CHECKED);
            properties.put(Templates.Tags.CSS_COLOR, Templates.Values.DARK);
        } else {
            properties.put(Templates.Tags.CSS_COLOR, Templates.Values.LIGHT);
        }
        properties.put(Templates.Tags.SETTING_SHOW_EXAMPLES, (ConfigStore.getExamplesVisible() ? "CHECKED" : ""));
        properties.put(Templates.Visible.VIEW_ENTITY_LIST, Templates.Values.HIDDEN);

        page += Builder.buildPagePart(Templates.HEADER, properties);
        page += Builder.fillAttributes(Builder.fillSections(Builder.getTemplate(Templates.BODY)), properties);
        page += Builder.getTemplate(Templates.FOOTER);
        return Builder.clearTags(page);
    }

    public static String getPageWithItem(String itemId, String hideView, String message) {
        Map<String, String> properties = new HashMap<>();
        if (ConfigStore.getDarkMode()) {
            properties.put(Templates.Tags.SETTING_DARK_MODE, Templates.Values.CHECKED);
            properties.put(Templates.Tags.CSS_COLOR, Templates.Values.DARK);
        } else {
            properties.put(Templates.Tags.CSS_COLOR, Templates.Values.LIGHT);
        }
        properties.put(Templates.Tags.SETTING_SHOW_EXAMPLES, (ConfigStore.getExamplesVisible() ? "CHECKED" : ""));

        if (!message.isEmpty()) {
            properties.put(Templates.Tags.SHOW_MESSAGE_ACTION, String.format("showMessage('%s', 'info');", message));
        }
        String page = Builder.buildPagePart(Templates.HEADER, properties);

        properties.clear();
        if (hideView.equals(Templates.Visible.VIEW_ITEM_TREE)) {
            properties.put(Templates.Visible.VIEW_ITEM_TREE, Templates.Values.HIDDEN);
        } else {
            properties.put(Templates.Visible.VIEW_ENTITY_LIST, Templates.Values.HIDDEN);
        }
        properties.put(Templates.Sections.REMOTES, Sections.buildRemotesSection());
        properties.put(Templates.Sections.ITEMS_TREE, TreeView.buildTreeSection(itemId));
        properties.put(Templates.Sections.ENTITIES_LIST, ListView.buildEntityListSection(itemId));
        properties.put(Templates.Sections.METADATA, getMetadataPart(itemId));
        page += Builder.buildPagePart(Templates.BODY, properties);

        page += Builder.getTemplate(Templates.FOOTER);
        return Builder.clearTags(page);
    }

    public static String getRemoteSetupPage(String itemId) {
        Map<String, String> properties = new HashMap<>();

        String page = Builder.buildPagePart(Templates.REMOTE_HEADER, properties);
        if (itemId.isEmpty()) {
            // show entitylist
            page += Builder.fillAttributes(Builder.fillSections(Builder.getTemplate(Templates.REMOTE_BODY_ENTITY_LIST)),
                    properties);
        } else {
            // Hide on webviews:
            properties.put(Templates.Visible.ENTITY, Templates.Values.HIDDEN);
            properties.put(Templates.Tags.BUTTON_LINK, Templates.Values.HIDDEN);

            // show metadata of entity
            properties.put(Templates.Sections.METADATA, getMetadataPart(itemId, properties));

            page += Builder.buildPagePart(Templates.REMOTE_BODY_METADATA, properties);
        }
        page += Builder.getTemplate(Templates.REMOTE_FOOTER);
        return Builder.clearTags(page);
    }

    public static String getMetadataPart(String itemId) {
        return getMetadataPart(itemId, new HashMap<String, String>());
    }

    public static String getMetadataPart(String itemId, Map<String, String> properties) {
        if (itemId.isEmpty()) {
            LOGGER.warn("Item id is empty");
            return buildErrorMessage("Not a valid item provided");
        }
        final MappingData mappingData = MappingRegistry.getMappingDataOrNew(itemId);

        if (!mappingData.hasMetadata()) {
            // no metadata, build clean empty page
            return buildMetadataPartNew(itemId);
        }

        if (mappingData.mappedMetadata().isEntity()) {
            properties.putAll(Settings.getPropertiesItemIsEntity(mappingData));
            properties.put(Templates.Tags.METADATA_TITLE, Templates.Titles.ENTITY);
            properties.put(Templates.Tags.ENTITY_STATE, mappingData.mappedEntity().getState());
            properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.ENTITY);
            properties.put(Templates.Tags.CONFIG_TYPE_ENTITY, Templates.Values.CHECKED);
            properties.put(Templates.Visible.CONFIG_TYPE_GROUP, Templates.Values.HIDDEN);

        } else if (mappingData.mappedMetadata().isGroup()) {
            properties.putAll(Settings.getPropertiesItemIsGroup(mappingData));
            properties.put(Templates.Tags.METADATA_TITLE, Templates.Titles.ENTITY);
            properties.put(Templates.Tags.ENTITY_STATE, mappingData.mappedEntity().getState());
            properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.GROUP);
            properties.put(Templates.Tags.CONFIG_TYPE_GROUP, Templates.Values.CHECKED);
            properties.put(Templates.Visible.CONFIG_TYPE_ENTITY, Templates.Values.HIDDEN);

        } else if (mappingData.mappedMetadata().isMember()) {
            properties.putAll(Settings.getPropertiesItemIsMember(mappingData));
            properties.put(Templates.Tags.METADATA_TITLE, Templates.Titles.ITEM);
            properties.put(Templates.Visible.ENTITY_STATE, Templates.Values.HIDDEN);
            properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.MEMBER);
            if (mappingData.mappedItem().getMembers().isEmpty()) {
                properties.put(Templates.Visible.CONFIG_TYPE_GROUP, Templates.Values.HIDDEN);
            }
        } else if (mappingData.mappedMetadata().isExcluded()) {
            properties.putAll(Settings.getPropertiesItemIsExcluded(mappingData));
            properties.put(Templates.Tags.METADATA_TITLE, Templates.Titles.ITEM);
            properties.put(Templates.Visible.ENTITY_STATE, Templates.Values.HIDDEN);
            properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.EXCLUDE);
        }

        properties.put(Templates.Tags.METADATA_ITEM_ID, itemId);
        properties.put(Templates.Tags.METADATA_ITEM_NAME, mappingData.getItemLabel());
        properties.put(Templates.Tags.METADATA_ITEM_DETAILS, ItemFunctions.getItemDetails(itemId));
        properties.put(Templates.Tags.NAME, mappingData.mappedMetadata().getEntityName());

        String page = Builder.buildPagePart(Templates.METADATA_HEADER, properties);
        page += Builder.buildPagePart(Templates.METADATA_BODY, mappingData, Settings.getConfigValues(mappingData),
                properties);
        page += Builder.buildPagePart(Templates.METADATA_FOOTER, properties);
        return Builder.clearTags(page);
    }

    public static String getMetadataConfigPart(String path) {
        if (Objects.isNull(path) || path.isEmpty() || path.split("/").length < 2) {
            return "";
        }
        final String configtype = path.split("/", -1)[0];

        final String itemId = path.split("/", -1)[1];
        if (itemId.equals(TREE_ROOTITEM_ID_MODEL) || itemId.equals(TREE_ROOTITEM_ID_NOT_IN_MODEL)) {
            return "";
        }
        final Item item = ItemFunctions.getItemById(itemId);
        if (item == null) {
            LOGGER.warn("Item in path {} doesnot exist", path);
            return buildErrorMessage("Not a valid item provided");
        }

        EntityType entityType;
        if (path.split("/", -1).length > 2 && !path.split("/", -1)[2].isEmpty()) {
            entityType = EntityType.parse(path.split("/", -1)[2]);
        } else {
            entityType = ItemFunctions.discoverEntityType(item);
        }

        Metadata metadata;
        if (configtype.equals(CONFIGTYPE_ENTITY)) {
            metadata = new Metadata(new MetadataKey(ConfigStore.getNamespace(), itemId), entityType.toString(), null);
        } else {
            Map<String, Object> configValues = new HashMap<>();
            configValues.put(MetadataParameterNames.ConfigKeys.TYPE, entityType);
            metadata = new Metadata(new MetadataKey(ConfigStore.getNamespace(), itemId), configtype, configValues);
        }

        final MappingData mappingData = new MappingData(metadata);
        Map<String, String> properties = new HashMap<>();
        switch (configtype) {
            case "entity":
                properties = Settings.getPropertiesItemIsEntity(mappingData);
                properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.ENTITY);
                break;
            case "group":
                properties = Settings.getPropertiesItemIsGroup(mappingData);
                // TODO add scenario where config section must be shown
                // properties.remove(Templates.Visible.SECTION_CONFIG_TYPE);
                properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.GROUP);
                break;
            case "member":
                properties = Settings.getPropertiesItemIsMember(mappingData);
                properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.MEMBER);
                break;
            case "exclude":
                properties = Settings.getPropertiesItemIsExcluded(mappingData);
                properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.EXCLUDE);
                break;
            default:
                break;
        }

        if (ItemFunctions.hasMemberItems(item)) {
            properties.put(Templates.Tags.CONFIG_TYPE_ENTITY_TEXT,
                    String.format("%s'%s'", Templates.Texts.SIMPLE_ENTITY, ItemFunctions.getItemName(itemId)));
            properties.put(Templates.Tags.CONFIG_TYPE_GROUP_TEXT,
                    String.format("%s'%s'", Templates.Texts.ADVANCED_ENTITY, ItemFunctions.getItemName(itemId)));
        } else {
            properties.put(Templates.Visible.CONFIG_TYPE_GROUP, Templates.Values.HIDDEN);
            properties.put(Templates.Tags.CONFIG_TYPE_ENTITY_TEXT,
                    String.format("%s'%s'", Templates.Texts.SIMPLE_ENTITY, ItemFunctions.getItemName(itemId)));
        }
        if (ItemFunctions.hasMappedParents(itemId)) {
            properties.put(Templates.Tags.CONFIG_TYPE_MEMBER_TEXT,
                    Templates.Texts.MEMBER_OF + Builder.buildListLinkedItems(ItemFunctions.getParentItems(item)));
            properties.put(Templates.Tags.CONFIG_TYPE_EXCLUDE_TEXT, String.format("%s'%s'",
                    Templates.Texts.EXCLUDE_FROM, Builder.buildListNames(ItemFunctions.getParentItems(item))));
        } else {
            properties.put(Templates.Visible.CONFIG_TYPE_EXCLUDE, Templates.Values.HIDDEN);
            properties.put(Templates.Visible.CONFIG_TYPE_MEMBER, Templates.Values.HIDDEN);
        }

        Map<String, Object> configValues = new HashMap<>();
        configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_FOR_ITEM, item.getClass());
        configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_VALUE, entityType);
        if (mappingData.mappedItem().hasGroupFunction()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_ITEM_HAS_FUNCTION, Boolean.TRUE);
        }
        if (mappingData.mappedItem().isReadOnlyItem()) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_ITEM_IS_READONLY, Boolean.TRUE);
        }

        final EnumSet<EntityType> mapping = Mappings.ITEM_TYPE_ENTITY_TYPE.get(item.getClass());
        if (Objects.nonNull(mapping) && mapping.contains(entityType)) {
            properties.put(Templates.Tags.SUGGESTED, Templates.Texts.SUGGESTED);
        }

        properties.put(Templates.Tags.BUTTON_DELETE, Templates.Values.HIDDEN);
        properties.put(Templates.Tags.BUTTON_LINK, Templates.Values.HIDDEN);

        properties.put(Templates.Tags.METADATA_ITEM_ID, itemId);
        properties.put(Templates.Tags.METADATA_ITEM_NAME, mappingData.getItemLabel());
        properties.put(Templates.Tags.METADATA_ITEM_DETAILS, ItemFunctions.getItemDetails(itemId));

        String page = Builder.buildPagePart(Templates.METADATA_HEADER, properties);
        page += Builder.buildPagePart(Templates.METADATA_BODY, mappingData, Settings.getConfigValues(mappingData),
                properties);
        page += Builder.buildPagePart(Templates.METADATA_FOOTER, properties);
        return Builder.clearTags(page);
    }

    public static String buildMetadataPartNew(String itemId) {
        if (itemId.isEmpty()) {
            LOGGER.warn("Item id is empty");
            return buildErrorMessage("Not a valid item provided");
        }

        if (itemId.equals(TREE_ROOTITEM_ID_MODEL) || itemId.equals(TREE_ROOTITEM_ID_NOT_IN_MODEL)) {
            return "";
        }
        Map<String, String> properties = new HashMap<>();
        Map<String, Object> configValues = new HashMap<>();

        properties.put(Templates.Tags.BUTTON_DELETE, Templates.Values.HIDDEN);
        properties.put(Templates.Tags.BUTTON_LINK, Templates.Values.HIDDEN);

        properties.put(Templates.Tags.METADATA_TITLE, Templates.Titles.ITEM);
        properties.put(Templates.Visible.ENTITY_STATE, Templates.Values.HIDDEN);
        properties.put(Templates.Tags.METADATA_ITEM_ID, itemId);
        properties.put(Templates.Tags.METADATA_ITEM_NAME, ItemFunctions.getItemName(itemId));
        properties.put(Templates.Tags.METADATA_ITEM_DETAILS, ItemFunctions.getItemDetails(itemId));

        final Item item = ItemFunctions.getItemById(itemId);
        if (item == null) {
            LOGGER.warn("Item id {} doesnot exist", itemId);
            return buildErrorMessage("Not a valid item provided");
        }

        if (!Utils.hasGroupFunction(item) && ItemFunctions.hasMemberItems(item)) {
            properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.GROUP);
            properties.put(Templates.Tags.CONFIG_TYPE_GROUP, Templates.Values.CHECKED);
            properties.put(Templates.Visible.CONFIG_TYPE_ENTITY, Templates.Values.HIDDEN);
            properties.put(Templates.Tags.CONFIG_TYPE_GROUP_TEXT,
                    String.format("%s'%s'", Templates.Texts.ADVANCED_ENTITY, ItemFunctions.getItemName(itemId)));

        } else {
            properties.put(Templates.Tags.METADATA_CONFIG_TYPE, Templates.Values.ENTITY);
            properties.put(Templates.Tags.CONFIG_TYPE_ENTITY, Templates.Values.CHECKED);
            properties.put(Templates.Visible.CONFIG_TYPE_GROUP, Templates.Values.HIDDEN);
            properties.put(Templates.Tags.CONFIG_TYPE_ENTITY_TEXT,
                    String.format("%s'%s'", Templates.Texts.SIMPLE_ENTITY, ItemFunctions.getItemName(itemId)));
        }
        if (ItemFunctions.hasMappedParents(itemId)) {
            for (Item parentItem : ItemFunctions.getParentItems(item)) {
                final MappingData parent = MappingRegistry.getMappingData(parentItem);
                if (parent == null) {
                    continue;
                }
                if (!Mappings.hasItemClassFeaturesForEntityType(item.getClass(),
                        parent.mappedEntity().getEntity().entityType)) {
                    properties.put(Templates.Visible.CONFIG_TYPE_MEMBER, Templates.Values.HIDDEN);
                }
            }
            properties.put(Templates.Tags.CONFIG_TYPE_MEMBER_TEXT,
                    Templates.Texts.MEMBER_OF + Builder.buildListLinkedItems(ItemFunctions.getParentItems(item)));
            properties.put(Templates.Tags.CONFIG_TYPE_EXCLUDE_TEXT, String.format("%s'%s'",
                    Templates.Texts.EXCLUDE_FROM, Builder.buildListNames(ItemFunctions.getParentItems(item))));
        } else {
            properties.put(Templates.Visible.CONFIG_TYPE_EXCLUDE, Templates.Values.HIDDEN);
            properties.put(Templates.Visible.CONFIG_TYPE_MEMBER, Templates.Values.HIDDEN);
        }
        configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_FOR_ITEM, item.getClass());
        configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_TYPE_VALUE, ItemFunctions.discoverEntityType(item));
        if (Utils.hasGroupFunction(item)) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_ITEM_HAS_FUNCTION, Boolean.TRUE);
        }
        if (Utils.isReadOnly(item)) {
            configValues.put(Templates.Controls.CONTROL_DROPDOWN_ENTITY_ITEM_IS_READONLY, Boolean.TRUE);
        }

        final EnumSet<EntityType> mapping = Mappings.ITEM_TYPE_ENTITY_TYPE.get(item.getClass());
        if (Objects.nonNull(mapping) && mapping.contains(ItemFunctions.discoverEntityType(item))) {
            properties.put(Templates.Tags.SUGGESTED, Templates.Texts.SUGGESTED);
        }

        properties.put(Templates.Visible.NEW, Templates.Values.HIDDEN);

        String page = Builder.buildPagePart(Templates.METADATA_HEADER, properties);
        page += Builder.buildPagePart(Templates.METADATA_BODY, configValues, properties);
        page += Builder.buildPagePart(Templates.METADATA_FOOTER, properties);
        return Builder.clearTags(page);
    }

    public static String buildErrorMessage(String text) {
        Map<String, String> properties = new HashMap<>();
        if (text.isEmpty()) {
            properties.put(Templates.Visible.ERROR_MESSAGE, Templates.Values.HIDDEN);
        } else {
            properties.put(Templates.Tags.ERROR_MESSAGE, text);
        }
        return Builder.buildPagePart(Templates.ERROR, properties);
    }
}
