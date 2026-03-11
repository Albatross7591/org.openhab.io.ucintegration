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
import org.openhab.io.ucintegration.internal.uc.message.dto.AvailableEntitiesFilterData;

import com.google.gson.annotations.SerializedName;

/**
 * Retrieve the available entities from OpenHab.
 * Remote expect reponse {@link AvailableEntitiesResponse}.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class GetAvailableEntitiesRequest extends RequestBase {

    public GetAvailableEntitiesRequest() {
        msg = RequestMessage.GET_AVAILABLE_ENTITIES;
    }

    public GetAvailableEntitiesRequest(String messageJson) {
        super(messageJson);
        final GetAvailableEntitiesRequest message = JsonFunctions.fromJson(messageJson,
                GetAvailableEntitiesRequest.class);
        this.msgData = message.msgData;
    }

    @SerializedName("msg_data")
    public @Nullable AvailableEntitiesFilter msgData = new AvailableEntitiesFilter();

    public class AvailableEntitiesFilter {
        public @Nullable AvailableEntitiesFilterData filter;
    }
}
