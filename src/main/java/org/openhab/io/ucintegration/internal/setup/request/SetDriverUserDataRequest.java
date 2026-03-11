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
package org.openhab.io.ucintegration.internal.setup.request;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.setup.dto.SetupDriver;
import org.openhab.io.ucintegration.internal.uc.message.request.RequestBase;

import com.google.gson.annotations.SerializedName;

/**
 * Request to start driver setup
 * Remote expect reponse {@link ResultResponse} and followed by {@link DriverSetupChange}
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SetDriverUserDataRequest extends RequestBase {
    public SetDriverUserDataRequest(SetupDriver userRequest) {
        msg = "set_driver_user_data";
        this.msgData = userRequest;
    }

    @SerializedName("msg_data")
    public SetupDriver msgData;
}
