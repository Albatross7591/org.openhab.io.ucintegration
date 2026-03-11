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

//import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.DEFAULT_NAMESPACE_METADATA;

import java.io.IOException;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.component.annotations.Reference;

/**
 * This class saves changes to the configuration (not done via the service setting page)
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class SaveConfig {

    @Reference
    private static @NonNullByDefault({}) ConfigurationAdmin configurationAdmin = UcIntegrationServiceContext
            .getConfigurationAdmin();

    public static void completeConfig(IntegrationServiceConfig config) {
        try {
            Configuration configuration = configurationAdmin.getConfiguration(UcIntegrationServiceConstants.CONFIG_PID,
                    null);
            Dictionary<String, Object> dictionary = configuration.getProperties();
            if (Objects.isNull(dictionary)) {
                dictionary = new Hashtable<>();
            }
            dictionary.put(IntegrationServiceConfig.NAMESPACE, config.getNamespace());
            dictionary.put(IntegrationServiceConfig.EXAMPLES_VISIBLE, config.getExamplesVisible());
            dictionary.put(IntegrationServiceConfig.EXAMPLES_VISIBLE, config.getExamplesVisible());
            dictionary.put(IntegrationServiceConfig.DARKMODE, config.getDarkMode());
            configuration.update(dictionary);
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void setExamplesVisible(Boolean examplesVisible) {
        try {
            Configuration configuration = configurationAdmin.getConfiguration(UcIntegrationServiceConstants.CONFIG_PID,
                    null);
            Dictionary<String, Object> dictionary = configuration.getProperties();
            if (Objects.isNull(dictionary)) {
                dictionary = new Hashtable<>();
            }
            dictionary.put(IntegrationServiceConfig.EXAMPLES_VISIBLE, examplesVisible);
            configuration.update(dictionary);
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void setDarkMode(Boolean darkMode) {
        try {
            Configuration configuration = configurationAdmin.getConfiguration(UcIntegrationServiceConstants.CONFIG_PID,
                    null);
            Dictionary<String, Object> dictionary = configuration.getProperties();
            if (Objects.isNull(dictionary)) {
                dictionary = new Hashtable<>();
            }
            dictionary.put(IntegrationServiceConfig.DARKMODE, darkMode);
            configuration.update(dictionary);
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
