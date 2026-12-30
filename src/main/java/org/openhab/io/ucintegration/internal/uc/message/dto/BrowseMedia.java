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
package org.openhab.io.ucintegration.internal.uc.message.dto;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

/**
 * The content of a media container
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class BrowseMedia {
    @SerializedName("entity_id")
    public String entityId = "";

    @SerializedName("media_id")
    public @Nullable String mediaId;

    @SerializedName("media_type")
    public @Nullable String mediaType;

    @SerializedName("stable_ids")
    public @Nullable Boolean stableIds;

    public @Nullable Paging paging;

    public BrowseMedia() {
    }

    public BrowseMedia(String entityId) {
        this.entityId = entityId;
    }

    public BrowseMedia(String entityId, Paging paging) {
        this(entityId);
        this.paging = paging;
    }

    public BrowseMedia(String entityId, String mediaId) {
        this(entityId);
        this.mediaId = mediaId;
    }

    public BrowseMedia(String entityId, String mediaId, Paging paging) {
        this(entityId, mediaId);
        this.paging = paging;
    }

    public BrowseMedia(String entityId, String mediaId, String mediaType) {
        this(entityId, mediaId);
        this.mediaType = mediaType;
    }

    public BrowseMedia(String entityId, String mediaId, String mediaType, Paging paging) {
        this(entityId, mediaId, mediaType);
        this.paging = paging;
    }
}
