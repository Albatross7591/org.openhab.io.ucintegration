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
import org.openhab.io.ucintegration.internal.setup.dto.SettingsPage;
import org.openhab.io.ucintegration.internal.uc.message.dto.DriverMetadata;
import org.openhab.io.ucintegration.internal.uc.message.request.GetDriverMetadataRequest;

import com.google.gson.annotations.SerializedName;

/**
 * Driver metadata response information response to remote
 * Reponse to remote request {@link GetDriverMetadataRequest}.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class DriverMetadataResponse extends ResponseBase {
    public DriverMetadataResponse() {
        msg = ResponseMessage.DRIVER_METADATA;
    }

    public DriverMetadataResponse(GetDriverMetadataRequest request) {
        this();
        reqId = request.id;
    }

    public DriverMetadataResponse(GetDriverMetadataRequest request, SettingsPage setupPage) {
        this(request);
        msgData = new DriverMetadata(setupPage);
    }

    public DriverMetadataResponse(GetDriverMetadataRequest request, DriverMetadata driverMetadata) {
        this(request);
        msgData = driverMetadata;
    }

    @SerializedName("msg_data")
    public DriverMetadata msgData = new DriverMetadata();
}
