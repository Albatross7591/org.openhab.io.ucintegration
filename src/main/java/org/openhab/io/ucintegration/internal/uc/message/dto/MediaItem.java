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

import java.util.List;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.openhab.media.MediaClasses;
import org.openhab.io.ucintegration.internal.openhab.media.MediaContentTypes;
import org.openhab.io.ucintegration.internal.openhab.media.MediaLibraryItem;

import com.google.gson.annotations.SerializedName;

/**
 * Media result for media browsing and searching
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MediaItem extends MediaMetadata {
    @SerializedName("media_id")
    public String mediaId = "";
    public String title = "";
    public @Nullable String subtitle;
    public @Nullable String artist;
    public @Nullable String album;
    public @Nullable String thumbnail;
    public @Nullable Integer duration;
    public @Nullable List<MediaItem> items;

    public MediaItem() {
    }

    public MediaItem(String mediaId, String title) {
        this.mediaId = mediaId;
        this.title = title;
    }

    public MediaItem(String mediaId, String title, MediaMetadata mediaMetadata) {
        this.mediaId = mediaId;
        this.title = title;
        this.mediaClass = mediaMetadata.mediaClass;
        this.mediaType = mediaMetadata.mediaType;
        this.canBrowse = mediaMetadata.canBrowse;
        this.canPlay = mediaMetadata.canPlay;
        this.canSearch = mediaMetadata.canSearch;
        if (Objects.nonNull(mediaMetadata.mediaClass)) {
            this.thumbnail = mediaMetadata.mediaClass.getUcIcon();
        }
    }

    public MediaItem(MediaLibraryItem mediaLibraryItem, String title, MediaMetadata mediaMetadata) {
        this(mediaLibraryItem.toJson(), title, mediaMetadata);
    }

    public MediaItem(String mediaId, String title, String subtitle, MediaMetadata mediaMetadata) {
        this(mediaId, title, mediaMetadata);
        this.subtitle = subtitle;
    }

    public MediaItem(String mediaId, String title, MediaClasses mediaClass, Boolean canBrowse) {
        this(mediaId, title);
        this.mediaClass = mediaClass;
        this.canBrowse = canBrowse;
        this.thumbnail = mediaClass.getUcIcon();
    }

    public MediaItem(String mediaId, String title, MediaClasses mediaClass, String mediaType) {
        this(mediaId, title);
        this.mediaClass = mediaClass;
        this.mediaType = mediaType;
        this.thumbnail = MediaClasses.MUSIC.getUcIcon();// mediaClass.getUcIcon();
    }

    public MediaItem(@Nullable String artist, @Nullable String album, @Nullable MediaClasses mediaClass,
            @Nullable String mediaType, @Nullable Boolean canBrowse, @Nullable Boolean canPlay,
            @Nullable Boolean canSearch) {
        this.artist = artist;
        this.album = album;
        this.mediaClass = mediaClass;
        this.mediaType = mediaType;
        this.canBrowse = canBrowse;
        this.canPlay = canPlay;
        this.canSearch = canSearch;
        if (Objects.nonNull(mediaClass)) {
            this.thumbnail = mediaClass.getUcIcon();
        }
    }

    public static MediaItem createFolderResult(String mediaId, String title) {
        return new MediaItem(mediaId, title, MediaClasses.DIRECTORY, true);
    }

    public static MediaItem createImageResult(String mediaId, String title) {
        return new MediaItem(mediaId, title, MediaClasses.IMAGE, MediaContentTypes.IMAGE.toString());
    }

    public static MediaItem createImageResult(MediaLibraryItem mediaLibraryItem, String title) {
        return new MediaItem(mediaLibraryItem.toJson(), title, MediaClasses.IMAGE, MediaContentTypes.IMAGE.toString());
    }

    public static MediaItem createMusicResult(String mediaId, String album, String artist, String title,
            @Nullable Integer duration) {
        MediaItem result = new MediaItem(mediaId, title);
        result.album = album;
        result.artist = artist;
        result.mediaClass = MediaClasses.MUSIC;
        result.canPlay = true;
        result.duration = duration;
        return result;
    }

    public static MediaItem createMusicResult(MediaLibraryItem mediaLibraryItem, String album, String artist,
            String title, @Nullable Integer duration) {
        return createMusicResult(mediaLibraryItem.toJson(), album, artist, title, duration);
    }

    public static MediaItem createRootResult(String mediaId, String title) {
        MediaItem root = new MediaItem(mediaId, title);
        root.canBrowse = true;
        root.canPlay = true;
        root.canSearch = true;
        root.mediaClass = MediaClasses.MUSIC;
        root.mediaType = MediaContentTypes.MUSIC.toString();
        root.thumbnail = MediaClasses.MUSIC.getUcIcon();// mediaClass.getUcIcon();
        return root;
    }
}
