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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.message.dto.ChangeEventType;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityChange;

import com.google.gson.annotations.SerializedName;

/**
 * Event to inform remote on entity changes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityChangeEvent extends EventBase {
    public EntityChangeEvent() {
        msg = EventMessage.ENTITY_CHANGE;
        cat = EventCategory.ENTITY;
    }

    public EntityChangeEvent(Entity entity) {
        // full update (all attributes)
        this();
        msgData = new EntityChange(ChangeEventType.CHANGE, entity.entityId, entity.entityType);
    }

    @SerializedName("msg_data")
    public EntityChange msgData = new EntityChange();
}
