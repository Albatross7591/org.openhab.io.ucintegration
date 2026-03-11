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
import org.openhab.core.events.Event;

/**
 * This class handles openHAB thing events (received in {@link OpenhabEventSubscriber})
 * 
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ThingEvents {

    public static void processThingAddedEvent(Event event) {
        /* Not Used */
        // ThingAddedEvent thingAddedEvent = (ThingAddedEvent) event;
    }

    public static void processThingRemovedEvent(Event event) {
        // ThingRemovedEvent thingRemovedEvent = (ThingRemovedEvent) event;
        // Not necessary to process (if linked Items are removed, another event will trigger
        // Possible actions:
        // - make all linked items UNAVAILABLE
        // - remote all items from available items
        // - send update(s) to remote(s)
    }

    public static void processThingUpdatedEvent(Event event) {
        // ThingUpdatedEvent thingUpdatedEvent = (ThingUpdatedEvent) event;
        // Update UC entities if a thing is updated?
    }

    public static void processThingStatusInfoEvent(Event event) {
        /* Not Used */
        // ThingStatusInfoEvent thingStatusInfoEvent = (ThingStatusInfoEvent) event;
    }

    public static void processThingStatusInfoChangedEvent(Event event) {
        // ThingStatusInfoChangedEvent thingAddedEvent = (ThingStatusInfoChangedEvent) event;
        // Update UC entities if a thing (and items) changed status (UNINITIALIZED -> INITIALIZING, INITIALIZING ->
        // UNKNOWN, UNKNOWN -> ONLINE?
    }
}
