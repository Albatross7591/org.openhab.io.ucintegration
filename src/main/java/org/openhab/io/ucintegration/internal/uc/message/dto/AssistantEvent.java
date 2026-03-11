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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.VOICE_ASSISTANT_ID;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

/**
 * Voice assistant response
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class AssistantEvent {
    public AssistantEventType type = AssistantEventType.READY;
    @SerializedName("entity_id")
    public String entityId = VOICE_ASSISTANT_ID;
    @SerializedName("session_id")
    public Integer sessionId = 0;

    public @Nullable AssistantEventData data;

    public AssistantEvent() {
    }

    public AssistantEvent(Integer sessionId) {
        this.sessionId = sessionId;
    }

    public AssistantEvent(Integer sessionId, AssistantEventType type) {
        this(sessionId);
        this.type = type;
    }

    public AssistantEvent(EntityCommandVoiceStart command) {
        entityId = command.entityId;
        sessionId = command.params.sessionId;
    }
}
