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
package org.openhab.io.ucintegration.internal.uc.entity.light;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.BRIGHTNESS_FACTOR;

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.library.types.PercentType;

/**
 * command parameters of a light entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class LightCommandParams {
    public static final String HUE = "hue";
    public static final String SATURATION = "saturation";
    public static final String BRIGHTNESS = "brightness";
    public static final String COLOR_TEMPERATURE = "color_temperature";

    private HashMap<String, String> parameters;

    public LightCommandParams(HashMap<String, String> params) {
        parameters = params;
    }

    public Integer getHue() {
        return Integer.valueOf(parameters.getOrDefault(HUE, "0"));
    }

    public Integer getSaturation() {
        return Integer.valueOf(parameters.getOrDefault(SATURATION, "0"));
    }

    public Integer getBrightness() {
        return Integer.valueOf(parameters.getOrDefault(BRIGHTNESS, "0"));
    }

    public Integer getBrightnessPercentage() {
        return Double.valueOf(Integer.valueOf(parameters.getOrDefault(BRIGHTNESS, "0")) * BRIGHTNESS_FACTOR).intValue();
    }

    public PercentType getColorTemperature() {
        return new PercentType(parameters.getOrDefault(COLOR_TEMPERATURE, "0"));
    }

    public Boolean hasHSB() {
        return (parameters.containsKey(HUE) && parameters.containsKey(SATURATION)
                && parameters.containsKey(BRIGHTNESS));
    }

    public Boolean hasHue() {
        return parameters.containsKey(HUE);
    }

    public Boolean hasSaturation() {
        return parameters.containsKey(SATURATION);
    }

    public Boolean hasBrightness() {
        return parameters.containsKey(BRIGHTNESS);
    }

    public Boolean hasColorTemperature() {
        return parameters.containsKey(COLOR_TEMPERATURE);
    }
}
