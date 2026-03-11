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

import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.dto.Device;

import com.google.gson.annotations.SerializedName;

/**
 * Request from remote to get the current state of the configured entities from OpenHab.
 * Remote expect reponse {@link EntityStatesResponse}.
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class GetEntityStatesRequest extends RequestBase {

    public GetEntityStatesRequest() {
        msg = RequestMessage.GET_ENTITY_STATES;
    }

    public GetEntityStatesRequest(String messageJson) {
        super(messageJson);
        final GetEntityStatesRequest message = JsonFunctions.fromJson(messageJson, GetEntityStatesRequest.class);
        final Optional<Device> data = Optional.ofNullable(message.msgData);
        if (data.isPresent()) {
            final Optional<String> deviceId = Optional.ofNullable(data.get().deviceId);
            if (deviceId.isPresent() && !deviceId.get().isEmpty()) {
                this.msgData = new Device(deviceId.get());
            }
        }
    }

    @SerializedName("msg_data")
    public @Nullable Device msgData;
}
