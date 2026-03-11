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
package org.openhab.io.ucintegration.internal;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.THING_TYPE_UID_REMOTE;

import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.addon.AddonInfoRegistry;
import org.openhab.core.events.EventPublisher;
import org.openhab.core.i18n.TranslationProvider;
import org.openhab.core.io.net.http.HttpClientFactory;
import org.openhab.core.io.transport.mdns.MDNSService;
import org.openhab.core.items.ItemRegistry;
import org.openhab.core.items.MetadataRegistry;
import org.openhab.core.net.NetworkAddressService;
import org.openhab.core.thing.Thing;
import org.openhab.core.thing.ThingRegistry;
import org.openhab.core.thing.link.ItemChannelLinkRegistry;
import org.openhab.core.transform.TransformationRegistry;
import org.openhab.core.voice.VoiceManager;
import org.openhab.io.ucintegration.internal.connection.AdvertisementService;
import org.openhab.io.ucintegration.internal.remote.RemoteFactory;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.ComponentContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.event.EventAdmin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class starts the UC Remote integration service and implements interface to communicate with the remote.
 *
 * @author Marijn Clarijs - Initial contribution
 * 
 */

@Component(immediate = true, service = UcIntegrationService.class)
@NonNullByDefault
public class UcIntegrationService {

    private final Logger logger = LoggerFactory.getLogger(UcIntegrationService.class);

    @Activate
    public UcIntegrationService(final @Reference ThingRegistry thingRegistry,
            final @Reference ItemRegistry itemRegistry,
            final @Reference ItemChannelLinkRegistry itemChannelLinkRegistry,
            final @Reference MetadataRegistry metadataRegistry,
            final @Reference TransformationRegistry transformationRegistry,
            final @Reference NetworkAddressService networkAddressService,
            final @Reference HttpClientFactory httpClientFactory, final @Reference MDNSService mdnsService,
            final @Reference EventAdmin eventAdmin, final @Reference EventPublisher eventPublisher,
            final @Reference VoiceManager voiceManager, final @Reference TranslationProvider i18nProvider,
            final @Reference ConfigurationAdmin configurationAdmin,
            final @Reference AddonInfoRegistry addonInfoRegistry, ComponentContext componentContext) {
        logger.info("UC Remote integration Service started");

        UcIntegrationServiceContext.initialize(thingRegistry, itemRegistry, itemChannelLinkRegistry, metadataRegistry,
                transformationRegistry, networkAddressService, httpClientFactory, mdnsService, eventAdmin,
                eventPublisher, configurationAdmin, componentContext, voiceManager, i18nProvider);

        // collect known UC remotes
        for (Thing thing : thingRegistry.getAll().stream()
                .filter(t -> t.getThingTypeUID().equals(THING_TYPE_UID_REMOTE)).collect(Collectors.toList())) {
            RemoteFactory.addRemote(new RemoteHandler(thing));
        }
    }

    @Deactivate
    public void deactivate() {
        AdvertisementService.stop();
        logger.info("UC Remote integration Service stopped");
    }
}
