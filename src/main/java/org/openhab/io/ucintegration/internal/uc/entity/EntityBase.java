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
package org.openhab.io.ucintegration.internal.uc.entity;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

/**
 * Entity Base (serialize/deserialize json use only)
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityBase {
    @SerializedName("entity_id")
    public String entityId = "";
    @SerializedName("entity_type")
    public EntityType entityType = EntityType.ENTITY;
    @SerializedName("device_id")
    public @Nullable String deviceId;

    public EntityBase() {
    }

    public EntityBase(Entity entity) {
        this.entityId = entity.entityId;
        this.entityType = entity.entityType;
        if (Objects.nonNull(entity.deviceId)) {
            this.deviceId = entity.deviceId;
        }
    }

    public EntityBase(String entityId, EntityType entityType) {
        this.entityId = entityId;
        this.entityType = entityType;
    }
}
