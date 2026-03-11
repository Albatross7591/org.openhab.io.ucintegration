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

import java.util.ArrayList;
import java.util.List;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;

import com.google.gson.annotations.SerializedName;

/**
 * Request from remote to subscribe to entity state change events to receive {@link EntityStateChangeEvent} events from
 * from
 * OpenHab.
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class SubscribeEventsRequest extends RequestBase {

    public SubscribeEventsRequest() {
        msg = RequestMessage.SUBSCRIBE_EVENTS;
    }

    public SubscribeEventsRequest(List<String> entityIds) {
        this();
        msgData.entityIds = entityIds;
    }

    public SubscribeEventsRequest(String messageJson) {
        super(messageJson);
        final SubscribeEventsRequest message = JsonFunctions.fromJson(messageJson, SubscribeEventsRequest.class);
        this.msgData = message.msgData;
    }

    @SerializedName("msg_data")
    public SubscribeEvents msgData = new SubscribeEvents();

    public class SubscribeEvents {
        public SubscribeEvents() {
        }

        @SerializedName("device_id")
        public @Nullable String deviceId;

        @SerializedName("entity_ids")
        public List<String> entityIds = new ArrayList<>();
    }
}
