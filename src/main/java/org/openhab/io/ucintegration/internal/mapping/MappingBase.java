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

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.core.items.MetadataKey;
import org.openhab.core.thing.Thing;
import org.openhab.core.thing.ThingStatus;
import org.openhab.io.ucintegration.internal.config.ConfigStore;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistant;
import org.openhab.io.ucintegration.internal.uc.entity.webview.Webview;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class contains the openHAB data (item and metadata) that can be used for building UC entities
 * The class {@link MappingData} extends this class with UC entity data
 * 
 * @author Marijn Clarijs - Initial contribution
 * 
 */

@NonNullByDefault
public class MappingBase {
    private Optional<MappingMetadata> optionalMappingMetadata = Optional.empty();
    private Optional<MappingItem> optionalMappedItem = Optional.empty();
    private final Logger logger = LoggerFactory.getLogger(MappingBase.class);

    public MappingBase(Metadata metadata) {
        optionalMappingMetadata = Optional.of(new MappingMetadata(metadata));
        optionalMappedItem = Optional.of(new MappingItem(metadata.getUID().getItemName()));
    }

    public MappingBase(String idOrName) {
        optionalMappedItem = Optional.of(new MappingItem(idOrName));
        if (optionalMappedItem.isEmpty()) {
            logger.trace("When creating new MappingBase, item not found: {}", idOrName);
        } else {
            optionalMappingMetadata = Optional.of(new MappingMetadata(mappedItem().getItem()));
        }
    }

    public MappingBase(Entity entity) {
        if (entity.entityType.equals(EntityType.VOICE_ASSISTANT)) {
            optionalMappedItem = Optional.of(new MappingItem((VoiceAssistant) entity));
            optionalMappingMetadata = Optional
                    .of(new MappingMetadata(new Metadata(new MetadataKey(ConfigStore.getNamespace(), entity.entityId),
                            EntityType.VOICE_ASSISTANT.getId(), null)));
        } else {
            optionalMappedItem = Optional.of(new MappingItem(entity.entityId));
            optionalMappingMetadata = Optional.of(new MappingMetadata(entity));
        }
    }

    public MappingBase(Item item) {
        optionalMappedItem = Optional.of(new MappingItem(item));
        optionalMappingMetadata = Optional.of(new MappingMetadata(item));
    }

    public MappingBase(VoiceAssistant voiceAssistant) {
        optionalMappedItem = Optional.of(new MappingItem(voiceAssistant));
        optionalMappingMetadata = Optional.of(
                new MappingMetadata(new Metadata(new MetadataKey(ConfigStore.getNamespace(), voiceAssistant.entityId),
                        EntityType.VOICE_ASSISTANT.getId(), null)));
    }

    public MappingBase(Webview webview) {
        optionalMappedItem = Optional.of(new MappingItem(webview));
        optionalMappingMetadata = Optional
                .of(new MappingMetadata(new Metadata(new MetadataKey(ConfigStore.getNamespace(), webview.entityId),
                        EntityType.WEBVIEW.getId(), null)));
    }

    public Set<MappingBase> getMappingBaseMembers() {
        HashSet<MappingBase> mappingBaseMembers = new HashSet<>();
        if (!mappedMetadata().isGroup()) {
            return Set.of();
        }
        for (Item memberItem : mappedItem().getMembers()) {

            @Nullable
            final Metadata memberMetadata = MetadataFunctions.getMetadataItemIntegrationData(memberItem);
            if (memberMetadata == null) {
                continue;
            }
            final MappingBase memberMappingBase = new MappingBase(memberMetadata);
            if (memberMappingBase.mappedMetadata().isMember()) {
                mappingBaseMembers.add(memberMappingBase);
            }
        }
        return mappingBaseMembers;
    }

    public Set<MappingBase> getMappingBaseMembersByFeature(Set<EntityFeatures> features) {
        HashSet<MappingBase> mappingBaseMembers = new HashSet<>();
        if (!mappedMetadata().isGroup()) {
            return Set.of();
        }
        for (Item memberItem : mappedItem().getMembers()) {

            @Nullable
            final Metadata memberMetadata = MetadataFunctions.getMetadataItemIntegrationData(memberItem);
            if (memberMetadata == null) {
                continue;
            }
            final MappingBase memberMappingBase = new MappingBase(memberMetadata);
            if (memberMappingBase.mappedMetadata().isMember() && memberMappingBase.mappedMetadata().getEntityFeatures()
                    .stream().filter(f -> features.contains(f)).count() > 0) {
                mappingBaseMembers.add(memberMappingBase);
            }
        }
        return mappingBaseMembers;
    }

