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

package org.openhab.io.ucintegration.internal.monitoring;

import java.util.Objects;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.io.ucintegration.internal.config.ConfigStore;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingMetadata;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.remote.RemoteFactory;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;
import org.openhab.io.ucintegration.internal.uc.message.event.EntityAvailableEvent;
import org.openhab.io.ucintegration.internal.uc.message.event.EntityChangeEvent;
import org.openhab.io.ucintegration.internal.uc.message.event.EntityRemovedEvent;

/**
 * This class handles openHAB item/metadata/channel changes, which result in adding, updating or remove UC entites
 * 
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UpdateFunctions {
    public static void processNewEntity(Metadata metadata) {
        processNewEntity(new MappingData(metadata));
    }

    public static void processNewEntity(MappingData mappingData) {
        if (!mappingData.mappedMetadata().isEntity() && !mappingData.mappedMetadata().isGroup()) {
            return;
        }
        MappingRegistry.addMapping(mappingData);
        notifyRemoteForAddedEntity(mappingData);
    }

    public static void processRemovedEntity(Metadata metadata) {
        MappingData mappingData = MappingRegistry.getMappingData(metadata);
        if (mappingData == null) {
            return;
        }
        processRemovedEntity(mappingData);
    }

    public static void processRemovedEntity(MappingData mappingData) {
        if (!mappingData.mappedMetadata().isEntity() && !mappingData.mappedMetadata().isGroup()) {
            return;
        }
        MappingRegistry.removeMapping(mappingData);
        notifyRemoteForRemovedEntity(mappingData);
        MonitoredItems.removeItem(mappingData.getId());
    }

    public static void processUpdateEntity(@Nullable Metadata metadataOld, @Nullable Metadata metadataNew) {
        // Simple situations: UC metadata added or removed:
        // old is null or other namespace and new is UcIntegration namespace ==> new Entity
        if ((Objects.isNull(metadataOld) || !metadataOld.getUID().getNamespace().equals(ConfigStore.getNamespace()))
                && Objects.nonNull(metadataNew)
                && metadataNew.getUID().getNamespace().equals(ConfigStore.getNamespace())) {
            processNewEntity(metadataNew);
            return;
        }
        // old is UcIntegration namespace and new is null or other namespace ==> remove Entity
        if (Objects.nonNull(metadataOld) && metadataOld.getUID().getNamespace().equals(ConfigStore.getNamespace())
                && (Objects.isNull(metadataNew)
                        || !metadataNew.getUID().getNamespace().equals(ConfigStore.getNamespace()))) {
            processRemovedEntity(metadataOld);
            return;
        }
        // Invalid data (null values or wrong namespace)
        if (Objects.isNull(metadataOld) || Objects.isNull(metadataNew)
                || !metadataOld.getUID().getNamespace().equals(ConfigStore.getNamespace())
                || !metadataNew.getUID().getNamespace().equals(ConfigStore.getNamespace())) {
            return;
        }

        metadataOld = Objects.requireNonNull(metadataOld);
        metadataNew = Objects.requireNonNull(metadataNew);
        final MappingMetadata mappingMetadataOld = new MappingMetadata(metadataOld);
        final MappingMetadata mappingMetadataNew = new MappingMetadata(metadataNew);

        final MappingData mappingDataOld = Objects.requireNonNullElse(MappingRegistry.getMappingData(metadataOld),
                new MappingData(metadataOld));
        final MappingData mappingDataNew = new MappingData(metadataNew);

        final Set<MappingData> mappingDataParentsOld = mappingDataOld.getMappingDataParentsAll();

        // Complex situations (item data or UC metadata is changed):
        // from -> to --> actions => communication to UC Remote
        // - exclude -> exclude --> do nothing
        // - entity,group -> exclude --> remove => (group)item removed
        // - member -> exclude --> update parentitems => parentitems changed
        // - exclude -> entity,group --> add entity/group => (group)item added
        // - exclude -> member --> remove parent group, add parent group => parentitems changed
        // - entity -> entity --> update item => item changed
        // - entity -> member --> remove single and update parent group => item removed, parentitems changed
        // - entity -> group --> update item (no change for members/non members) => item changed
        // - member -> entity --> update parent group, add item => parentitems changed, item added
        // - member -> member --> update parentgroups => parentitems changed
        // - member -> group --> update parent group, add groupitem => parentitems changed, groupitem added
        // - group -> entity --> update item (no change for members/non members) => (group)item changed
        // - group -> member -> remove entity (no change for members/non members), update parent group => item removed,
        // parentitems changed
        // - group -> group --> update item => groupitem changed

        // - exclude -> exclude --> do nothing
        if (mappingMetadataOld.isExcluded() && mappingMetadataNew.isExcluded()) {
            return;
        }
        // - entity,group -> exclude --> remove => (group)item removed
        if ((mappingMetadataOld.isGroup() || mappingMetadataOld.isEntity()) && (mappingMetadataNew.isExcluded())) {
            MappingRegistry.removeMapping(mappingDataOld);
            notifyRemoteForRemovedEntity(mappingDataOld);
            return;
        }
        // - member -> exclude --> update parentitems => parentitems changed
        if (mappingMetadataOld.isMember() && mappingMetadataNew.isExcluded()) {
            MappingRegistry.updateMappingData(mappingDataOld);
            notifyRemoteForUpdateEntity(mappingDataParentsOld);
            return;
        }
        // - exclude -> entity,group --> add entity/group => (group)item added
        if (mappingMetadataOld.isExcluded() && (mappingMetadataNew.isEntity() || mappingMetadataNew.isGroup())) {
            MappingRegistry.addMapping(mappingDataNew);
            notifyRemoteForAddedEntity(mappingDataNew);
            return;
        }
        // - exclude -> member --> update parent group => parentitems changed
        if (mappingMetadataOld.isExcluded() && mappingMetadataNew.isMember()) {
            MappingRegistry.updateMappingDataParents(mappingDataOld);
            notifyRemoteForUpdateEntity(mappingDataParentsOld);
            return;
        }
        // - entity -> member --> remove single and update parent group => item removed, parentitems changed
        // - group -> member -> remove entity (no change for members/non members), update parent group => item removed,
        // parentitems changed
        if ((mappingMetadataOld.isEntity() && mappingMetadataNew.isMember())
                || (mappingMetadataOld.isGroup() && mappingMetadataNew.isMember())) {
            MappingRegistry.removeMapping(mappingDataOld);
            notifyRemoteForRemovedEntity(mappingDataOld);
            MappingRegistry.updateMappingDataParents(mappingDataOld);
            notifyRemoteForUpdateEntity(mappingDataParentsOld);
            return;
        }
        // - entity -> entity --> update item => item changed
        // - group -> group --> update item => groupitem changed
        // - entity -> group --> update item (no change for members/non members) => item changed
        // - group -> entity --> update item (no change for members/non members) => (group)item changed
        if ((mappingMetadataOld.isEntity() && mappingMetadataNew.isEntity())
                || (mappingMetadataOld.isGroup() && mappingMetadataNew.isGroup())
                || (mappingMetadataOld.isEntity() && mappingMetadataNew.isGroup())
                || (mappingMetadataOld.isGroup() && mappingMetadataNew.isEntity())) {
            MappingRegistry.updateMappingData(mappingDataOld);
            notifyRemoteForUpdateEntity(mappingDataOld);
            return;
        }
        // - member -> group --> update parent group, add groupitem => parentitems changed, groupitem added
        // - member -> entity --> update parent group, add item => parentitems changed, item added
        if ((mappingMetadataOld.isMember() && mappingMetadataNew.isGroup())
                || (mappingMetadataOld.isMember() && mappingMetadataNew.isEntity())) {
            MappingRegistry.updateMappingDataParents(mappingDataOld);
            notifyRemoteForUpdateEntity(mappingDataParentsOld);
            MappingRegistry.addMapping(mappingDataNew);
            notifyRemoteForAddedEntity(mappingDataNew);
            return;
        }
        // - member -> member --> update parentgroups => parentitems changed
        if (mappingMetadataOld.isMember() && mappingMetadataNew.isMember()) {
            MappingRegistry.updateMappingDataParents(mappingDataOld);
            notifyRemoteForUpdateEntity(mappingDataParentsOld);
            return;
        }
    }

    public static void processNewMetadata(Metadata metadata) {
        final Item item = ItemFunctions.getItemById(metadata.getUID().getItemName());
        if (item == null) {
            return;
        }
        final MappingMetadata mappingMetadata = new MappingMetadata(metadata);
        if (mappingMetadata.isEntity() || mappingMetadata.isGroup()) {
            processNewEntity(metadata);
        } else {
            final MappingData mappingData = new MappingData(item);
            MappingRegistry.updateMappingDataParents(item);
            notifyRemoteForUpdateEntity(mappingData.getMappingDataParentsAll());
        }
    }

    public static void processUpdatedMetadata(@Nullable Metadata metadataOld, @Nullable Metadata metadataNew) {
        // different situations (entity, group or member are handled in processUpdateEntity)
        processUpdateEntity(metadataOld, metadataNew);
    }

    public static void processRemovedMetadata(Metadata metadata) {
        final Item item = ItemFunctions.getItemById(metadata.getUID().getItemName());
        if (item == null) {
            return;
        }
        final MappingMetadata oldMappingMetadata = new MappingMetadata(metadata);
        if (oldMappingMetadata.isEntity() || oldMappingMetadata.isGroup()) {
            processRemovedEntity(metadata);
        } else {
            final MappingData mappingData = new MappingData(item);
            MappingRegistry.updateMappingDataParents(item);
            notifyRemoteForUpdateEntity(mappingData.getMappingDataParentsAll());
        }
    }

    public static void processUpdatedItem(String itemId) {
        processUpdatedItem(new MappingData(itemId));
    }

    public static void processUpdatedItem(Item item) {
        processUpdatedItem(new MappingData(item));
    }

    public static void processUpdatedItem(MappingData mappingData) {
        if (mappingData.mappedMetadata().isEntity() || mappingData.mappedMetadata().isGroup()) {
            MappingRegistry.updateMappingData(mappingData);
            notifyRemoteForUpdateEntity(mappingData);
        } else {
            MappingRegistry.updateMappingDataParents(mappingData);
            notifyRemoteForUpdateEntity(mappingData.getMappingDataParentsAll());
        }
    }

    public static void processUpdatedItem(String oldItemId, String newItemId) {
        final MappingData newMappingData = MappingRegistry.updateMappingData(oldItemId, newItemId);
        if (Objects.nonNull(newMappingData)) {
            notifyRemoteForUpdateEntity(newMappingData);
        }
    }

    private static final void notifyRemoteForAddedEntity(MappingData addedEntity) {
        notifyRemoteForAddedEntity(Set.of(addedEntity));
    }

    private static final void notifyRemoteForAddedEntity(Set<MappingData> addedEntityList) {
        for (MappingData addedEntity : addedEntityList) {
            MappingRegistry.addMapping(addedEntity);
            final EntityAvailableEvent availableEvent = new EntityAvailableEvent(
                    addedEntity.mappedEntity().getEntity());
            for (RemoteHandler remote : RemoteFactory.getRemotes()) {
                remote.sendMessage(availableEvent.toJson(), true);
            }
        }
    }

    private static void notifyRemoteForUpdateEntity(MappingData updatedEntity) {
        notifyRemoteForUpdateEntity(Set.of(updatedEntity));
    }

    private static void notifyRemoteForUpdateEntity(Set<MappingData> updatedEntityList) {
        for (MappingData updatedEntity : updatedEntityList) {
            MappingRegistry.updateMappingData(updatedEntity.getId());
            final EntityChangeEvent changeEvent = new EntityChangeEvent(updatedEntity.mappedEntity().getEntity());
            for (RemoteHandler remote : MonitoredItems.getRemotesForItem(updatedEntity.getId())) {
                remote.sendMessage(changeEvent.toJson());
            }
        }
    }

    private static void notifyRemoteForRemovedEntity(MappingData removedEntity) {
        notifyRemoteForRemovedEntity(Set.of(removedEntity));
    }

    private static void notifyRemoteForRemovedEntity(Set<MappingData> removedEntityList) {
        for (MappingData removedEntity : removedEntityList) {
            final EntityRemovedEvent removeEvent = new EntityRemovedEvent(removedEntity.mappedEntity().getEntity());
            for (RemoteHandler remote : MonitoredItems.getRemotesForItem(removedEntity.mappedItem().getItem())) {
                remote.sendMessage(removeEvent.toJson(), true);
            }
        }
    }
}
