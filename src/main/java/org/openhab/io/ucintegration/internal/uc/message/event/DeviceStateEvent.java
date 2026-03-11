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

import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.dto.Device;
import org.openhab.io.ucintegration.internal.uc.message.dto.DeviceState;
import org.openhab.io.ucintegration.internal.uc.message.dto.DeviceState.DeviceStates;

import com.google.gson.annotations.SerializedName;

/**
 * Event to inform remote on device state changes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class DeviceStateEvent extends EventBase {
    public DeviceStateEvent() {
        msg = EventMessage.DEVICE_STATE;
        cat = EventCategory.DEVICE;
    }

    public DeviceStateEvent(String messageJson) {
        super(messageJson);
        final DeviceStateEvent event = JsonFunctions.fromJson(messageJson, DeviceStateEvent.class);
        this.msgData = event.msgData;
    }

    public DeviceStateEvent(DeviceStates state) {
        this();
        msgData.state = state;
    }

    public DeviceStateEvent(ConnectEvent connectEvent, DeviceStates state) {
        this(state);
        final Optional<Device> data = Optional.ofNullable(connectEvent.msgData);
        if (data.isPresent()) {
            final Optional<String> deviceId = Optional.ofNullable(data.get().deviceId);
            if (deviceId.isPresent()) {
                msgData.deviceId = deviceId.get();
            }
        }
    }

    @SerializedName("msg_data")
    public DeviceState msgData = new DeviceState();
}
