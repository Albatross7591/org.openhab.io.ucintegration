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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.DEFAULT_NAMESPACE_METADATA;

import java.util.Map;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.config.core.Configuration;

/**
 * Class with configuration settings (used in {@link ConfigStore})
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class IntegrationServiceConfig {
    public static final String NAMESPACE = "namespace";
    public static final String EXAMPLES_VISIBLE = "examplesVisible";
    public static final String DARKMODE = "darkMode";
    public static final String MDNS_ENABLED = "mDnsEnabled";

    private String namespace = "";
    private Boolean examplesVisible = false;
    private Boolean mDnsEnabled = false;
    private Boolean darkMode = false;

    public IntegrationServiceConfig() {
        this.namespace = DEFAULT_NAMESPACE_METADATA;
    }

    public IntegrationServiceConfig(Map<String, Object> properties) {
        IntegrationServiceConfig newConfig = new Configuration(properties).as(IntegrationServiceConfig.class);
        this.namespace = newConfig.namespace;
        this.examplesVisible = newConfig.examplesVisible;
        this.mDnsEnabled = newConfig.mDnsEnabled;
        this.darkMode = newConfig.darkMode;
    }

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public Boolean getExamplesVisible() {
        return examplesVisible;
    }

    public void setExamplesVisible(Boolean examplesVisible) {
        this.examplesVisible = examplesVisible;
    }

    public Boolean getMdnsEnabled() {
        return mDnsEnabled;
    }

    public void setMdnsEnabled(Boolean mDnsEnabled) {
        this.mDnsEnabled = mDnsEnabled;
    }

    public Boolean getDarkMode() {
        return darkMode;
    }

    public void setDarkMode(Boolean darkMode) {
        this.darkMode = darkMode;
    }
}
