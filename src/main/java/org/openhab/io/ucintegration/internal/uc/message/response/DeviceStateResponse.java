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
package org.openhab.io.ucintegration.internal.uc.message.response;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.message.dto.DeviceState;
import org.openhab.io.ucintegration.internal.uc.message.dto.DeviceState.DeviceStates;
import org.openhab.io.ucintegration.internal.uc.message.request.GetDeviceStateRequest;

import com.google.gson.annotations.SerializedName;

/**
 * Device state response to remote
 * Reponse to remote request {@link GetDeviceStateRequest}.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class DeviceStateResponse extends ResponseBase {

    public DeviceStateResponse() {
        msg = ResponseMessage.DEVICE_STATE;
    }

    public DeviceStateResponse(GetDeviceStateRequest request) {
        this();
        reqId = request.id;
    }

    public DeviceStateResponse(GetDeviceStateRequest request, DeviceStates state) {
        this();
        reqId = request.id;
        msgData.state = state;
    }

    public String cat = "DEVICE";

    @SerializedName("msg_data")
    public DeviceState msgData = new DeviceState();
}
