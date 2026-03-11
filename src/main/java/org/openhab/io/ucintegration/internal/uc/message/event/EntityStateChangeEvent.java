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
package org.openhab.io.ucintegration.internal.uc.message.event;

import java.util.HashMap;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingEntity;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityState;

import com.google.gson.annotations.SerializedName;

/**
 * Event to inform remote on entity state changes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityStateChangeEvent extends EventBase {
    public EntityStateChangeEvent() {
        msg = EventMessage.ENTITY_CHANGE;
        cat = EventCategory.ENTITY;
    }

    public EntityStateChangeEvent(Optional<MappingData> mappingData) {
        // full update (all attributes)
        this();
        if (mappingData.isPresent()) {
            msgData = new EntityState(mappingData.get().mappedEntity());
        }
    }

    public EntityStateChangeEvent(MappingEntity entity) {
        // full update (all attributes)
        this();
        msgData = new EntityState(entity);
    }

    public EntityStateChangeEvent(Entity entity, HashMap<EntityAttributes, Object> attributes) {
        // full/partial update
        this();
        msgData = new EntityState(entity, attributes);
    }

    @SerializedName("msg_data")
    public EntityState msgData = new EntityState();
}
