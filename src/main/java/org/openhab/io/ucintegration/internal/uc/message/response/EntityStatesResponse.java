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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityState;
import org.openhab.io.ucintegration.internal.uc.message.request.GetEntityStatesRequest;

import com.google.gson.annotations.SerializedName;

/**
 * Entity states response to remote
 * Reponse to remote request {@link GetEntityStatesRequest}.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EntityStatesResponse extends ResponseBase {
    public EntityStatesResponse() {
        msg = ResponseMessage.ENTITY_STATES;
    }

    public EntityStatesResponse(GetEntityStatesRequest request, List<EntityState> entityStates) {
        this();
        reqId = request.id;
        msgData = entityStates;
    }

    @SerializedName("msg_data")
    public List<EntityState> msgData = new ArrayList<>();
}
