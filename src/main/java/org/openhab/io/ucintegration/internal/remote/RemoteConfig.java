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
package org.openhab.io.ucintegration.internal.remote;

import java.util.Map;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.thing.Thing;

/**
 * Class with UC remote config settings
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class RemoteConfig {
    public String hostname = "";
    public String macAddress = "";
    public String apikey = "";

    public RemoteConfig() {
    }

    public RemoteConfig(Thing thing) {
        final Map<String, Object> configProperties = thing.getConfiguration().getProperties();
        hostname = configProperties.getOrDefault("hostname", "").toString();
        apikey = configProperties.getOrDefault("apikey", "").toString();

        final Map<String, String> properties = thing.getProperties();
        macAddress = properties.getOrDefault("macAddress", "");
    }
}
