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

package org.openhab.io.ucintegration.internal.monitoring.payload;

import java.util.HashMap;
import java.util.Map;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;

/**
 * Data from inbox event
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class PayloadInbox {
    public String thingTypeUID = "";
    public String thingUID = "";
    public String representationProperty = "";
    public String label = "";
    public Map<String, String> properties = new HashMap<>();

    public PayloadInbox(String json) {
        PayloadInbox payload = JsonFunctions.fromJson(json, PayloadInbox.class);
        this.thingTypeUID = payload.thingTypeUID;
        this.thingUID = payload.thingUID;
        this.representationProperty = payload.representationProperty;
        this.label = payload.label;
        this.properties = payload.properties;
    }
}
