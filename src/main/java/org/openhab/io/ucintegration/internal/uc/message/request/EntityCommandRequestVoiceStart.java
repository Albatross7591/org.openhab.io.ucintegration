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
package org.openhab.io.ucintegration.internal.uc.message.request;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommandVoiceStart;

import com.google.gson.annotations.SerializedName;

/**
 * Request from remote to execute an entity command on OpenHab.
 * Remote expect reponse {@link ResultResponse}.
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityCommandRequestVoiceStart extends RequestBase {
    @SerializedName("msg_data")
    public EntityCommandVoiceStart msgData = new EntityCommandVoiceStart();

    public EntityCommandRequestVoiceStart() {
        msg = RequestMessage.ENTITY_COMMAND;
    }

    public EntityCommandRequestVoiceStart(String messageJson) {
        super(messageJson);
        final EntityCommandRequestVoiceStart message = JsonFunctions.fromJson(messageJson,
                EntityCommandRequestVoiceStart.class);
        this.msgData = message.msgData;
    }
}
