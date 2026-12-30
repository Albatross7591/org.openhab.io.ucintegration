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

import java.util.EnumSet;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.openhab.media.MediaClasses;

import com.google.gson.annotations.SerializedName;

/**
 * Media search filter
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SearchMediaFilter {
    @SerializedName("media_classes")
    public @Nullable EnumSet<MediaClasses> mediaClasses;

    public @Nullable String artist;
    public @Nullable String album;

    public SearchMediaFilter() {
    }

    public SearchMediaFilter(EnumSet<MediaClasses> mediaClasses) {
        this.mediaClasses = mediaClasses;
    }

    public SearchMediaFilter(String artist) {
        this.artist = artist;
    }

    public SearchMediaFilter(String artist, String album) {
        this(artist);
        this.album = album;
    }

    public SearchMediaFilter(EnumSet<MediaClasses> mediaClasses, String artist, String album) {
        this(artist, album);
        this.mediaClasses = mediaClasses;
    }
}
