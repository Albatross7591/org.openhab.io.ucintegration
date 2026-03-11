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

/**
 * Event messages
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public final class EventMessage {
    public static final String ASSISTANT_EVENT = "assistant_event";
    public static final String CONNECT = "connect";
    public static final String DEVICE_STATE = "device_state";
    public static final String DRIVER_SETUP_CHANGE = "driver_setup_change";
    public static final String ENTITY_AVAILABLE = "entity_available";
    public static final String ENTITY_CHANGE = "entity_change";
    public static final String ENTITY_REMOVED = "entity_removed";
    public static final String ENTER_STANDBY = "enter_standby";
    public static final String EXIT_STANDBY = "exit_standby";
    public static final String NONE = "";
}
