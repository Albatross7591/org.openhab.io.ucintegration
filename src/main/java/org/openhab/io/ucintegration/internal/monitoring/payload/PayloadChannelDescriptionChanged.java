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
import java.util.List;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.types.StateDescription;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;

/**
 * Data from channel description change event
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class PayloadChannelDescriptionChanged {
    public String field = "";
    public String channelUID = "";
    public List<String> linkedItemNames;
    // public ChannelDescriptionValue value = new ChannelDescriptionValue(); // what is the content of this?
    public @Nullable StateDescription value;

    public PayloadChannelDescriptionChanged() {
        linkedItemNames = List.of();
    }

    public PayloadChannelDescriptionChanged(String json) {
        PayloadChannelDescriptionChanged channel = JsonFunctions.fromJson(json, PayloadChannelDescriptionChanged.class);
        this.field = channel.field;
        this.channelUID = channel.channelUID;
        this.linkedItemNames = channel.linkedItemNames;
        this.value = channel.value;
    }

    public class ChannelDescriptionValue {
        @Nullable
        Integer minimum;
        @Nullable
        Integer maximum;
        @Nullable
        Integer step;
        @Nullable
        String pattern;
        @Nullable
        List<HashMap<String, String>> options;
    }
}
