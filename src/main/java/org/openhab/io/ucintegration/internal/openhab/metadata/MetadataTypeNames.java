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
package org.openhab.io.ucintegration.internal.openhab.metadata;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * this enumeration contains all types used in the metadata
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MetadataTypeNames {
    BUTTON("button", "button"),
    CLIMATE("climate", "climate"),
    COVER("cover", "cover"),
    IR_EMITTER("iremitter", "ir emitter"),
    LIGHT("light", "light"),
    MEDIAPLAYER("mediaplayer", "mediaplayer"),
    REMOTE("remote", "remote"),
    SELECT("select", "select"),
    SENSOR("sensor", "sensor"),
    SWITCH("switch", "switch"),
    VOICE_ASSISTANT("voiceassistant", "voice assistant"),
    NONE("", "");

    private final String id;
    private final String text;

    private MetadataTypeNames(final String id, final String text) {
        this.id = id;
        this.text = text;
    }

    public static MetadataTypeNames parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (MetadataTypeNames enm : MetadataTypeNames.values()) {
            if (text.replace(" ", "").replace("_", "").equalsIgnoreCase(enm.text.replace(" ", "").replace("_", ""))) {
                return enm;
            }
        }

        return NONE;
    }

    public static MetadataTypeNames parseId(@Nullable final String id) {
        if (Objects.isNull(id) || id.isEmpty()) {
            return NONE;
        }
        for (MetadataTypeNames enm : MetadataTypeNames.values()) {
            if (id.equals(enm.id)) {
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

    public String getId() {
        return id;
    }
}
