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
import org.openhab.io.ucintegration.internal.openhab.media.MediaClasses;
import org.openhab.io.ucintegration.internal.openhab.media.MediaContentTypes;

import com.google.gson.annotations.SerializedName;

/**
 * Media result for media browsing and searching
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MediaMetadata {
    @SerializedName("media_class")
    public @Nullable MediaClasses mediaClass;
    @SerializedName("media_type")
    public @Nullable String mediaType;
    @SerializedName("can_browse")
    public @Nullable Boolean canBrowse;
    @SerializedName("can_play")
    public @Nullable Boolean canPlay;
    @SerializedName("can_search")
    public @Nullable Boolean canSearch;

    public MediaMetadata() {
    }

    public MediaMetadata(MediaClasses mediaClass, @Nullable Boolean canBrowse, @Nullable Boolean canPlay,
            @Nullable Boolean canSearch) {
        this.mediaClass = mediaClass;
        this.canBrowse = canBrowse;
        this.canPlay = canPlay;
        this.canSearch = canSearch;
    }

    public MediaMetadata(String mediaType, @Nullable Boolean canBrowse, @Nullable Boolean canPlay,
            @Nullable Boolean canSearch) {
        this.mediaType = mediaType;
        this.canBrowse = canBrowse;
        this.canPlay = canPlay;
        this.canSearch = canSearch;
    }

    public MediaMetadata(@Nullable MediaClasses mediaClass, @Nullable String mediaType, @Nullable Boolean canBrowse,
            @Nullable Boolean canPlay, @Nullable Boolean canSearch) {
        this.mediaClass = mediaClass;
        this.mediaType = mediaType;
        this.canBrowse = canBrowse;
        this.canPlay = canPlay;
        this.canSearch = canSearch;
    }

    public MediaContentTypes getContentType() {
        return MediaContentTypes.parse(mediaType);
    }
}
