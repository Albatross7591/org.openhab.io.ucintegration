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

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.openhab.media.MediaSearcher;
import org.openhab.io.ucintegration.internal.uc.message.dto.MediaItem;
import org.openhab.io.ucintegration.internal.uc.message.dto.Paging;
import org.openhab.io.ucintegration.internal.uc.message.request.SearchMediaRequest;

import com.google.gson.annotations.SerializedName;

/**
 * Media search result
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SearchMediaResponse extends ResponseBase {
    @SerializedName("msg_data")
    public SearchMediaResult msgData = new SearchMediaResult();

    public SearchMediaResponse() {
        msg = ResponseMessage.MEDIA_SEARCH;
    }

    public SearchMediaResponse(SearchMediaRequest request) {
        this();
        reqId = request.id;
        msgData.pagination = Objects.requireNonNullElse(request.msgData.paging, new Paging());
        msgData.media = msgData.pagination.getListForSpecifiedPage(MediaSearcher.getSearchResult(request.msgData));
    }

    public class SearchMediaResult {
        List<MediaItem> media = new ArrayList<>();
        Paging pagination = new Paging();
    }
}
