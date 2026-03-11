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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;

/**
 * Data from thing event
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class PayloadThing {
    public String thingTypeUID = "";
    public String uid = "";
    public Map<String, String> properties = new HashMap<>();
    public Map<String, String> configuration = new HashMap<>();
    public String bridgeUID = "";
    public String label = "";
    public List<PayloadThingChannel> channels = new ArrayList<>();

    public PayloadThing(String json) {
        PayloadThing payload = JsonFunctions.fromJson(json, PayloadThing.class);
        this.thingTypeUID = payload.thingTypeUID;
        this.uid = payload.uid;
        this.properties = payload.properties;
        this.configuration = payload.configuration;
        this.bridgeUID = payload.bridgeUID;
        this.label = payload.label;
        this.channels = payload.channels;
    }

    public class PayloadThingChannel {
        public String uid = "";
        public String id = "";
        public String channelTypeUID = "";
        public String itemType = "";
        public String kind = "";
        public String label = "";
        public String description = "";
        public Set<String> defaultTags = new HashSet<String>();
        public Map<String, String> properties = new HashMap<>();
        public Map<String, String> configuration = new HashMap<>();
        public String autoUpdatePolicy = "";
    }
}
