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
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.dto.Device;

import com.google.gson.annotations.SerializedName;

/**
 * Get the current integration driver or device state.
 * Remote expect reponse {@link DeviceStateResponse}.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class GetDeviceStateRequest extends RequestBase {

    public GetDeviceStateRequest() {
        msg = RequestMessage.GET_DEVICE_STATE;
    }

    public GetDeviceStateRequest(String messageJson) {
        super(messageJson);
        final GetDeviceStateRequest message = JsonFunctions.fromJson(messageJson, GetDeviceStateRequest.class);
        this.msgData = message.msgData;
    }

    @SerializedName("msg_data")
    public @Nullable Device msgData;
}
