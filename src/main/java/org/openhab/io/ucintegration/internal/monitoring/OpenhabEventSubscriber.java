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

import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.config.discovery.inbox.events.InboxAddedEvent;
import org.openhab.core.config.discovery.inbox.events.InboxRemovedEvent;
import org.openhab.core.config.discovery.inbox.events.InboxUpdatedEvent;
import org.openhab.core.events.Event;
import org.openhab.core.events.EventSubscriber;
import org.openhab.core.items.events.GroupItemStateChangedEvent;
import org.openhab.core.items.events.ItemAddedEvent;
import org.openhab.core.items.events.ItemCommandEvent;
import org.openhab.core.items.events.ItemRemovedEvent;
import org.openhab.core.items.events.ItemStateChangedEvent;
import org.openhab.core.items.events.ItemStateEvent;
import org.openhab.core.items.events.ItemStatePredictedEvent;
import org.openhab.core.items.events.ItemUpdatedEvent;
import org.openhab.core.thing.events.ChannelDescriptionChangedEvent;
import org.openhab.core.thing.events.ChannelTriggeredEvent;
import org.openhab.core.thing.events.ThingAddedEvent;
import org.openhab.core.thing.events.ThingRemovedEvent;
import org.openhab.core.thing.events.ThingStatusInfoChangedEvent;
import org.openhab.core.thing.events.ThingStatusInfoEvent;
import org.openhab.core.thing.events.ThingUpdatedEvent;
import org.openhab.core.thing.link.events.ItemChannelLinkAddedEvent;
import org.openhab.core.thing.link.events.ItemChannelLinkRemovedEvent;
import org.osgi.service.component.annotations.Component;

/**
 * This class receives the openHAB event messages. The events will be handled in {@link ChannelEvents},
 * {@link InboxEvents}, {@link ItemEvents} and {@link ThingEvents}
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@Component(immediate = true, service = EventSubscriber.class)
@NonNullByDefault
public class OpenhabEventSubscriber implements EventSubscriber {
    // private static final Logger logger = LoggerFactory.getLogger(OpenhabEventSubscriber.class);

    /** The scheduler to use to schedule event processing */
    // scheduler disabled, causing update issues (event not handled in correct order)
    // private final ScheduledExecutorService scheduler = ThreadPoolManager
    // .getScheduledPool(UcIntegrationServiceConstants.THREAD_POOL_NAME);

    private final Set<String> subscribedEventTypes = Set.of(ItemAddedEvent.TYPE, ItemRemovedEvent.TYPE,
            ItemUpdatedEvent.TYPE, ItemCommandEvent.TYPE, ItemStateChangedEvent.TYPE, GroupItemStateChangedEvent.TYPE,
            ThingAddedEvent.TYPE, ThingRemovedEvent.TYPE, ThingUpdatedEvent.TYPE, InboxAddedEvent.TYPE,
            ItemChannelLinkAddedEvent.TYPE, ItemChannelLinkRemovedEvent.TYPE, ChannelDescriptionChangedEvent.TYPE);
    // not needed:
    // ItemStateEvent.TYPE, ItemStatePredictedEvent.TYPE,
    // ThingStatusInfoEvent.TYPE, ThingStatusInfoChangedEvent.TYPE,
    // InboxRemovedEvent.TYPE,
    // ChannelTriggeredEvent.TYPE,

    @Override
    public Set<String> getSubscribedEventTypes() {
        return subscribedEventTypes;
    }

    @Override
    public void receive(Event event) {
        // scheduler.execute(() -> processEvent(event));
        // scheduler disabled, causing update issues (event not handled in correct order)
        processEvent(event);
    }

    private void processEvent(Event event) {
        if (event.getClass().equals(ItemAddedEvent.class)) {
            ItemEvents.processItemAddedEvent(event);
        } else if (event.getClass().equals(ItemRemovedEvent.class)) {
            ItemEvents.processItemRemovedEvent(event);
        } else if (event.getClass().equals(ItemUpdatedEvent.class)) {
            ItemEvents.processItemUpdatedEvent(event);
        } else if (event.getClass().equals(ItemCommandEvent.class)) {
            ItemEvents.processItemCommandEvent(event);
        } else if (event.getClass().equals(ItemStatePredictedEvent.class)) {
            ItemEvents.processItemStatePredictedEvent(event);
        } else if (event.getClass().equals(ItemStateEvent.class)) {
            ItemEvents.processItemStateEvent(event);
        } else if (event.getClass().equals(ItemStateChangedEvent.class)) {
            ItemEvents.processItemStateChangedEvent(event);
        } else if (event.getClass().equals(GroupItemStateChangedEvent.class)) {
            ItemEvents.processGroupItemStateChangedEvent(event);
        } else if (event.getClass().equals(ThingAddedEvent.class)) {
            ThingEvents.processThingAddedEvent(event);
        } else if (event.getClass().equals(ThingRemovedEvent.class)) {
            ThingEvents.processThingRemovedEvent(event);
        } else if (event.getClass().equals(ThingUpdatedEvent.class)) {
            ThingEvents.processThingUpdatedEvent(event);
        } else if (event.getClass().equals(ThingStatusInfoEvent.class)) {
            ThingEvents.processThingStatusInfoEvent(event);
        } else if (event.getClass().equals(ThingStatusInfoChangedEvent.class)) {
            ThingEvents.processThingStatusInfoChangedEvent(event);
        } else if (event.getClass().equals(InboxAddedEvent.class)) {
            InboxEvents.processInboxAddedEvent(event);
        } else if (event.getClass().equals(InboxRemovedEvent.class)) {
            InboxEvents.processInboxRemovedEvent(event);
        } else if (event.getClass().equals(InboxUpdatedEvent.class)) {
            InboxEvents.processInboxUpdatedEvent(event);
        } else if (event.getClass().equals(ChannelDescriptionChangedEvent.class)) {
            ChannelEvents.processChannelDescriptionChangedEvent(event);
        } else if (event.getClass().equals(ChannelTriggeredEvent.class)) {
            ChannelEvents.processChannelTriggeredEvent(event);
        } else if (event.getClass().equals(ItemChannelLinkAddedEvent.class)) {
            ChannelEvents.processItemChannelLinkAddedEvent(event);
        } else if (event.getClass().equals(ItemChannelLinkRemovedEvent.class)) {
            ChannelEvents.processItemChannelLinkRemovedEvent(event);
        }
    }
}
