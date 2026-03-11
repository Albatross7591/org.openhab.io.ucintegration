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

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.config.ConfigStore;
import org.openhab.io.ucintegration.internal.connection.AdvertisementService;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.event.Event;
import org.osgi.service.event.EventConstants;
import org.osgi.service.event.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@link IntegrationEvents} class process the event messages used in the Uc Integration. The messages are defined
 * in
 * {@link EventMessages}
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@Component(immediate = true, service = EventHandler.class, property = EventMessages.EVENT_FILTER)
@NonNullByDefault
public class IntegrationEvents implements EventHandler {
    private final Logger logger = LoggerFactory.getLogger(IntegrationEvents.class);
    // private static Boolean isMdnsStarted = false;
    private static Boolean isWebsocketReady = false;
    private static Boolean isWebsiteReady = false;

    private @Nullable ServiceRegistration<?> eventHandler;

    @Activate
    protected void activate(BundleContext bc) {
        logger.debug("ServiceRegistration activated");
        Dictionary<String, Object> properties = new Hashtable<>();
        properties.put(EventConstants.EVENT_TOPIC, EventMessages.EVENT_READY);

        eventHandler = bc.registerService(EventHandler.class, this, properties);
    }

    @Deactivate
    protected void deactivate() {
        unregisterEventHandler();
    }

    @Override
    public void handleEvent(@Nullable Event event) {
        if (Objects.isNull(event)) {
            return;
        }
        event = Objects.requireNonNull(event);
        logger.trace("Received integration event with topic: {}", event.toString());
        switch (event.getTopic()) {
            case EventMessages.WEBSITE_READY:
                if (!isWebsiteReady) {
                    isWebsiteReady = true;
                    // actions?
                }
                break;
            case EventMessages.WEBSOCKET_READY:
                if (!isWebsocketReady) {
                    isWebsocketReady = true;
                    if (ConfigStore.getMdnsEnabled()) {
                        AdvertisementService.start();
                    }
                }
                break;

            default:
                break;
        }
    }

    private void unregisterEventHandler() {
        ServiceRegistration<?> localEventHandler = eventHandler;
        if (Objects.nonNull(localEventHandler)) {
            try {
                localEventHandler.unregister();
                eventHandler = null;
            } catch (IllegalStateException e) {
                logger.trace("EventHandler already unregistered", e);
            }
        }
    }
}
