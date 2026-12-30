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
package org.openhab.io.ucintegration.internal.uc.entity.sensor;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.EnumWithDescription;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberDeviceClass;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * sensor device types
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum SensorDeviceClass implements EnumWithDescription {
    CUSTOM("custom", "Custom"),
    AUDIO_LEVEL("audio_level", "Audio Level (db)"),
    BATTERY("battery", "Battery (%)"),
    CURRENT("current", "Current (A)"),
    DURATION("duration", "Duration (s)"),
    ENERGY("energy", "Energy (kWh)"),
    HUMIDITY("humidity", "Humidity (%)"),
    ILLUMINANCE("illuminance", "Illuminance (lx)"),
    POWER("power", "Power (W)"),
    TEMPERATURE("temperature", "Temperature (°C)"),
    VOLTAGE("voltage", "Voltage (V)"),
    BINARY("binary", "Binary sensor"),
    NONE("", "Select devicetype");

    private final String text;
    private final String description;

    private SensorDeviceClass(final String text, final String description) {
        this.text = text;
        this.description = description;
    }

    public static SensorDeviceClass parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (SensorDeviceClass enm : SensorDeviceClass.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }
        return NONE;
    }

    public static SensorDeviceClass parse(@Nullable final NumberDeviceClass device) {
        return Objects.isNull(device) ? NONE : parse(device.name());
    }

    @Override
    public String toString() {
        return text;
    }

    public String toTitleCase() {
        return Utils.toTitleCase(text);
    }

    public String getDescription() {
        return description;
    }
}
