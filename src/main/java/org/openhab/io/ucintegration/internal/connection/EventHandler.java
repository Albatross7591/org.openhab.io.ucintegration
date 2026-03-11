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
package org.openhab.io.ucintegration.internal.connection;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;
import org.openhab.io.ucintegration.internal.uc.message.dto.DeviceState.DeviceStates;
import org.openhab.io.ucintegration.internal.uc.message.event.ConnectEvent;
import org.openhab.io.ucintegration.internal.uc.message.event.DeviceStateEvent;
import org.openhab.io.ucintegration.internal.uc.message.event.EventBase;
import org.openhab.io.ucintegration.internal.uc.message.event.EventMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class process events from UC remotes (received in {@link IntegrationSocket})
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public final class EventHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(EventHandler.class);

    public static final void processEventMessage(RemoteHandler remote, String messageJson) {
        final EventBase event = new EventBase(messageJson);

        switch (event.msg) {
            case EventMessage.CONNECT:
                final ConnectEvent connectEvent = new ConnectEvent(messageJson);
                final DeviceStateEvent deviceStateEvent = new DeviceStateEvent(connectEvent, DeviceStates.CONNECTED);
                remote.sendMessage(deviceStateEvent.toJson());
                break;
            case EventMessage.ENTER_STANDBY:
                remote.setStandbyMode(true);
                break;
            case EventMessage.EXIT_STANDBY:
                remote.setStandbyMode(false);
                break;
            default:
                LOGGER.warn("Unknown event {} from {}. Details: {}", event.msg, remote.getRemoteAddress(), messageJson);
                break;
        }
    }
}