    public Set<MappingBase> getMappingBaseMembersByFeature(EntityFeatures feature) {
        HashSet<MappingBase> mappingBaseMembers = new HashSet<>();
        if (!mappedMetadata().isGroup()) {
            return Set.of();
        }
        for (Item memberItem : mappedItem().getMembers()) {

            @Nullable
            final Metadata memberMetadata = MetadataFunctions.getMetadataItemIntegrationData(memberItem);
            if (memberMetadata == null) {
                continue;
            }
            MappingBase memberMappingBase = new MappingBase(memberMetadata);
            if (memberMappingBase.mappedMetadata().isMember()
                    && memberMappingBase.mappedMetadata().getEntityFeatures().contains(feature)) {
                mappingBaseMembers.add(memberMappingBase);
            }
        }
        return mappingBaseMembers;
    }

    public Set<MappingBase> getMappingBaseParents() {
        HashSet<MappingBase> mappingDataParents = new HashSet<>();
        if (!mappedMetadata().isMember()) {
            return Set.of();
        }
        for (Item parentItem : mappedItem().getParents()) {
            MappingBase parentMappingBase = (MappingBase) MappingRegistry.getMappingData(parentItem);
            if (Objects.nonNull(parentMappingBase) && parentMappingBase.mappedMetadata().isGroup()) {
                mappingDataParents.add(parentMappingBase);
            }
        }
        return mappingDataParents;
    }

    public Set<MappingBase> getMappingBaseParentsAll() {
        HashSet<MappingBase> mappingDataParents = new HashSet<>();
        for (Item parentItem : mappedItem().getParents()) {
            MappingBase parentMappingBase = (MappingBase) MappingRegistry.getMappingData(parentItem);
            if (Objects.nonNull(parentMappingBase) && parentMappingBase.mappedMetadata().isGroup()) {
                mappingDataParents.add(parentMappingBase);
            }
        }
        return mappingDataParents;
    }

    public Boolean hasMappingBaseParents() {
        for (Item parentItem : mappedItem().getParents()) {
            MappingData parentMappingData = MappingRegistry.getMappingData(parentItem);
            if (Objects.nonNull(parentMappingData) && parentMappingData.mappedMetadata().isGroup()) {
                return true;
            }
        }
        return false;
    }

    public String getUID() {
        return mappedItem().getItem().getUID();
    }

    public String getId() {
        return mappedItem().getItem().getName();
    }

    public MappingItem mappedItem() {
        return optionalMappedItem.get();
    }

    public String getItemLabel() {
        return Utils.requireNonNullOrBlankElse(mappedItem().getItem().getLabel(), mappedItem().getItem().getName());
    }

    public MappingMetadata mappedMetadata() {
        return optionalMappingMetadata.get();
    }

    public Set<Thing> getThings() {
        try {
            return ItemFunctions.getLinkedThings(mappedItem().getItem());
        } catch (Exception e) {
            return Set.of();
        }
    }

    public ThingStatus getThingStatus() {
        // when voice assistant check if STT is defined, report ONLINE (if not report offline)
        if (mappedItem().isVoiceAssistantItem()) {
            return VoiceFunctions.hasSTTs() ? ThingStatus.ONLINE : ThingStatus.OFFLINE;
        } else if (ItemFunctions.getLinkedThings(mappedItem().getItem()).isEmpty()) {
            return ThingStatus.UNKNOWN;
            // check if all linked things are online (if one or more is not online report offline)
        } else if ((ItemFunctions.getLinkedThings(mappedItem().getItem()).stream()
                .filter(t -> t.getStatus() != ThingStatus.ONLINE).count()) == 0) {
            return ThingStatus.ONLINE;
        } else {
            return ThingStatus.OFFLINE;
        }
    }

    public Boolean hasMetadata() {
        return mappedMetadata().hasMetadata();
    }

    public Boolean itemIsNotFound() {
        return mappedItem().isEmptyItem();
    }
}
