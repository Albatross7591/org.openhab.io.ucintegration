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
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommandBase;

import com.google.gson.annotations.SerializedName;

/**
 * Request from remote to execute an entity command on OpenHab.
 * Remote expect reponse {@link ResultResponse}.
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityCommandRequestBase extends RequestBase {
    public EntityCommandRequestBase() {
        msg = RequestMessage.ENTITY_COMMAND;
    }

    public EntityCommandRequestBase(String messageJson) {
        super(messageJson);
        final EntityCommandRequestBase message = JsonFunctions.fromJson(messageJson, EntityCommandRequestBase.class);
        this.msgData = message.msgData;
    }

    @SerializedName("msg_data")
    public EntityCommandBase msgData = new EntityCommandBase();
}
