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

/**
 * Request messages
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RequestMessage {
    public static final String ENTITY_COMMAND = "entity_command";
    public static final String GET_AVAILABLE_ENTITIES = "get_available_entities";
    public static final String GET_DEVICE_STATE = "get_device_state";
    public static final String GET_DRIVER_METADATA = "get_driver_metadata";
    public static final String GET_DRIVER_VERSION = "get_driver_version";
    public static final String GET_ENTITY_STATES = "get_entity_states";
    public static final String SUBSCRIBE_EVENTS = "subscribe_events";
    public static final String SETUP_DRIVER = "setup_driver";
    public static final String BROWSE_MEDIA = "browse_media";
    public static final String SEARCH_MEDIA = "search_media";
    public static final String NONE = "";
}
