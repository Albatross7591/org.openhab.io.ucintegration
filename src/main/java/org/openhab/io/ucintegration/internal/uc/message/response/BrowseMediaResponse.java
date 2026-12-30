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
package org.openhab.io.ucintegration.internal.uc.message.response;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.openhab.media.MediaBrowser;
import org.openhab.io.ucintegration.internal.uc.message.dto.BrowseMediaResult;
import org.openhab.io.ucintegration.internal.uc.message.request.BrowseMediaRequest;

import com.google.gson.annotations.SerializedName;

/**
 * Media browse result
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class BrowseMediaResponse extends ResponseBase {
    @SerializedName("msg_data")
    public BrowseMediaResult msgData = new BrowseMediaResult();

    public BrowseMediaResponse() {
        msg = ResponseMessage.MEDIA_BROWSE;
    }

    public BrowseMediaResponse(BrowseMediaRequest request) {
        this();
        reqId = request.id;
        msgData = MediaBrowser.getBrowseResult(request.msgData);
    }
}
