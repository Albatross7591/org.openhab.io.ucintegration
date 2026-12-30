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
import org.openhab.io.ucintegration.internal.uc.entity.EnumWithDescription;

/**
 * represents how a media item should be presented and organized in the media browser hierarchy
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MediaClasses implements EnumWithDescription {
    ALBUM("album", "album", "Album"),
    APP("app", "question", "App"),
    ARTIST("artist", "user-music", "Artist"),
    CHANNEL("channel", "question", "Channel"),
    COMPOSER("composer", "person", "Composer"),
    DIRECTORY("directory", "folders", "Directory"),
    EPISODE("episode", "question", "Episode"),
    GAME("game", "gamepad-modern", "Game"),
    GENRE("genre", "question", "Genre"),
    IMAGE("image", "image", "Image"),
    MOVIE("movie", "film", "Movie"),
    MUSIC("music", "music", "Music"),
    PLAYLIST("playlist", "list-music", "Playlist"),
    RADIO("radio", "radio", "Radio"),
    PODCAST("podcast", "question", "Podcast"),
    SEASON("season", "question", "Season"),
    TRACK("track", "music-note", "Track"),
    TV_SHOW("tv_show", "tv-retro", "TV Show"),
    URL("url", "question", "Website"),
    VIDEO("video", "video", "Video"),
    GENERIC_MEDIA("generic media", "photo-film-music", "Generic media");

    private final String text;
    private final String ucIcon;
    private final String description;

    private MediaClasses(final String text, final String ucIcon, final String description) {
        this.text = text;
        this.ucIcon = ucIcon;
        this.description = description;
    }

    public static MediaClasses parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return GENERIC_MEDIA;
        }
        for (MediaClasses enm : MediaClasses.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }
        return GENERIC_MEDIA;
    }

    @Override
    public String toString() {
        return text;
    }

    public String getUcIcon() {
        return String.format("icon://uc:%s", ucIcon);
    }

    public String getDescription() {
        return description;
    }
}
