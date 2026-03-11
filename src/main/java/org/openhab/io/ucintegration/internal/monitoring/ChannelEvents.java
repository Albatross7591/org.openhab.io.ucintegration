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
import org.openhab.core.thing.events.ChannelDescriptionChangedEvent;
import org.openhab.core.thing.link.events.ItemChannelLinkAddedEvent;
import org.openhab.core.thing.link.events.ItemChannelLinkRemovedEvent;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.monitoring.payload.PayloadChannelLinkAddedRemoved;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class handles openHAB channel events (received in {@link OpenhabEventSubscriber})
 * 
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ChannelEvents {
    private static final Logger LOGGER = LoggerFactory.getLogger(ChannelEvents.class);

    public static void processChannelDescriptionChangedEvent(Event event) {
        final ChannelDescriptionChangedEvent channelDescriptionChangedEvent = (ChannelDescriptionChangedEvent) event;
        for (String itemId : channelDescriptionChangedEvent.getLinkedItemNames()) {
            if (MappingRegistry.isEntityOrFeature(itemId)) {
                LOGGER.trace("UC integration received channel description change event: {}",
                        channelDescriptionChangedEvent.toString());
                UpdateFunctions.processUpdatedItem(itemId);
            }
        }
    }

    public static void processChannelTriggeredEvent(Event event) {
        // ChannelTriggeredEvent channelTriggeredEvent = (ChannelTriggeredEvent) event;
        // not used for now (necessary when triggers can be linked to UC entities), in the future?
    }

    public static void processItemChannelLinkAddedEvent(Event event) {
        final ItemChannelLinkAddedEvent itemChannelLinkAddedEvent = (ItemChannelLinkAddedEvent) event;
        final PayloadChannelLinkAddedRemoved payloadChannel = new PayloadChannelLinkAddedRemoved(
                itemChannelLinkAddedEvent.getPayload());
        if (MappingRegistry.isEntityOrFeature(payloadChannel.itemName)) {
            LOGGER.trace("UC integration received channel link added event: {}", itemChannelLinkAddedEvent.toString());
            UpdateFunctions.processUpdatedItem(payloadChannel.itemName);
        }
    }

    public static void processItemChannelLinkRemovedEvent(Event event) {
        final ItemChannelLinkRemovedEvent itemChannelLinkRemovedEvent = (ItemChannelLinkRemovedEvent) event;
        final PayloadChannelLinkAddedRemoved payloadChannel = new PayloadChannelLinkAddedRemoved(
                itemChannelLinkRemovedEvent.getPayload());
        if (MappingRegistry.isEntityOrFeature(payloadChannel.itemName)) {
            LOGGER.trace("UC integration received channel link removed event: {}",
                    itemChannelLinkRemovedEvent.toString());
            UpdateFunctions.processUpdatedItem(payloadChannel.itemName);
        }
    }
}
