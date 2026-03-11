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

import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.Empty;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;
import org.openhab.io.ucintegration.internal.uc.entity.EntityStates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class contains the UC entity data
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MappingEntity {
    private Optional<Entity> optionalEntity = Optional.empty();
    private EntityStates entityState = EntityStates.UNKNOWN;
    private @Nullable String state = null;
    private final Logger logger = LoggerFactory.getLogger(MappingEntity.class);

    public MappingEntity() {
    }

    public MappingEntity(@Nullable Entity entity) {
        optionalEntity = Optional.ofNullable(entity);
        if (optionalEntity.isPresent() && optionalEntity.get().entityType.equals(EntityType.EMPTY)) {
            logger.warn("Entity not mapped: entity is not valid");
        }
    }

    public Entity getEntity() {
        return optionalEntity.isPresent() ? optionalEntity.get() : new Empty();
    }

    public Boolean hasEntity() {
        return optionalEntity.isPresent() && !optionalEntity.get().entityType.equals(EntityType.EMPTY);
    }

    public String getId() {
        return getEntity().entityId;
    }

    public EntityType getType() {
        return getEntity().entityType;
    }

    public String getDeviceId() {
        return Objects.requireNonNullElse(getEntity().deviceId, "");
    }

    public EntityStates getEntityState() {
        return entityState;
    }

    public String getState() {
        return Objects.requireNonNullElse(state, entityState.toString());
    }

    public void setState(EntityStates state) {
        entityState = state;
        this.state = null;
    }

    public void setState(String state) {
        entityState = EntityStates.parse(state);
        if (entityState.equals(EntityStates.UNKNOWN)) {
            this.state = state;
        } else {
            this.state = null;
        }
    }

    public HashMap<EntityAttributes, Object> getAttributes() {
        return MappingAttributes.getEntityAttributes(getEntity());
    }
}
