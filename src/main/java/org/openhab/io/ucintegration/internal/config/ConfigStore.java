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
package org.openhab.io.ucintegration.internal.config;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.EXAMPLES_ROOT_NODE;

import java.util.Map;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.addon.AddonInfoRegistry;
import org.openhab.core.config.core.ConfigurableService;
import org.openhab.core.events.EventPublisher;
import org.openhab.core.i18n.TranslationProvider;
import org.openhab.core.io.net.http.HttpClientFactory;
import org.openhab.core.io.transport.mdns.MDNSService;
import org.openhab.core.items.Item;
import org.openhab.core.items.ItemRegistry;
import org.openhab.core.items.MetadataRegistry;
import org.openhab.core.net.NetworkAddressService;
import org.openhab.core.thing.ThingRegistry;
import org.openhab.core.thing.link.ItemChannelLinkRegistry;
import org.openhab.core.transform.TransformationRegistry;
import org.openhab.core.voice.VoiceManager;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.connection.AdvertisementService;
import org.openhab.io.ucintegration.internal.examples.ExampleModelStructure;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.ComponentContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.event.EventAdmin;

/**
 * This component contains the service configuration (uses {@link IntegrationServiceConfig} for storing data)
 * ). It also process configuration changes.
 *
 * @author Marijn Clarijs - Initial contribution
 * 
 */

@Component(immediate = true, service = ConfigStore.class, configurationPid = UcIntegrationServiceConstants.CONFIG_PID)
@ConfigurableService(category = "io", label = "UC Remote Integration", description_uri = "io:ucintegration")
@NonNullByDefault
public class ConfigStore {

    protected static IntegrationServiceConfig config = new IntegrationServiceConfig();

    @Activate
    public ConfigStore(final @Reference ThingRegistry thingRegistry, final @Reference ItemRegistry itemRegistry,
            final @Reference ItemChannelLinkRegistry itemChannelLinkRegistry,
            final @Reference MetadataRegistry metadataRegistry,
            final @Reference TransformationRegistry transformationRegistry,
            final @Reference NetworkAddressService networkAddressService,
            final @Reference HttpClientFactory httpClientFactory, final @Reference MDNSService mdnsService,
            final @Reference EventAdmin eventAdmin, final @Reference EventPublisher eventPublisher,
            final @Reference VoiceManager voiceManager, final @Reference TranslationProvider i18nProvider,
            final @Reference ConfigurationAdmin configurationAdmin,
            final @Reference AddonInfoRegistry addonInfoRegistry, ComponentContext componentContext,
            Map<String, Object> properties) {
        UcIntegrationServiceContext.initialize(thingRegistry, itemRegistry, itemChannelLinkRegistry, metadataRegistry,
                transformationRegistry, networkAddressService, httpClientFactory, mdnsService, eventAdmin,
                eventPublisher, configurationAdmin, componentContext, voiceManager, i18nProvider);
        config = new IntegrationServiceConfig(properties);
        MappingRegistry.build();
    }

    @Modified
    protected void modified(Map<String, Object> properties) {
        IntegrationServiceConfig modifiedConfig = new IntegrationServiceConfig(properties);

        if (!config.getNamespace().equals(modifiedConfig.getNamespace())) {
            config.setNamespace(modifiedConfig.getNamespace());
            MappingRegistry.build();
        }
        if (!config.getMdnsEnabled().equals(modifiedConfig.getMdnsEnabled())) {
            config.setMdnsEnabled(modifiedConfig.getMdnsEnabled());
            if (config.getMdnsEnabled()) {
                AdvertisementService.start();
            } else {
                AdvertisementService.stop();
            }
        }
        if (!config.getDarkMode().equals(modifiedConfig.getDarkMode())) {
            config.setDarkMode(modifiedConfig.getDarkMode());
        }
        if (!config.getExamplesVisible().equals(modifiedConfig.getExamplesVisible())) {
            config.setExamplesVisible(modifiedConfig.getExamplesVisible());
            Optional<Item> exampleRootItem = Optional.ofNullable(ItemFunctions.getItemById(EXAMPLES_ROOT_NODE));
            if (config.getExamplesVisible()) {
                if (exampleRootItem.isEmpty()) {
                    ExampleModelStructure.buildModelStructure();
                }
            } else {
                if (exampleRootItem.isPresent()) {
                    ExampleModelStructure.deleteModelStructure();
                }
            }
        }
    }

    @Deactivate
    public void deactivate() {
    }

    public static Boolean getDarkMode() {
        return ConfigStore.config.getDarkMode();
    }

    public static Boolean getExamplesVisible() {
        return ConfigStore.config.getExamplesVisible();
    }

    public static Boolean getMdnsEnabled() {
        return ConfigStore.config.getMdnsEnabled();
    }

    public static String getNamespace() {
        return ConfigStore.config.getNamespace();
    }
}
