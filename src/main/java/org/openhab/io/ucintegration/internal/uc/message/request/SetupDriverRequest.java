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
import org.openhab.io.ucintegration.internal.uc.message.dto.SetupDriverData;

import com.google.gson.annotations.SerializedName;

/**
 * Request to start driver setup
 * Remote expect reponse {@link ResultResponse} and followed by {@link DriverSetupChange}
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SetupDriverRequest extends RequestBase {
    public SetupDriverRequest() {
        msg = "setup_driver";
    }

    public SetupDriverRequest(String messageJson) {
        super(messageJson);
        final SetupDriverRequest message = JsonFunctions.fromJson(messageJson, SetupDriverRequest.class);
        this.msgData = message.msgData;
    }

    @SerializedName("msg_data")
    public SetupDriverData msgData = new SetupDriverData();
}
