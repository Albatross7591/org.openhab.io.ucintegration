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
package org.openhab.io.ucintegration.internal.uc.message.dto;

import java.util.HashMap;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.mapping.MappingEntity;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;
import org.openhab.io.ucintegration.internal.uc.entity.EntityStates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;

import com.google.gson.annotations.SerializedName;

/**
 * Entity state class
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityState {
    @SerializedName("device_id")
    public @Nullable String deviceId;

    @SerializedName("entity_type")
    public EntityType entityType = EntityType.ENTITY;

    @SerializedName("entity_id")
    public String entityId = "";

    public HashMap<EntityAttributes, Object> attributes = new HashMap<>();

    public EntityState() {
    }

    public EntityState(String entityId, EntityType entityType) {
        this.entityId = entityId;
        this.entityType = entityType;
    }

    public EntityState(Entity entity) {
        this.entityId = entity.entityId;
        this.entityType = entity.entityType;
        if (Objects.nonNull(entity.deviceId)) {
            this.deviceId = entity.deviceId;
        }
    }

    public EntityState(Entity entity, EntityStates state) {
        this(entity);
        this.attributes.put(EntityAttributes.STATE, state);
    }

    public EntityState(Entity entity, HashMap<EntityAttributes, Object> attributes) {
        // full/partial update
        this(entity);
        this.attributes = attributes;
    }

    public EntityState(MappingEntity mappedEntity) {
        // full update (all attributes)
        this(mappedEntity.getEntity(), mappedEntity.getAttributes());
    }
}
