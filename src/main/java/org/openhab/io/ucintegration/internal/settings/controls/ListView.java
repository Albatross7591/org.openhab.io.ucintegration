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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.io.ucintegration.internal.mapping.MappingMetadata;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.settings.page.Builder;
import org.openhab.io.ucintegration.internal.settings.page.Templates;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * build listviews for the integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class ListView {
    public static final String buildEntityListSection() {
        return buildEntityListSection(null);
    }

    public static final String buildEntityListSection(@Nullable String entityId) {
        String listSection = "";
        List<Entity> entities = MappingRegistry.getEntities().stream().collect(Collectors.toList());
        entities.sort((Entity e1, Entity e2) -> e1.getDefaultName().compareToIgnoreCase(e2.getDefaultName()));

        for (Entity entity : entities) {
            Map<String, String> attributes = new HashMap<>();
            attributes.put(Templates.Tags.ID, entity.entityId);
            attributes.put(Templates.Tags.NAME, entity.getDefaultName());
            attributes.put(Templates.Tags.SEMANTICS, entity.entityType.toTitleCase());
            attributes.put(Templates.Tags.ICON, entity.entityType.getIcon());
            if (entity.entityId.equals(entityId)) {
                attributes.put(Templates.Tags.STATUS, Templates.Values.SELECTED);
            }
            listSection += Builder.buildPagePart(Templates.CONTROL_LISTITEM, attributes);
        }
        return listSection;
    }

    public static final String buildItemListSection() {
        return buildItemListSection(null);
    }

    public static final String buildItemListSection(@Nullable String itemId) {
        List<Item> items = ItemFunctions.getAllItems().stream().collect(Collectors.toList());
        items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));
        return buildItemList(items, itemId);
    }

    public static final String buildItemListSectionWithFilter(Set<Class<?>> classes) {
        List<Item> items = ItemFunctions.getAllItems().stream().filter(i -> classes.contains(i.getClass()))
                .collect(Collectors.toList());
        items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));

        return buildItemList(items, null);
    }

    @SuppressWarnings("null")
    public static final String buildItemListSectionWithFilter(String name) {
        List<Item> items = ItemFunctions.getAllItems().stream()
                .filter(i -> (i.getName().toLowerCase().contains(name.toLowerCase())
                        || (Objects.nonNull(i.getLabel()) && i.getLabel().toLowerCase().contains(name.toLowerCase()))))
                .collect(Collectors.toList());
        items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));

        return buildItemList(items, null);
    }

    @SuppressWarnings("null")
    public static final String buildItemListSectionWithFilter(Set<Class<?>> classes, String name) {
        List<Item> items = ItemFunctions.getAllItems().stream()
                .filter(i -> (classes.contains(i.getClass()) && (i.getName().toLowerCase().contains(name.toLowerCase())
                        || (Objects.nonNull(i.getLabel()) && i.getLabel().toLowerCase().contains(name.toLowerCase())))))
                .collect(Collectors.toList());
        items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));

        return buildItemList(items, null);
    }

    public static final String buildItemListSectionMembers(String groupItemId, String name,
            @Nullable Set<Class<?>> classes) {
        List<Item> items = new ArrayList<Item>();
        final Optional<Item> rootItem = Optional.ofNullable(ItemFunctions.getItemById(groupItemId));
        if (rootItem.isPresent()) {
            if (Objects.isNull(classes) && name.isEmpty()) {
                items = ItemFunctions.getMemberItems(rootItem).stream().collect(Collectors.toList());
            } else if (name.isEmpty()) {
                final Set<Class<?>> searchClasses = Objects.requireNonNull(classes);
                items = ItemFunctions.getMemberItems(rootItem).stream()
                        .filter(i -> (searchClasses.contains(i.getClass()))).collect(Collectors.toList());
            } else if (Objects.isNull(classes)) {
                items = ItemFunctions.getMemberItems(rootItem).stream()
                        .filter(i -> (i.getName().toLowerCase().contains(name.toLowerCase()) || (Objects
                                .requireNonNullElse(i.getLabel(), "").toLowerCase().contains(name.toLowerCase()))))
                        .collect(Collectors.toList());
            } else {
                items = ItemFunctions.getMemberItems(rootItem).stream().filter(i -> (classes.contains(i.getClass())
                        && (i.getName().toLowerCase().contains(name.toLowerCase()) || (Objects
                                .requireNonNullElse(i.getLabel(), "").toLowerCase().contains(name.toLowerCase())))))
                        .collect(Collectors.toList());
            }
            items.sort((Item i1, Item i2) -> Utils.requireNonNullOrBlankElse(i1.getLabel(), i1.getName())
                    .compareToIgnoreCase(Utils.requireNonNullOrBlankElse(i2.getLabel(), i2.getName())));
        }
        return buildItemList(items, null);
    }

    public static final String buildItemList(List<Item> items, @Nullable String itemId) {
        String listSection = "";
        for (Item item : items) {
            Map<String, String> attributes = new HashMap<>();
            String semantics = "";
            final Metadata metadata = MetadataFunctions.getMetadataItemSemantics(item);
            if (Objects.nonNull(metadata)) {
                semantics = metadata.getValue().split("_")[0];
            }

            attributes.put(Templates.Tags.ID, item.getName());
            attributes.put(Templates.Tags.NAME, Utils.requireNonNullOrBlankElse(item.getLabel(), item.getName()));
            attributes.put(Templates.Tags.SEMANTICS, semantics);
            attributes.put(Templates.Tags.ICON, Builder.getIcon(item, semantics,
                    new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item))));
            if (item.getName().equals(itemId)) {
                attributes.put(Templates.Tags.STATUS, Templates.Values.SELECTED);
            }
            listSection += Builder.buildPagePart(Templates.CONTROL_LISTITEM, attributes);
        }
        return listSection;
    }
}
