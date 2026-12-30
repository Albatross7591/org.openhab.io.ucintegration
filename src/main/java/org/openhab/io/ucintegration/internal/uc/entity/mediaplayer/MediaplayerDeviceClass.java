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
package org.openhab.io.ucintegration.internal.uc.entity.mediaplayer;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.EnumWithDescription;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * media device types
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MediaplayerDeviceClass implements EnumWithDescription {
    RECEIVER("receiver", "Audio-video receiver"),
    SET_TOP_BOX("set_top_box", "Set-top box"),
    SPEAKER("speaker", "Speaker"),
    STREAMING_BOX("streaming_box", "Device for media streaming"),
    TV("tv", "TV"),
    NONE("", "Select devicetype");

    private final String text;
    private final String description;

    private MediaplayerDeviceClass(final String text, final String description) {
        this.text = text;
        this.description = description;
    }

    public static MediaplayerDeviceClass parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (MediaplayerDeviceClass enm : MediaplayerDeviceClass.values()) {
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

    public String toTitleCase() {
        return Utils.toTitleCase(text.replace("_", " "));
    }

    public String getDescription() {
        return description;
    }
}
