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
package org.openhab.io.ucintegration.internal.openhab.item;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * tags used in items
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum ItemTags {
    COLOR_TEMPERATURE("ColorTemperature"),
    CONTROL("Control"),
    LIGHT("Light"),
    SWITCH("Switch"),
    POWER("Power"),
    SOUND_VOLUME("SoundVolume"),
    OPEN_LEVEL("OpenLevel"),
    STATUS("Status"),
    MEASUREMENT("Measurement"),
    SETPOINT("Setpoint"),
    TEMPERATURE("Temperature"),

    // Opening -- cover
    // LowBattery
    // Temperature
    NONE("");

    private final String text;

    private ItemTags(final String text) {
        this.text = text;
    }

    public static ItemTags parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (ItemTags enm : ItemTags.values()) {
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
