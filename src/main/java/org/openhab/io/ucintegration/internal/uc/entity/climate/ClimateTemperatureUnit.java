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
package org.openhab.io.ucintegration.internal.uc.entity.climate;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * temperature units
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum ClimateTemperatureUnit {
    CELSIUS,
    FAHRENHEIT;

    private ClimateTemperatureUnit() {
    }

    public static ClimateTemperatureUnit parse(@Nullable final Object text) {
        return Objects.isNull(text) ? CELSIUS : parse(text.toString());
    }

    public static ClimateTemperatureUnit parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return CELSIUS;
        }
        for (ClimateTemperatureUnit enm : ClimateTemperatureUnit.values()) {
            if (text.trim().equalsIgnoreCase(enm.name())) {
                return enm;
            }
        }

        return CELSIUS;
    }
}
