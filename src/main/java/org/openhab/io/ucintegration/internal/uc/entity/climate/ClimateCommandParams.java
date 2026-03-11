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

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * command parameters of a climate entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class ClimateCommandParams {
    public static final String HVAC_MODE = "hvac_mode";
    public static final String TEMPERATURE = "temperature";
    public static final String TEMPERATURE_LOW = "temperature_low";
    public static final String TEMPERATURE_HIGH = "temperature_high";
    public static final String FAN_MOD = "fan_mod";

    private HashMap<String, String> parameters;

    public ClimateCommandParams(HashMap<String, String> params) {
        parameters = params;
    }

    public String getHvacMode() {
        return parameters.getOrDefault(HVAC_MODE, "");
    }

    public Float getTemperature() {
        return Float.valueOf(parameters.getOrDefault(TEMPERATURE, "0"));
    }

    public Float getTemperatureLow() {
        return Float.valueOf(parameters.getOrDefault(TEMPERATURE_LOW, "0"));
    }

    public Float getTemperatureHigh() {
        return Float.valueOf(parameters.getOrDefault(TEMPERATURE_HIGH, "100"));
    }

    public String getFanMode() {
        return parameters.getOrDefault(FAN_MOD, "");
    }

    public Boolean hasHvacMode() {
        return parameters.containsKey(HVAC_MODE);
    }

    public Boolean hasTemperature() {
        return parameters.containsKey(TEMPERATURE);
    }

    public Boolean hasTemperatureLow() {
        return parameters.containsKey(TEMPERATURE_LOW);
    }

    public Boolean hasTemperatureHigh() {
        return parameters.containsKey(TEMPERATURE_HIGH);
    }

    public Boolean hasFanMode() {
        return parameters.containsKey(FAN_MOD);
    }
}
