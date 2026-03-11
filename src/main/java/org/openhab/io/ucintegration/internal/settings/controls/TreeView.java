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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.SEMANTICS_VALUE_POINT;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.TREE_ROOTITEM_ID_MODEL;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.TREE_ROOTITEM_ID_NOT_IN_MODEL;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.io.ucintegration.internal.mapping.MappingMetadata;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.settings.page.Builder;
import org.openhab.io.ucintegration.internal.settings.page.Templates;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * build treeviews for the integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class TreeView {
    public static final String buildTreeSection() {
        return buildTreeSection(null);
    }

    public static final String buildTreeSection(@Nullable String selectedItemId) {
        String rootNodes = "";
        LinkedHashSet<String> pathSelectedItem = getPathToItem(selectedItemId);

        // get root items in model
        Map<String, String> attrib = new HashMap<>();
        attrib.put(Templates.Tags.ICON, Templates.Icons.MODEL);
        attrib.put(Templates.Tags.ID, TREE_ROOTITEM_ID_MODEL);
        attrib.put(Templates.Tags.NAME, "Model");
        attrib.put(Templates.Tags.SEMANTICS, "Folder");
        attrib.put(Templates.Tags.NODE_STATUS, Templates.Values.EXPANDED);
        attrib.put(Templates.Tags.VISIBLE, Templates.Values.SHOWN);
        attrib.put(Templates.Tags.MEMBERS, getRootItemsModel(pathSelectedItem));
        rootNodes += Builder.buildPagePart(Templates.CONTROL_TREEITEM, attrib);

        // get root items not visible in model
        attrib = new HashMap<>();
        attrib.put(Templates.Tags.ICON, Templates.Icons.ITEMS);
        attrib.put(Templates.Tags.ID, TREE_ROOTITEM_ID_NOT_IN_MODEL);
        attrib.put(Templates.Tags.NAME, "Not in model");
        attrib.put(Templates.Tags.SEMANTICS, "Folder");
        attrib.put(Templates.Tags.NODE_STATUS, Templates.Values.COLLAPSED);
        attrib.put(Templates.Tags.VISIBLE, Templates.Values.HIDDEN);
        attrib.put(Templates.Tags.MEMBERS, getRootItemsNotInModel(pathSelectedItem));
        rootNodes += Builder.buildPagePart(Templates.CONTROL_TREEITEM, attrib);

        return rootNodes;
    }

    private static final String buildSelectedNodeSection(Item item, Integer level,
            LinkedHashSet<String> pathSelectedItem) {
        Map<String, String> attributes;
        LinkedHashSet<String> copyOfPath = new LinkedHashSet<String>(pathSelectedItem);
        String selectedNode = "";
        level += 1;
        if (!copyOfPath.isEmpty()) {
            copyOfPath.removeLast();
        }
        if (Utils.hasGroupFunction(item)) {
            return ""; // don't add child items of item with group function
        }
        List<Item> items = ItemFunctions.getMemberItems(item);
        items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));
        for (Item memberItem : items) {
            attributes = getAttributes(memberItem, copyOfPath);
            if (!copyOfPath.isEmpty() && memberItem.getName().equals(copyOfPath.getLast())) {
                attributes.put(Templates.Tags.MEMBERS, buildSelectedNodeSection(memberItem, level, copyOfPath));
            } else {
                attributes.put(Templates.Tags.MEMBERS, "");
            }
            selectedNode += Builder.buildPagePart(Templates.CONTROL_TREEITEM, attributes);
        }
        return selectedNode;
    }

    public static final String buildSingleNode(String itemId, @Nullable Set<Class<?>> classes) {
        Map<String, String> attributes = new HashMap<>();
        LinkedHashSet<String> pathSelectedItem = new LinkedHashSet<String>();
        pathSelectedItem.add(itemId);

        final Item rootItem = ItemFunctions.getItemById(itemId);
        if (Objects.nonNull(rootItem)) {
            attributes = getAttributes(rootItem, pathSelectedItem);
            String childNodes = "";
            List<Item> items;
            if (Objects.isNull(classes)) {
                items = ItemFunctions.getMemberItems(rootItem);
                items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                        .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));
            } else {
                items = ItemFunctions.getMemberItems(rootItem).stream().filter(i -> classes.contains(i.getClass()))
                        .collect(Collectors.toList());
                items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                        .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));
            }
            for (Item memberItem : items) {
                childNodes += Builder.buildPagePart(Templates.CONTROL_TREEITEM,
                        getAttributes(memberItem, new LinkedHashSet<String>()));
            }

            attributes.put(Templates.Tags.MEMBERS, childNodes);
        }

        return Builder.buildPagePart(Templates.CONTROL_TREEITEM, attributes);
    }

    public static final String buildNodeMembersSection(String itemId) {
        LinkedHashSet<String> pathSelectedItem = new LinkedHashSet<String>();
        if (itemId.equals(TREE_ROOTITEM_ID_MODEL)) {
            return getRootItemsModel(pathSelectedItem);
        }
        if (itemId.equals(TREE_ROOTITEM_ID_NOT_IN_MODEL)) {
            return getRootItemsNotInModel(pathSelectedItem);
        }

        String nodeMembers = "";
        final Item item = ItemFunctions.getItemById(itemId);
        if (Objects.nonNull(item)) {
            if (Utils.hasGroupFunction(item)) {
                return ""; // don't add child items of item with group function
            }
            List<Item> items = ItemFunctions.getMemberItems(item);
            items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                    .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));

            for (Item memberItem : items) {
                nodeMembers += Builder.buildPagePart(Templates.CONTROL_TREEITEM,
                        getAttributes(memberItem, pathSelectedItem));
            }
        }

        return nodeMembers;
    }

    private static final Map<String, String> getAttributes(Item item, LinkedHashSet<String> path) {
        Map<String, String> attributes = new HashMap<>();
        String semantics = "";
        Metadata metadataItem = MetadataFunctions.getMetadataItemSemantics(item);
        if (Objects.nonNull(metadataItem)) {
            semantics = metadataItem.getValue().split("_")[0];
        }
        if (!path.isEmpty() && item.getName().equals(path.getFirst())) {
            attributes.put(Templates.Tags.STATUS, Templates.Values.SELECTED);
        }
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));

        attributes.put(Templates.Tags.ICON, Builder.getIcon(item, semantics, metadata));
        attributes.put(Templates.Tags.ID, item.getName());
        attributes.put(Templates.Tags.NAME, Utils.requireNonNullOrBlankElse(item.getLabel(), item.getName()));

        if (Objects.nonNull(metadata) && (metadata.isEntity() || metadata.isGroup())) {
            attributes.put(Templates.Tags.SEMANTICS, metadata.getEntityType().toTitleCase());
        } else if (metadata.isMember()) {
            attributes.put(Templates.Tags.SEMANTICS, "Feature");
        } else if (semantics.equalsIgnoreCase(SEMANTICS_VALUE_POINT)) {
            attributes.put(Templates.Tags.SEMANTICS, String.format("%s (%s)", semantics, item.getType()));
        } else if (semantics.isEmpty() && item.getTags().isEmpty()) {
            if (item.getType().equalsIgnoreCase(Templates.Tags.GROUP)) {
                attributes.put(Templates.Tags.SEMANTICS, "Group");
            } else {
                attributes.put(Templates.Tags.SEMANTICS,
                        String.format("%s (%s)", SEMANTICS_VALUE_POINT, item.getType()));
            }
        } else {
            attributes.put(Templates.Tags.SEMANTICS, semantics);
        }

        if (!ItemFunctions.hasMemberItems(item) || Utils.hasGroupFunction(item)) {
            attributes.put(Templates.Tags.NODE_STATUS, Templates.Values.HIDDEN);
            attributes.put(Templates.Tags.VISIBLE, Templates.Values.HIDDEN);
        } else if (!path.isEmpty() && path.getLast().contains(item.getName())) {
            attributes.put(Templates.Tags.NODE_STATUS, Templates.Values.EXPANDED);
            attributes.put(Templates.Tags.VISIBLE, Templates.Values.SHOWN);
        } else {
            attributes.put(Templates.Tags.NODE_STATUS, Templates.Values.COLLAPSED);
            attributes.put(Templates.Tags.VISIBLE, Templates.Values.HIDDEN);
        }
        return attributes;
    }

    private static final LinkedHashSet<String> getPathToItem(@Nullable String item) {
        if (Objects.isNull(item) || item.isEmpty()) {
            return new LinkedHashSet<String>();
        }

        LinkedHashSet<String> path = new LinkedHashSet<String>();
        String itemId = item;

        // if parent(s) are specified add them first
        if (item.contains("/")) {
            for (String pathPart : item.split("/")) {
                path.addFirst(pathPart);
            }
            itemId = item.split("/")[0]; // continue then with the highest parent
        }

        if (!itemId.isEmpty()) {
            Item pathItem = ItemFunctions.getItemById(itemId);
            if (Objects.nonNull(pathItem)) {
                path.add(pathItem.getName());
                while (!pathItem.getGroupNames().isEmpty()) {
                    // only take first parent (make simple path)
                    pathItem = ItemFunctions.getItemById(pathItem.getGroupNames().get(0));

                    if (Objects.nonNull(pathItem)) {
                        path.add(pathItem.getName());
                    } else {
                        // item not found!
                        return new LinkedHashSet<String>();
                    }
                }
            }
        }
        return path;
    }

    private static final String getRootItemsModel(LinkedHashSet<String> pathSelectedItem) {
        // get root items in model
        List<Item> items = ItemFunctions.getModelRootItems();
        items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));

        String treeNodes = "";
        for (Item rootItem : items) {
            Map<String, String> attributes = new HashMap<>();
            attributes = getAttributes(rootItem, pathSelectedItem);
            if (!pathSelectedItem.isEmpty() && rootItem.getName().equals(pathSelectedItem.getLast())) {
                attributes.put(Templates.Tags.MEMBERS, buildSelectedNodeSection(rootItem, 0, pathSelectedItem));
            } else {
                attributes.put(Templates.Tags.MEMBERS, "");
            }
            treeNodes += Builder.buildPagePart(Templates.CONTROL_TREEITEM, attributes);
        }
        return treeNodes;
    }

    private static final String getRootItemsNotInModel(LinkedHashSet<String> pathSelectedItem) {
        // get root items not visible in model
        List<Item> items = ItemFunctions.getNotInModelRootItems();
        items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));

        String treeNodes = "";
        for (Item notModelItem : items) {
            Map<String, String> attributes = new HashMap<>();
            attributes = getAttributes(notModelItem, pathSelectedItem);
            if (!pathSelectedItem.isEmpty() && notModelItem.getName().equals(pathSelectedItem.getLast())) {
                attributes.put(Templates.Tags.MEMBERS, buildSelectedNodeSection(notModelItem, 0, pathSelectedItem));
            } else {
                attributes.put(Templates.Tags.MEMBERS, "");
            }
            treeNodes += Builder.buildPagePart(Templates.CONTROL_TREEITEM, attributes);
        }

        return treeNodes;
    }
}
