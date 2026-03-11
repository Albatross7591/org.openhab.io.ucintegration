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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_PATH_BASE;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.eclipse.jetty.client.HttpClient;
import org.openhab.core.events.EventPublisher;
import org.openhab.core.i18n.TranslationProvider;
import org.openhab.core.io.net.http.HttpClientFactory;
import org.openhab.core.io.transport.mdns.MDNSService;
import org.openhab.core.items.ItemRegistry;
import org.openhab.core.items.MetadataRegistry;
import org.openhab.core.net.HttpServiceUtil;
import org.openhab.core.net.NetworkAddressService;
import org.openhab.core.thing.ThingRegistry;
import org.openhab.core.thing.link.ItemChannelLinkRegistry;
import org.openhab.core.transform.TransformationRegistry;
import org.openhab.core.voice.VoiceManager;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.ComponentContext;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.event.EventAdmin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@link UcIntegrationServiceContext} class defines common references used across the whole service.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UcIntegrationServiceContext {

    private static final Logger LOGGER = LoggerFactory.getLogger(UcIntegrationServiceContext.class);

    @Reference
    private static @Nullable ThingRegistry thingRegistry;
    @Reference
    private static @Nullable ItemRegistry itemRegistry;
    @Reference
    private static @Nullable ItemChannelLinkRegistry itemChannelLinkRegistry;
    @Reference
    private static @Nullable MetadataRegistry metadataRegistry;
    @Reference
    private static @Nullable TransformationRegistry transformationRegistry;
    @Reference
    private static @Nullable NetworkAddressService networkAddressService;
    @Reference
    private static @Nullable HttpClientFactory httpClientFactory;
    @Reference
    private static @Nullable HttpClient httpClient;
    @Reference
    private static @Nullable MDNSService mdnsService;
    @Reference
    private static @Nullable EventAdmin eventAdmin;
    @Reference
    private static @Nullable EventPublisher eventPublisher;
    @Reference
    private static @Nullable ConfigurationAdmin configurationAdmin;
    @Reference
    private static @Nullable VoiceManager voiceManager;
    @Reference
    private static @Nullable TranslationProvider i18nProvider;

    private static Integer port = -1;

    public static void initialize(ThingRegistry thingRegistry, ItemRegistry itemRegistry,
            ItemChannelLinkRegistry itemChannelLinkRegistry, MetadataRegistry metadataRegistry,
            TransformationRegistry transformationRegistry, NetworkAddressService networkAddressService,
            HttpClientFactory httpClientFactory, MDNSService mdnsService, EventAdmin eventAdmin,
            EventPublisher eventPublisher, ConfigurationAdmin configurationAdmin, ComponentContext componentContext,
            VoiceManager voiceManager, TranslationProvider i18nProvider) {

        UcIntegrationServiceContext.thingRegistry = thingRegistry;
        UcIntegrationServiceContext.itemRegistry = itemRegistry;
        UcIntegrationServiceContext.itemChannelLinkRegistry = itemChannelLinkRegistry;
        UcIntegrationServiceContext.metadataRegistry = metadataRegistry;
        UcIntegrationServiceContext.transformationRegistry = transformationRegistry;
        UcIntegrationServiceContext.networkAddressService = networkAddressService;
        UcIntegrationServiceContext.httpClientFactory = httpClientFactory;
        UcIntegrationServiceContext.httpClient = httpClientFactory.getCommonHttpClient();
        UcIntegrationServiceContext.mdnsService = mdnsService;
        UcIntegrationServiceContext.eventAdmin = eventAdmin;
        UcIntegrationServiceContext.eventPublisher = eventPublisher;
        UcIntegrationServiceContext.configurationAdmin = configurationAdmin;
        UcIntegrationServiceContext.voiceManager = voiceManager;
        UcIntegrationServiceContext.i18nProvider = i18nProvider;

        port = HttpServiceUtil.getHttpServicePort(componentContext.getBundleContext());
        LOGGER.debug("UC integration started at http(s): {}{}", getOpenhabAddress(), INTEGRATION_PATH_BASE);
    }

    public static ThingRegistry getThingRegistry() {
        return Objects.requireNonNull(thingRegistry);
    }

    public static ItemRegistry getItemRegistry() {
        return Objects.requireNonNull(itemRegistry);
    }

    public static ItemChannelLinkRegistry getItemChannelLinkRegistry() {
        return Objects.requireNonNull(itemChannelLinkRegistry);
    }

    public static MetadataRegistry getMetadataRegistry() {
        return Objects.requireNonNull(metadataRegistry);
    }

    public static TransformationRegistry getTransformationRegistry() {
        return Objects.requireNonNull(transformationRegistry);
    }

    public static NetworkAddressService getNetworkAddressService() {
        return Objects.requireNonNull(networkAddressService);
    }

    public static HttpClientFactory getHttpClientFactory() {
        return Objects.requireNonNull(httpClientFactory);
    }

    public static HttpClient getHttpClient() {
        return Objects.requireNonNull(httpClient);
    }

    public static MDNSService getMDNSService() {
        return Objects.requireNonNull(mdnsService);
    }

    public static EventAdmin getEventAdmin() {
        return Objects.requireNonNull(eventAdmin);
    }

    public static EventPublisher getEventPublisher() {
        return Objects.requireNonNull(eventPublisher);
    }

    public static ConfigurationAdmin getConfigurationAdmin() {
        return Objects.requireNonNull(configurationAdmin);
    }

    public static TranslationProvider getTranslationProvider() {
        return Objects.requireNonNull(i18nProvider);
    }

    public static VoiceManager getVoiceManager() {
        return Objects.requireNonNull(voiceManager);
    }

    public static String getOpenhabIP() {
        return Objects.requireNonNullElse(getNetworkAddressService().getPrimaryIpv4HostAddress(), "0.0.0.0");
    }

    public static Integer getOpenhabPort() {
        if (port == -1) {
            return 8080;
        }
        return port;
    }

    public static String getOpenhabAddress() {
        return String.format("%s:%s", getOpenhabIP(), Integer.toString(getOpenhabPort()));
    }
}
