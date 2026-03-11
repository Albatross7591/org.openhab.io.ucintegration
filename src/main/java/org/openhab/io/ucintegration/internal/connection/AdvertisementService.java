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
package org.openhab.io.ucintegration.internal.connection;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.MDNS_PROPERTY_DEVELOPER;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.MDNS_PROPERTY_NAME;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.MDNS_PROPERTY_VERSION;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.MDNS_PROPERTY_WS_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.MDNS_SERVICE_NAME;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.MDNS_SERVICE_PROTOCOL;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.MDNS_SERVICE_TYPE;

import java.util.Hashtable;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.io.transport.mdns.MDNSService;
import org.openhab.core.io.transport.mdns.ServiceDescription;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@link AdvertisementService} is responsible for advertising mDNS.
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class AdvertisementService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AdvertisementService.class);

    @Reference
    private static final MDNSService MDNS_SERVICE = UcIntegrationServiceContext.getMDNSService();

    private static @Nullable ServiceDescription serviceDescription;

    public static void start() {
        if (Objects.isNull(MDNS_SERVICE)) {
            return;
        }
        String wsUrl = MDNS_SERVICE_PROTOCOL + UcIntegrationServiceContext.getOpenhabAddress() + MDNS_PROPERTY_WS_PATH;

        Hashtable<String, String> properties = new Hashtable<String, String>();
        properties.put("ws_path", MDNS_PROPERTY_WS_PATH);
        properties.put("ws_url", wsUrl);
        properties.put("name", MDNS_PROPERTY_NAME);
        properties.put("ver", MDNS_PROPERTY_VERSION);
        properties.put("developer", MDNS_PROPERTY_DEVELOPER);

        serviceDescription = new ServiceDescription(MDNS_SERVICE_TYPE, MDNS_SERVICE_NAME,
                UcIntegrationServiceContext.getOpenhabPort(), properties);
        MDNS_SERVICE.registerService(serviceDescription);

        LOGGER.info("UC integration mdns service started: {}", wsUrl);
    }

    public static void stop() {
        if (Objects.nonNull(MDNS_SERVICE) && Objects.nonNull(serviceDescription)) {
            MDNS_SERVICE.unregisterService(serviceDescription);
            LOGGER.info("UC integration mdns service stopped");
        }
    }
}
