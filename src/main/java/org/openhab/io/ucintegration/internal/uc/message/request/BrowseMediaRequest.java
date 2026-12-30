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
package org.openhab.io.ucintegration.internal.uc.message.request;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.dto.BrowseMedia;

import com.google.gson.annotations.SerializedName;

/**
 * Browse media containers of a media_player entity.
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class BrowseMediaRequest extends RequestBase {
    public BrowseMediaRequest() {
        msg = RequestMessage.BROWSE_MEDIA;
    }

    public BrowseMediaRequest(String messageJson) {
        super(messageJson);
        final BrowseMediaRequest message = JsonFunctions.fromJson(messageJson, BrowseMediaRequest.class);
        this.msgData = message.msgData;
    }

    @SerializedName("msg_data")
    public BrowseMedia msgData = new BrowseMedia();
}
