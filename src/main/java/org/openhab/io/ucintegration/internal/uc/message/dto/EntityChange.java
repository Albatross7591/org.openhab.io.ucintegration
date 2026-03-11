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
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

import com.google.gson.annotations.SerializedName;

/**
 * Entity state class
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityChange {

    @SerializedName("event_type")
    public ChangeEventType eventType = ChangeEventType.NEW;

    @SerializedName("entity_id")
    public String entityId = "";

    @SerializedName("entity_type")
    public EntityType entityType = EntityType.ENTITY;

    @SerializedName("new_state")
    public @Nullable EntityChangeNewState newState;

    public EntityChange() {
    }

    public EntityChange(ChangeEventType eventType, String entityId, EntityType entityType) {
        this.eventType = eventType;
        this.entityId = entityId;
        this.entityType = entityType;
        if (!eventType.equals(ChangeEventType.DELETE)) {
            newState = new EntityChangeNewState(entityId);
        }
    }

    public EntityChange(ChangeEventType eventType, String entityId, EntityType entityType, @Nullable String name,
            @Nullable String icon, @Nullable String description) {
        this.eventType = eventType;
        this.entityId = entityId;
        this.entityType = entityType;
        if (!eventType.equals(ChangeEventType.DELETE)) {
            newState = new EntityChangeNewState(entityId, name, icon, description);
        }
    }

    public class EntityChangeNewState {
        @SerializedName("entity_id")
        public String entityId = "";

        public @Nullable HashMap<String, String> name;
        public @Nullable String icon;
        public @Nullable HashMap<String, String> description;

        public EntityChangeNewState(String entityId) {
            this.entityId = entityId;
        }

        public EntityChangeNewState(String entityId, @Nullable String name, @Nullable String icon,
                @Nullable String description) {
            this(entityId);
            if (Objects.nonNull(name)) {
                this.name = Utils.setLanguageText(name);
            }
            this.icon = icon;
            if (Objects.nonNull(description)) {
                this.description = Utils.setLanguageText(description);
            }
        }
    }
}
