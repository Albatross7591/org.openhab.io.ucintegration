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

/**
 * Response messages
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ResponseMessage {
    public static final String AUTHENTICATION = "authentication";
    public static final String AVAILABLE_ENTITIES = "available_entities";
    public static final String DEVICE_STATE = "device_state";
    public static final String DRIVER_METADATA = "driver_metadata";
    public static final String DRIVER_VERSION = "driver_version";
    public static final String ENTITY_STATES = "entity_states";
    public static final String MEDIA_BROWSE = "media_browse";
    public static final String MEDIA_SEARCH = "media_search";
    public static final String RESULT = "result";
    public static final String NONE = "";
}
