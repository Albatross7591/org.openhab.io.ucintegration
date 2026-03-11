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
 * This class handles openHAB inbbx events (received in {@link OpenhabEventSubscriber})
 * 
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class InboxEvents {
    public static void processInboxAddedEvent(Event event) {
        /* Not Used */
        // InboxAddedEvent inboxAddedEvent = (InboxAddedEvent) event;
    }

    public static void processInboxUpdatedEvent(Event event) {
        /* Not Used */
        // InboxUpdatedEvent inboxUpdatedEvent = (InboxUpdatedEvent) event;
    }

    public static void processInboxRemovedEvent(Event event) {
        /* Not Used */
        // InboxRemovedEvent inboxRemovedEvent = (InboxRemovedEvent) event;
    }
}
