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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.monitoring.payload.PayloadThing.PayloadThingChannel;

/**
 * Data from item added or updated event
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class PayloadItemAddedUpdated {
    public String type = "";
    public String name = "";
    public String label = "";
    public String category = "";
    public Set<String> tags = new HashSet<>();
    public Set<String> groupNames = new HashSet<>();
    public String groupType = "";
    public List<PayloadThingChannel> channels = new ArrayList<>();
    public @Nullable PayloadItemFunction function;

    public PayloadItemAddedUpdated(String json) {
        PayloadItemAddedUpdated payload = JsonFunctions.fromJson(json, PayloadItemAddedUpdated.class);
        this.type = payload.type;
        this.name = payload.name;
        this.label = payload.label;
        this.category = payload.category;
        this.tags = payload.tags;
        this.groupNames = payload.groupNames;
        this.groupType = payload.groupType;
        this.channels = payload.channels;
        this.function = payload.function;
    }

    public class PayloadItemFunction {
        public String name = "";
        public Set<String> params = new HashSet<>();
    }
}
