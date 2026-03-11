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
import org.openhab.io.ucintegration.internal.uc.message.dto.AssistantEvent;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommandVoiceStart;

import com.google.gson.annotations.SerializedName;

/**
 * Voice assistant response event
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class AssistantEventEvent extends EventBase {
    @SerializedName("msg_data")
    public AssistantEvent msgData = new AssistantEvent();

    public AssistantEventEvent() {
        msg = EventMessage.ASSISTANT_EVENT;
        cat = EventCategory.ENTITY;
    }

    public AssistantEventEvent(String entityId) {
        this();
        msgData.entityId = entityId;
    }

    public AssistantEventEvent(EntityCommandVoiceStart command) {
        this(command.entityId);
        msgData.sessionId = command.params.sessionId;
    }

    public AssistantEventEvent(AssistantEvent assistantEvent) {
        this(assistantEvent.entityId);
        msgData = assistantEvent;
    }
}
