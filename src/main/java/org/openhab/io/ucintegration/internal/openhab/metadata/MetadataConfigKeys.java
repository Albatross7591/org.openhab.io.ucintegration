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

/**
 * this enumeration contains all possible config keys used in the metadata
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MetadataConfigKeys {
    TYPE("type"),
    NAME("name"),
    FEATURES("features"),
    SELECTED_OPTIONS("selected_options"),
    DEVICE_CLASS("device_class"),
    COMMAND("command"),
    COMMANDS("commands"),
    COMMAND_PREFIX("command_prefix"),
    HOLD_PRESS("hold_press"),
    HOLD_RELEASE("hold_release"),
    TRESHOLD("treshold"),
    INVERT("invert"),
    OPEN_VALUE("open_value"),
    CLOSE_VALUE("close_value"),
    MIN_VALUE("min_value"),
    MAX_VALUE("max_value"),
    OPTIONS("options"),
    MEDIA_CLASS("media_class"),
    MEDIA_TYPE("media_type"),
    NONE("");

    private final String text;

    private MetadataConfigKeys(final String text) {
        this.text = text;
    }

    public static MetadataConfigKeys parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (MetadataConfigKeys enm : MetadataConfigKeys.values()) {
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
