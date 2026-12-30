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
package org.openhab.io.ucintegration.internal.mapping;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.WEBVIEW_ID;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistant;
import org.openhab.io.ucintegration.internal.uc.entity.webview.Webview;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityState;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class builds a registry of all available {@link MappingData} for UC remotes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MappingRegistry {
    private volatile static HashMap<String, MappingData> mappings = new HashMap<>();
    private static final Logger LOGGER = LoggerFactory.getLogger(MappingRegistry.class);

    public static void build() {
        mappings.clear();

        // define setup webview
        final MappingData mappingDataWebview = new MappingData(new Webview(WEBVIEW_ID));
        mappings.put(mappingDataWebview.getId(), mappingDataWebview);
        updateEntityState(mappingDataWebview);

        // if voice STT(s) are installed, add a Voice Assistant entity
        final Optional<VoiceAssistant> voiceAssistant = Optional.ofNullable(VoiceFunctions.getVoiceAssistant());
        if (voiceAssistant.isPresent()) {
            final MappingData mappingData = new MappingData(voiceAssistant.get());
            mappings.put(mappingData.getId(), mappingData);
            updateEntityState(mappingData);
            LOGGER.debug("Build registry data for voice assistant {}, metadata: {}, features: {}",
                    mappingData.mappedMetadata().getMetadata().getUID().getItemName(),
                    mappingData.mappedMetadata().getMetadata(),
                    Utils.enumerationToString(mappingData.mappedEntity().getEntity().features).toUpperCase());
        }

        for (Metadata metadata : MetadataFunctions.getMetadataItemsIntegration().values()) {
            LOGGER.trace("Building registry data for item {}, metadata: {}", metadata.getUID().getItemName(), metadata);

            final MappingData mappingData = new MappingData(metadata);
            if (mappingData.itemIsNotFound() || !mappingData.hasEntity()) {
                continue;
            }
            LOGGER.debug("Build registry data for item {}, metadata: {}, features: {}", metadata.getUID().getItemName(),
                    metadata, Utils.enumerationToString(mappingData.mappedEntity().getEntity().features).toUpperCase());
            mappings.put(mappingData.getId(), mappingData);
        }
        LOGGER.debug("Registry build completed: {} entities available", mappings.size());
    }

    public static void addMapping(MappingData mappingData) {
        if (!mappingData.itemIsNotFound()) {
            mappings.put(mappingData.getId(), mappingData);
        }
    }

    public static void removeMapping(MappingData mappingData) {
        mappings.remove(mappingData.getId());
    }

    public static void removeMapping(Metadata metadata) {
        mappings.remove(metadata.getUID().getItemName());
    }

    public static void removeMapping(String id) {
        mappings.remove(id);
    }

    public static @Nullable Entity getEntity(Object id) {
        final MappingData mappingData = mappings.get(id);
        return Objects.isNull(mappingData) ? null : mappingData.mappedEntity().getEntity();
    }

    public static Collection<Entity> getEntities() {
        return mappings.values().stream().map(m -> m.mappedEntity().getEntity()).collect(Collectors.toSet());
    }

    public static Collection<Entity> getEntitiesWithAttributes() {
        Collection<Entity> result = getEntities();
        result.forEach(e -> e.attributes = MappingAttributes.getEntityAttributes(e));
        return result;
    }

    public static Collection<Entity> getEntitiesByEntityType(Optional<String> entityType) {
        return entityType.isPresent() ? getEntitiesByEntityType(entityType.get()) : Collections.emptyList();
    }

    public static Collection<Entity> getEntitiesByEntityType(String entityType) {
        return mappings.values().stream()
                .filter(m -> m.mappedEntity().getType().toString().equalsIgnoreCase(entityType))
                .map(m -> m.mappedEntity().getEntity()).collect(Collectors.toSet());
    }

    public static Collection<Entity> getEntitiesByDeviceId(Optional<String> deviceId) {
        return deviceId.isPresent() ? getEntitiesByDeviceId(deviceId.get()) : Collections.emptyList();
    }

    public static Collection<Entity> getEntitiesByDeviceId(String deviceId) {
        return mappings.values().stream()
                .filter(m -> m.mappedEntity().getDeviceId().toString().equalsIgnoreCase(deviceId))
                .map(m -> m.mappedEntity().getEntity()).collect(Collectors.toSet());
    }

    public static Collection<Entity> getEntitiesFiltered(Optional<String> entityType, Optional<String> deviceId) {
        if (entityType.isPresent() && deviceId.isPresent()) {
            return getEntitiesFiltered(entityType, deviceId);
        } else if (entityType.isEmpty() && deviceId.isPresent()) {
            return getEntitiesByDeviceId(deviceId);
        } else if (entityType.isPresent() && deviceId.isEmpty()) {
            return getEntitiesByEntityType(entityType);
        }
        return getEntities();
    }

    public static Collection<Entity> getEntitiesFiltered(String entityType, String deviceId) {
        return mappings.values().stream()
                .filter(m -> m.mappedEntity().getType().toString().equalsIgnoreCase(entityType)
                        && m.mappedEntity().getDeviceId().toString().equalsIgnoreCase(deviceId))
                .map(m -> m.mappedEntity().getEntity()).collect(Collectors.toSet());
    }

    public static Set<String> keySet() {
        return mappings.keySet();
    }

    public static List<EntityState> getEntityStates() {
        return mappings.values().stream().map(m -> new EntityState(m.mappedEntity())).collect(Collectors.toList());
    }

    public static List<EntityState> getEntityStates(Set<String> entityList) {
        return mappings.values().stream().filter(m -> entityList.contains(m.getId()))
                .map(m -> new EntityState(m.mappedEntity())).collect(Collectors.toList());
    }

    public static @Nullable MappingData getMappingData(String id) {
        return mappings.get(id);
    }

    public static @Nullable MappingData getMappingData(Metadata metadata) {
        return mappings.get(metadata.getUID().getItemName());
    }

    public static @Nullable MappingData getMappingData(Item item) {
        return mappings.get(item.getName());
    }

    public static MappingData getMappingDataOrNew(String id) {
        return mappings.getOrDefault(id, new MappingData(id));
    }

    public static MappingData getMappingDataOrNew(Metadata metadata) {
        return mappings.getOrDefault(metadata.getUID().getItemName(), new MappingData(metadata));
    }

    public static Boolean contains(String id) {
        return mappings.containsKey(id);
    }

    public static @Nullable MappingData updateMappingData(String oldId, String newId) {
        if (mappings.containsKey(oldId)) {
            final MappingData newMappingData = new MappingData(newId);
            removeMapping(oldId);
            addMapping(newMappingData);
            return newMappingData;
        }
        return null;
    }

    public static @Nullable MappingData updateMappingData(MappingData mappingData) {
        return updateMappingData(mappingData.getId());
    }

    public static @Nullable MappingData updateMappingData(String id) {
        if (mappings.containsKey(id)) {
            final MappingData newMappingData = new MappingData(id);
            removeMapping(id);
            addMapping(newMappingData);
            return newMappingData;
        }
        return null;
    }

    public static void updateMappingDataParents(String id) {
        updateMappingDataParents(new MappingData(id));
    }

    public static void updateMappingDataParents(Item item) {
        updateMappingDataParents(new MappingData(item));
    }

    public static void updateMappingDataParents(MappingData mappingData) {
        for (MappingData parent : mappingData.getMappingDataParentsAll()) {
            updateMappingData(parent);
        }
    }

    public static boolean isEntity(String itemId) {
        final Item item = ItemFunctions.getItemById(itemId);
        return Objects.isNull(item) ? false : isEntity(item);
    }

    public static boolean isEntity(Item item) {
        // is item known in registry? (and therefor an entity)?
        return (mappings.containsKey(item.getName()));
    }

    public static boolean isFeature(String itemId) {
        final Item item = ItemFunctions.getItemById(itemId);
        return Objects.isNull(item) ? false : isFeature(item);
    }

    public static boolean isFeature(Item item) {
        // is item a feature of entity?
        return (new MappingBase(item).mappedMetadata().isMember()
                && item.getGroupNames().stream().filter(i -> mappings.containsKey(i)).count() > 0);
    }

    public static boolean isEntityOrFeature(String itemId) {
        final Item item = ItemFunctions.getItemById(itemId);
        return Objects.isNull(item) ? false : isEntityOrFeature(item);
    }

    public static boolean isEntityOrFeature(Item item) {
        // is item or parent entity?
        return (isEntity(item) || isFeature(item));
    }

    public static void updateEntityState(Entity entity) {
        Optional.ofNullable(mappings.get(entity.entityId)).ifPresent(m -> updateEntityState(m));
    }

    public static void updateEntityState(Item item) {
        Optional.ofNullable(mappings.get(item.getName())).ifPresent(m -> updateEntityState(m));
    }

    public static void updateEntityState(MappingData mappingData) {
        mappingData.updateEntityState();
    }
}
