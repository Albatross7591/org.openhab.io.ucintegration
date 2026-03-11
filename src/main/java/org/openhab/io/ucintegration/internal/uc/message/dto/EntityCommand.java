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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;

import com.google.gson.annotations.SerializedName;

/**
 * Entity command class
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityCommand /* extends EntityCommandBase */ {
    @SerializedName("entity_type")
    public EntityType entityType = EntityType.ENTITY;

    @SerializedName("entity_id")
    public String entityId = "";

    @SerializedName("cmd_id")
    public String cmdId = "";

    public EntityCommands command() {
        return EntityCommands.parse(cmdId);
    }

    @SerializedName("device_id")
    public @Nullable String deviceId;

    public @Nullable HashMap<String, String> params;
}
