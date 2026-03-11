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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;

/**
 * Data from channel link added or removed event
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class PayloadChannelLinkAddedRemoved {
    public String channelUID = "";
    public String itemName = "";
    public @Nullable Object configuration; // what is the content of this?

    public PayloadChannelLinkAddedRemoved() {
    }

    public PayloadChannelLinkAddedRemoved(String json) {
        PayloadChannelLinkAddedRemoved channel = JsonFunctions.fromJson(json, PayloadChannelLinkAddedRemoved.class);
        this.channelUID = channel.channelUID;
        this.itemName = channel.itemName;
        this.configuration = channel.configuration;
    }
}
