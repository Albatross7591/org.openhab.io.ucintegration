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
package org.openhab.io.ucintegration.internal.uc.entity;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * all attributes used by entities
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum EntityAttributes {
    STATE("state"),
    CURRENT_TEMPERATURE("current_temperature"),
    TARGET_TEMPERATURE("target_temperature"),
    TARGET_TEMPERATURE_HIGH("target_temperature_high"),
    TARGET_TEMPERATURE_LOW("target_temperature_low"),
    FAN_MOD("fan_mod"),
    POSITION("position"),
    TILT_POSITION("tilt_position"),
    HUE("hue"),
    SATURATION("saturation"),
    BRIGHTNESS("brightness"),
    COLOR_TEMPERATURE("color_temperature"),
    VOLUME("volume"),
    MUTED("muted"),
    MEDIA_DURATION("media_duration"),
    MEDIA_POSITION("media_position"),
    MEDIA_POSITION_UPDATED_AT("media_position_updated_at"),
    MEDIA_ID("media_id"),
    MEDIA_TYPE("media_type"),
    MEDIA_IMAGE_URL("media_image_url"),
    // MEDIA_IMAGE_URL_SMALL("media_image_url_small"), // not using
    // MEDIA_IMAGE_URL_MEDIUM("media_image_url_medium"), // not using
    // MEDIA_IMAGE_URL_LARGE("media_image_url_large"), // not using
    MEDIA_TITLE("media_title"),
    MEDIA_ARTIST("media_artist"),
    MEDIA_ALBUM("media_album"),
    MEDIA_PLAYLIST("media_playlist"),
    REPEAT("repeat"),
    SHUFFLE("shuffle"),
    SOURCE("source"),
    SOURCE_LIST("source_list"),
    SOUND_MODE("sound_mode"),
    SOUND_MODE_LIST("sound_mode_list"),
    PLAY_MEDIA_ACTION("play_media_action"),
    SEARCH_MEDIA_CLASSES("search_media_classes"),
    SEARCH_MEDIA_FILTERS("search_media_filters"),
    VALUE("value"),
    UNIT("unit"),
    CURRENT_OPTION("current_option"),
    OPTIONS("options"),
    NONE("");

    private final String text;

    private EntityAttributes(final String text) {
        this.text = text;
    }

    public static EntityAttributes parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (EntityAttributes enm : EntityAttributes.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }

        return NONE;
    }

    @Override
    public String toString() {
        return text;
    }
}
