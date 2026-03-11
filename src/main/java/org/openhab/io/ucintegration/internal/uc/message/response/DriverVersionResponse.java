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
import org.openhab.io.ucintegration.internal.uc.message.dto.DriverVersion;
import org.openhab.io.ucintegration.internal.uc.message.request.GetDriverVersionRequest;

import com.google.gson.annotations.SerializedName;

/**
 * Device state response to remote
 * Reponse to remote request {@link GetDeviceStateRequest}.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class DriverVersionResponse extends ResponseBase {

    public DriverVersionResponse() {
        msg = ResponseMessage.DRIVER_VERSION;
    }

    public DriverVersionResponse(GetDriverVersionRequest request) {
        this();
        reqId = request.id;
    }

    @SerializedName("msg_data")
    public DriverVersion msgData = new DriverVersion();
}
