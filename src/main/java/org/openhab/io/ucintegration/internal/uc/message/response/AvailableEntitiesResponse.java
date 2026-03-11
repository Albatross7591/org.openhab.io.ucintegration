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

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.message.dto.AvailableEntitiesFilterData;
import org.openhab.io.ucintegration.internal.uc.message.request.GetAvailableEntitiesRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.GetAvailableEntitiesRequest.AvailableEntitiesFilter;

import com.google.gson.annotations.SerializedName;

/**
 * Available entities response to remote
 * Reponse to remote request {@link GetAvailableEntitiesRequest}.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class AvailableEntitiesResponse extends ResponseBase {

    public AvailableEntitiesResponse() {
        msg = ResponseMessage.AVAILABLE_ENTITIES;
    }

    public AvailableEntitiesResponse(GetAvailableEntitiesRequest request) {
        this();
        reqId = request.id;
        msgData.availableEntities = new ArrayList<Entity>();
        final Optional<AvailableEntitiesFilter> data = Optional.ofNullable(request.msgData);
        if (data.isPresent()) {
            final Optional<AvailableEntitiesFilterData> filter = Optional.ofNullable(data.get().filter);
            if (filter.isPresent()) {
                msgData.filter = filter.get();
            }
        }
    }

    @SerializedName("msg_data")
    public AvailableEntitiesData msgData = new AvailableEntitiesData();

    public class AvailableEntitiesData {
        public @Nullable AvailableEntitiesFilterData filter;

        @SerializedName("available_entities")
        public List<Entity> availableEntities = new ArrayList<>();
    }
}
