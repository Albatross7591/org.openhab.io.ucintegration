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
package org.openhab.io.ucintegration.internal.openhab.media;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * represents the type of the media content
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MediaContentTypes {
    ALBUM("album"),
    APP("app"),
    APPS("apps"),
    ARTIST("artist"),
    CHANNEL("channel"),
    CHANNELS("channels"),
    COMPOSER("composer"),
    EPISODE("episode"),
    GAME("game"),
    GENRE("genre"),
    IMAGE("image"),
    MOVIE("movie"),
    MUSIC("music"),
    PLAYLIST("playlist"),
    PODCAST("podcast"),
    RADIO("radio"),
    SEASON("season"),
    TRACK("track"),
    TV_SHOW("tv_show"),
    URL("url"),
    VIDEO("video"),
    UNKNOWN_MEDIA("unknown media");

    private final String text;

    private MediaContentTypes(final String text) {
        this.text = text;
    }

    public static MediaContentTypes parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return UNKNOWN_MEDIA;
        }
        for (MediaContentTypes enm : MediaContentTypes.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }
        return UNKNOWN_MEDIA;
    }

    @Override
    public String toString() {
        return text;
    }
}
