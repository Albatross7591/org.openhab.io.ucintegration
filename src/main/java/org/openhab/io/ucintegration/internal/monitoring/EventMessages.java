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

package org.openhab.io.ucintegration.internal.monitoring;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * The {@link EventMessages} class defines event messages the UC Integration can send. The messages are handled in
 * {@link IntegrationEvents}
 * 
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EventMessages {
    private static final String TOPIC_BASE = "openhab/io/ucintegration/";
    public static final String EVENT_FILTER = "event.topics=" + TOPIC_BASE + "*";
    public static final String EVENT_READY = TOPIC_BASE + "UC_INTEGRATION_READY";
    public static final String WEBSOCKET_READY = TOPIC_BASE + "WEBSOCKET_READY";
    public static final String WEBSITE_READY = TOPIC_BASE + "WEBSITE_READY";
    public static final String REMOTE_APIKEY_RECEIVED = TOPIC_BASE + "REMOTE_APIKEY_RECEIVED";
}
