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

import com.google.gson.annotations.SerializedName;

/**
 * Event to inform remote on entity state changes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityAvailableEvent extends EventBase {
    public EntityAvailableEvent() {
        msg = EventMessage.ENTITY_AVAILABLE;
        cat = EventCategory.ENTITY;
    }

    public EntityAvailableEvent(Entity entity) {
        this();
        msgData = entity;
    }

    @SerializedName("msg_data")
    public Entity msgData = new Entity();
}
