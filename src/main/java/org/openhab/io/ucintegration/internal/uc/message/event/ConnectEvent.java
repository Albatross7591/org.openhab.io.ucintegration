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
package org.openhab.io.ucintegration.internal.uc.message.event;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.dto.Device;

import com.google.gson.annotations.SerializedName;

/**
 * Event to inform remote on device state
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ConnectEvent extends EventBase {
    public ConnectEvent() {
        msg = EventMessage.CONNECT;
        cat = EventCategory.DEVICE;
    }

    public ConnectEvent(String messageJson) {
        super(messageJson);
        final ConnectEvent event = JsonFunctions.fromJson(messageJson, ConnectEvent.class);
        this.msgData = event.msgData;
    }

    public ConnectEvent(Device device) {
        this();
        msgData = device;
    }

    @SerializedName("msg_data")
    public @Nullable Device msgData;
}
