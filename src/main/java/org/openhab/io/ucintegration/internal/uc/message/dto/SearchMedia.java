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
import java.util.Objects;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.openhab.media.MediaClasses;

import com.google.gson.annotations.SerializedName;

/**
 * The content of a media container
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SearchMedia {
    @SerializedName("entity_id")
    public String entityId = "";

    public String query = "";

    @SerializedName("media_id")
    public @Nullable String mediaId;

    @SerializedName("media_type")
    public @Nullable String mediaType;

    @SerializedName("stable_ids")
    public @Nullable Boolean stableIds;

    public @Nullable SearchMediaFilter filter;

    public @Nullable Paging paging;

    public SearchMedia() {
    }

    public SearchMedia(String entityId, String query) {
        this.entityId = entityId;
        this.query = query;
    }

    public SearchMedia(String entityId, String query, SearchMediaFilter filter) {
        this(entityId, query);
        this.filter = filter;
    }

    public SearchMedia(String entityId, String query, Paging paging) {
        this(entityId, query);
        this.paging = paging;
    }

    public SearchMedia(String entityId, String query, SearchMediaFilter filter, Paging paging) {
        this(entityId, query, filter);
        this.paging = paging;
    }

    public SearchMedia(String entityId, String query, String mediaId) {
        this(entityId, query);
        this.mediaId = mediaId;
    }

    public SearchMedia(String entityId, String query, String mediaId, Paging paging) {
        this(entityId, query, mediaId);
        this.paging = paging;
    }

    public SearchMedia(String entityId, String query, String mediaId, SearchMediaFilter filter) {
        this(entityId, query, mediaId);
        this.filter = filter;
    }

    public SearchMedia(String entityId, String query, String mediaId, SearchMediaFilter filter, Paging paging) {
        this(entityId, query, mediaId, filter);
        this.paging = paging;
    }

    public SearchMedia(String entityId, String query, String mediaId, String mediaType) {
        this(entityId, query, mediaId);
        this.mediaType = mediaType;
    }

    public SearchMedia(String entityId, String query, String mediaId, String mediaType, Paging paging) {
        this(entityId, query, mediaId, mediaType);
        this.paging = paging;
    }

    public SearchMedia(String entityId, String query, String mediaId, String mediaType, SearchMediaFilter filter) {
        this(entityId, query, mediaId, mediaType);
        this.filter = filter;
    }

    public SearchMedia(String entityId, String query, String mediaId, String mediaType, SearchMediaFilter filter,
            Paging paging) {
        this(entityId, query, mediaId, mediaType, filter);
        this.paging = paging;
    }

    public Boolean hasAlbumFilter() {
        return Optional.ofNullable(filter).isPresent() && !Optional.ofNullable(filter.album).orElse("").isEmpty();
    }

    public Boolean hasArtistFilter() {
        return Optional.ofNullable(filter).isPresent() && !Optional.ofNullable(filter.artist).orElse("").isEmpty();
    }

    public Boolean hasMediaClassFilter() {
        return Optional.ofNullable(filter).isPresent() && Optional.ofNullable(filter.mediaClasses).isPresent()
                && !Optional.ofNullable(filter.mediaClasses).get().isEmpty();
    }

    public Boolean hasMediaTypeFilter() {
        return Optional.ofNullable(mediaType).isPresent() && !Optional.ofNullable(mediaType).orElse("").isEmpty();
    }

    public String getAlbumFilter() {
        if (Objects.isNull(filter)) {
            return "";
        }
        return Objects.requireNonNullElse(filter.album, "");
    }

    public String getArtistFilter() {
        if (Objects.isNull(filter)) {
            return "";
        }
        return Objects.requireNonNullElse(filter.artist, "");
    }

    public EnumSet<MediaClasses> getMediaClassFilter() {
        if (Objects.isNull(filter)) {
            return EnumSet.noneOf(MediaClasses.class);
        }
        return Objects.requireNonNullElse(filter.mediaClasses, EnumSet.noneOf(MediaClasses.class));
    }

    public String getMediaTypeFilter() {
        return Objects.requireNonNullElse(mediaType, "");
    }
}
