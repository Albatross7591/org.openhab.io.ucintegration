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
package org.openhab.io.ucintegration.internal.openhab.metadata;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.core.items.MetadataKey;
import org.openhab.core.items.MetadataRegistry;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.config.ConfigStore;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.osgi.service.component.annotations.Reference;

/**
 * class to handle interaction with openHAB metadataregistry
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MetadataFunctions {

    @Reference
    private static final MetadataRegistry METADATA = UcIntegrationServiceContext.getMetadataRegistry();

    @Nullable
    public static Metadata getMetadata(MetadataKey key) {
        return METADATA.get(key);
    }

    @Nullable
    public static Metadata getMetadata(String namespace, String itemId) {
        return METADATA.get(new MetadataKey(namespace, itemId));
    }

    public static List<Metadata> getMetadataItems(String itemId) {
        return METADATA.getAll().stream().filter(m -> m.getUID().getItemName().equals(itemId))
                .collect(Collectors.toList());
    }

    @Nullable
    public static Metadata getMetadataItemIntegrationData(Item item) {
        return getMetadataItemIntegrationData(item.getName());
    }

    @Nullable
    public static Metadata getMetadataItemIntegrationData(String itemId) {
        return getMetadata(ConfigStore.getNamespace(), itemId);
    }

    @Nullable
    public static Metadata getMetadataItemSemantics(Item item) {
        return getMetadataItemSemantics(item.getName());
    }

    @Nullable
    public static Metadata getMetadataItemSemantics(String itemId) {
        return getMetadata(MetadataParameterNames.NAMESPACE_SEMANTICS, itemId);
    }

    public static Hashtable<String, Metadata> getMetadataItemsIntegration() {
        Hashtable<String, Metadata> availableItems = new Hashtable<>();
        for (Metadata metadata : METADATA.getAll().stream()
                .filter(m -> m.getUID().getNamespace().equals(ConfigStore.getNamespace())
                        && !m.getValue().equalsIgnoreCase(MetadataParameterNames.Values.EXCLUDE)
                        && !m.getValue().equalsIgnoreCase(MetadataParameterNames.Values.MEMBER)
                        && !m.getValue().equalsIgnoreCase(MetadataParameterNames.Values.ERROR))
                .collect(Collectors.toList())) {
            availableItems.putIfAbsent(metadata.getUID().getItemName(), metadata);
        }
        return availableItems;
    }

    @SuppressWarnings("null")
    private static List<Metadata> getMetadataItemsIntegrationFeature(String feature) {
        return METADATA.getAll().stream()
                .filter(m -> m.getUID().getNamespace().equals(ConfigStore.getNamespace())
                        && m.getConfiguration().containsKey(MetadataParameterNames.ConfigKeys.FEATURES)
                        && Objects.nonNull(m.getConfiguration().get(MetadataParameterNames.ConfigKeys.FEATURES))
                        && m.getConfiguration().get(MetadataParameterNames.ConfigKeys.FEATURES).toString().toLowerCase()
                                .contains(feature.toLowerCase()))
                .collect(Collectors.toList());
    }

    public static List<Metadata> getMetadataItemsIntegrationFeatures(EntityFeatures feature) {
        return getMetadataItemsIntegrationFeature(feature.toString());
    }

    public static List<Metadata> getMetadataItemsIntegrationFeatures(String features) {
        List<Metadata> result = new ArrayList<Metadata>();
        for (String feature : features.split(",")) {
            result.addAll(getMetadataItemsIntegrationFeature(feature));
        }
        return result;
    }

    public static List<Metadata> getMetadataItemsIntegrationFeatures(List<EntityFeatures> features) {
        List<Metadata> result = new ArrayList<Metadata>();
        for (EntityFeatures feature : features) {
            result.addAll(getMetadataItemsIntegrationFeature(feature.toString()));
        }
        return result;
    }

    public static List<Metadata> getMetadataNamespace(String namespace) {
        return METADATA.getAll().stream().filter(m -> m.getUID().getNamespace().equals(namespace))
                .collect(Collectors.toList());
    }

    public static String getMetadataUnit(String itemId) {
        final Optional<Metadata> data = Optional
                .ofNullable(METADATA.get(new MetadataKey(MetadataParameterNames.NAMESPACE_UNIT, itemId)));
        return data.isPresent() ? data.get().getValue() : "";
    }

    public static void addMetadata(Metadata metadata) {
        METADATA.add(metadata);
    }

    public static void addMetadata(String itemId, String value) {
        addMetadata(new Metadata(new MetadataKey(ConfigStore.getNamespace(), itemId), value, null));
    }

    public static void addMetadata(Item item, String value) {
        addMetadata(new Metadata(new MetadataKey(ConfigStore.getNamespace(), item.getName()), value, null));
    }

    public static void addMetadata(String namespace, Item item, String value) {
        addMetadata(new Metadata(new MetadataKey(namespace, item.getName()), value, null));
    }

    public static void addMetadata(String itemId, String value, Map<String, Object> config) {
        addMetadata(new Metadata(new MetadataKey(ConfigStore.getNamespace(), itemId), value, config));
    }

    public static void addMetadata(Item item, String value, Map<String, Object> config) {
        addMetadata(new Metadata(new MetadataKey(ConfigStore.getNamespace(), item.getName()), value, config));
    }

    public static @Nullable Metadata deleteMetadata(MetadataKey key) {
        return METADATA.remove(key);
    }

    public static @Nullable Metadata deleteMetadata(String itemId) {
        return deleteMetadata(new MetadataKey(ConfigStore.getNamespace(), itemId));
    }

    public static @Nullable Metadata updateMetadata(Metadata metadata) {
        return METADATA.update(metadata);
    }

    public static @Nullable Metadata updateMetadata(Item item, String value) {
        return updateMetadata(item.getName(), value);
    }

    public static @Nullable Metadata updateMetadata(String itemId, String value) {
        final Optional<Metadata> metadata = Optional.ofNullable(getMetadataItemIntegrationData(itemId));
        if (metadata.isEmpty()) {
            return null;
        }
        return updateMetadata(new Metadata(metadata.get().getUID(), value, metadata.get().getConfiguration()));
    }

    public static @Nullable Metadata updateMetadata(String itemId, Map<String, Object> config) {
        final Optional<Metadata> metadata = Optional.ofNullable(getMetadataItemIntegrationData(itemId));
        if (metadata.isEmpty()) {
            return null;
        }
        return updateMetadata(new Metadata(metadata.get().getUID(), metadata.get().getValue(), config));
    }

    public static @Nullable Metadata updateMetadata(String itemId, String value, Map<String, Object> config) {
        final Optional<Metadata> metadata = Optional.ofNullable(getMetadataItemIntegrationData(itemId));
        if (metadata.isEmpty()) {
            return null;
        }
        return updateMetadata(new Metadata(metadata.get().getUID(), value, config));
    }

    public static Boolean itemHasIntegrationMetadata(String itemId) {
        return Optional.ofNullable(getMetadataItemIntegrationData(itemId)).isPresent();
    }

    public static Boolean itemHasIntegrationMetadata(Item item) {
        return Optional.ofNullable(getMetadataItemIntegrationData(item)).isPresent();
    }
}
