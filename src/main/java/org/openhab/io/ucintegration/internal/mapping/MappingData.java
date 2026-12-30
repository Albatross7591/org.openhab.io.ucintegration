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
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFactory;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistant;
import org.openhab.io.ucintegration.internal.uc.entity.webview.Webview;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * this class maps a openHAB item (and openHAB metadata) to UC entity
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MappingData extends MappingBase {
    private Optional<MappingEntity> optionalMappedEntity = Optional.empty();
    private final Logger logger = LoggerFactory.getLogger(MappingData.class);

    public MappingData(Metadata metadata) {
        super(metadata);
        if (super.itemIsNotFound()) {
            optionalMappedEntity = Optional.empty();
            logger.trace("When creating new MappingData with metadata, item not found: {}, empty entity added.",
                    metadata.getUID().getItemName());
        } else {
            optionalMappedEntity = Optional.ofNullable(new MappingEntity(EntityFactory.createEntity(this)));
            updateEntityState();
            if (optionalMappedEntity.isEmpty()) {
                logger.trace("When creating new MappingData, entity not mapped for item: {}",
                        metadata.getUID().getItemName());
            }
        }
    }

    public MappingData(String idOrName) {
        super(idOrName);
        if (super.itemIsNotFound()) {
            optionalMappedEntity = Optional.empty();
            logger.trace("When creating new MappingData with item id/name, item not found: {}, empty entity added.",
                    idOrName);
        } else {
            optionalMappedEntity = Optional.ofNullable(new MappingEntity(EntityFactory.createEntity(this)));
            updateEntityState();
            if (optionalMappedEntity.isEmpty()) {
                logger.trace("When creating new MappingData, entity not mapped for item: {}", idOrName);
            }
        }
    }

    public MappingData(Entity entity) {
        super(entity);
        if (super.itemIsNotFound()) {
            logger.trace("When creating new MappingData with entity data, item not found: {}, empty entity added.",
                    entity.entityId);
        }
        optionalMappedEntity = Optional.ofNullable(new MappingEntity(entity));
        updateEntityState();
        if (optionalMappedEntity.isEmpty()) {
            logger.trace("When creating new MappingData, entity not mapped for item: {}", entity.entityId);
        }
    }

    public MappingData(Item item) {
        super(item);
        if (super.itemIsNotFound()) {
            optionalMappedEntity = Optional.empty();
            logger.trace("When creating new MappingData with item data, item not found: {}, empty entity added.",
                    item.getName());
        } else {
            optionalMappedEntity = Optional.ofNullable(new MappingEntity(EntityFactory.createEntity(this)));
            updateEntityState();
            if (optionalMappedEntity.isEmpty()) {
                logger.trace("When creating new MappingData, entity not mapped for item: {}", item.getName());
            }
        }
    }

    public MappingData(MappingBase mappingBase) {
        this(mappingBase.mappedItem().getItem());
    }

    public MappingData(VoiceAssistant voiceAssistant) {
        super(voiceAssistant);
        optionalMappedEntity = Optional.of(new MappingEntity(voiceAssistant));
    }

    public MappingData(Webview webview) {
        super(webview);
        optionalMappedEntity = Optional.of(new MappingEntity(webview));
    }

    public Set<MappingData> getMappingDataMembers() {
        HashSet<MappingData> mappingDataMembers = new HashSet<>();
        if (!super.mappedMetadata().isGroup()) {
            return Set.of();
        }
        for (Item memberItem : super.mappedItem().getMembers()) {

            @Nullable
            final Metadata memberMetadata = MetadataFunctions.getMetadataItemIntegrationData(memberItem);
            if (memberMetadata == null) {
                continue;
            }
            final MappingData memberMappingData = new MappingData(memberMetadata);
            if (memberMappingData.mappedMetadata().isMember()) {
                mappingDataMembers.add(memberMappingData);
            }
        }
        return mappingDataMembers;
    }

    public Set<MappingData> getMappingDataMembersByFeature(EntityFeatures feature) {
        HashSet<MappingData> mappingDataMembers = new HashSet<>();
        if (!super.mappedMetadata().isGroup()) {
            return Set.of();
        }
        for (Item memberItem : super.mappedItem().getMembers()) {

            @Nullable
            final Metadata memberMetadata = MetadataFunctions.getMetadataItemIntegrationData(memberItem);
            if (memberMetadata == null) {
                continue;
            }
            final MappingData memberMappingData = new MappingData(memberMetadata);
            if (memberMappingData.mappedMetadata().isMember()
                    && memberMappingData.mappedMetadata().getEntityFeatures().contains(feature)) {
                mappingDataMembers.add(memberMappingData);
            }
        }
        return mappingDataMembers;
    }

    public Set<MappingData> getMappingDataMembersByFeature(Set<EntityFeatures> features) {
        HashSet<MappingData> mappingDataMembers = new HashSet<>();
        if (!super.mappedMetadata().isGroup()) {
            return Set.of();
        }
        for (Item memberItem : super.mappedItem().getMembers()) {
            final Optional<Metadata> memberMetadata = Optional
                    .ofNullable(MetadataFunctions.getMetadataItemIntegrationData(memberItem));
            if (memberMetadata.isEmpty()) {
                continue;
            }
            final MappingMetadata memberMappingMetadata = new MappingMetadata(memberMetadata.get());
            if (memberMappingMetadata.isMember() && memberMappingMetadata.getEntityFeatures().stream()
                    .filter(f -> features.contains(f)).count() > 0) {
                mappingDataMembers.add(new MappingData(memberMetadata.get()));
            }
        }
        return mappingDataMembers;
    }

    public Set<MappingData> getMappingDataParents() {
        HashSet<MappingData> mappingDataParents = new HashSet<>();
        if (!super.mappedMetadata().isMember()) {
            return Set.of();
        }
        for (Item parentItem : super.mappedItem().getParents()) {
            final MappingData parentMappingData = MappingRegistry.getMappingData(parentItem);
            if (Objects.nonNull(parentMappingData) && parentMappingData.mappedMetadata().isGroup()) {
                mappingDataParents.add(parentMappingData);
            }
        }
        return mappingDataParents;
    }

    public Set<MappingData> getMappingDataParentsAll() {
        HashSet<MappingData> mappingDataParents = new HashSet<>();
        for (Item parentItem : super.mappedItem().getParents()) {
            final MappingData parentMappingData = MappingRegistry.getMappingData(parentItem);
            if (Objects.nonNull(parentMappingData) && parentMappingData.mappedMetadata().isGroup()) {
                mappingDataParents.add(parentMappingData);
            }
        }
        return mappingDataParents;
    }

    public Boolean hasMappingDataParents() {
        for (Item parentItem : super.mappedItem().getParents()) {
            final MappingData parentMappingData = MappingRegistry.getMappingData(parentItem);
            if (Objects.nonNull(parentMappingData) && parentMappingData.mappedMetadata().isGroup()) {
                return true;
            }
        }
        return false;
    }

    public MappingEntity mappedEntity() {
        return optionalMappedEntity.get();
    }

    public void setEntity(Entity entity) {
        optionalMappedEntity = Optional.of(new MappingEntity(entity));
    }

    public void updateEntityState() {
        optionalMappedEntity.get().setState(MappingState.getState(this));
    }

    public Boolean hasEntity() {
        return optionalMappedEntity.get().hasEntity();
    }
}
