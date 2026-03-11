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
package org.openhab.io.ucintegration.internal.mapping;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.BRIGHTNESS_FACTOR;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.BRIGHTNESS_MAX;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.BRIGHTNESS_MIN;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.HUE_MAX;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.HUE_MIN;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.KELVIN_TEMPERATURE_MAX;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.KELVIN_TEMPERATURE_MIN;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.SATURATION_FACTOR;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.SATURATION_MAX;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.SATURATION_MIN;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.library.types.DecimalType;
import org.openhab.core.library.types.HSBType;
import org.openhab.core.library.types.PercentType;
import org.openhab.core.types.State;
import org.openhab.core.util.ColorUtil;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightCommandParams;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightConfig;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * Class for handling color data exchange between openHAB items and UC entities
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MappingColor {

    private Integer hue = 0;
    private Integer saturation = 0;
    private Integer brightness = 0;
    private Double kelvinTemperartureMin = KELVIN_TEMPERATURE_MIN;
    private Double kelvinTemperartureMax = KELVIN_TEMPERATURE_MAX;

    public MappingColor(State state) {
        this(Objects.requireNonNullElse(state.as(HSBType.class), new HSBType()));
    }

    public MappingColor(HSBType hsb) {
        setHSB(hsb);
    }

    public MappingColor(@Nullable Double kelvin) {
        this(Objects.requireNonNullElse(kelvin, KELVIN_TEMPERATURE_MIN), BRIGHTNESS_MAX);
    }

    public MappingColor(Double kelvin, Integer brightness) {
        setKelvin(kelvin);
        setBrightness(brightness);
    }

    public MappingColor(@Nullable PercentType kelvin) {
        this(Objects.requireNonNullElse(kelvin, PercentType.ZERO), PercentType.HUNDRED);
    }

    public MappingColor(@Nullable PercentType kelvin, LightConfig config) {
        this(Objects.requireNonNullElse(kelvin, PercentType.ZERO), PercentType.HUNDRED, config);
    }

    public MappingColor(PercentType kelvin, PercentType brightness) {
        this(kelvin, brightness, new LightConfig());
    }

    public MappingColor(PercentType kelvin, PercentType brightness, LightConfig config) {
        kelvinTemperartureMin = config.colorTemperatureMin;
        kelvinTemperartureMax = config.colorTemperatureMax;
        setKelvin(kelvinPercentageToAbsolute(kelvin));
        setBrightness(brightness);
    }

    public void setColor(LightCommandParams params) {
        if (params.hasHSB()) {
            setHue(params.getHue());
            setSaturation(params.getSaturation());
            setBrightness(params.getBrightness());
        } else {
            if (params.hasHue()) {
                setHue(params.getHue());
            }
            if (params.hasSaturation()) {
                setSaturation(params.getSaturation());
            }
            if (params.hasBrightness()) {
                setBrightness(params.getBrightness());
            }
            if (params.hasColorTemperature() && !params.hasHue() & !params.hasSaturation()) {
                setKelvin(params.getColorTemperature());
            }
        }
    }

    public DecimalType getHue() {
        return new DecimalType(hue);
    }

    public Integer getHueValue() {
        return hue;
    }

    public PercentType getSaturation() {
        return new PercentType(Double.valueOf(Math.ceil(saturation * SATURATION_FACTOR)).intValue());
    }

    public Integer getSaturationValue() {
        return saturation;
    }

    public PercentType getBrightness() {
        return new PercentType((int) Math.ceil(brightness * BRIGHTNESS_FACTOR));
    }

    public Integer getBrightnessValue() {
        return brightness;
    }

    public Double getKelvinAbsolute() {
        double[] xyY = new double[3];
        xyY = ColorUtil.hsbToXY(getHSB());
        double[] xy = new double[2];
        xy[0] = xyY[0];
        xy[1] = xyY[1];
        return Double.valueOf(ColorUtil.xyToKelvin(xy));
    }

    public PercentType getKelvinPercentage() {
        // KELVIN_TEMPERATURE_MAX (default 6500K) -> 0%
        // KELVIN_TEMPERATURE_MIN (default 2000K) -> 100%
        // when using ColorItem, Color Temperature is not complete accurate
        return new PercentType(
                (int) (PercentType.HUNDRED.doubleValue()
                        - Math.ceil(PercentType.HUNDRED.doubleValue()
                                * (Utils.inRange(getKelvinAbsolute(), KELVIN_TEMPERATURE_MIN, KELVIN_TEMPERATURE_MAX)
                                        - KELVIN_TEMPERATURE_MIN)
                                / (KELVIN_TEMPERATURE_MAX - KELVIN_TEMPERATURE_MIN))));
    }

    public HSBType getHSB() {
        return new HSBType(getHue(), getSaturation(), getBrightness());
    }

    public void setHue(HSBType hsb) {
        setHue(hsb.getHue());
    }

    public void setHue(DecimalType hue) {
        setHue(hue.intValue());
    }

    public void setHue(int hue) {
        setHue(Integer.valueOf(hue));
    }

    public void setHue(Integer hue) {
        this.hue = Utils.inRange(hue, HUE_MIN, HUE_MAX);
    }

    public void setHue(@Nullable Object hue) {
        if (Objects.nonNull(hue)) {
            setHue(Integer.valueOf(hue.toString()));
        }
    }

    public void setSaturation(HSBType hsb) {
        setSaturation(hsb.getSaturation());
    }

    public void setSaturation(Integer saturation) {
        this.saturation = Utils.inRange(saturation, SATURATION_MIN, SATURATION_MAX);
    }

    public void setSaturation(int saturation) {
        setSaturation(Integer.valueOf(saturation));
    }

    public void setSaturation(@Nullable Object saturation) {
        if (Objects.nonNull(saturation)) {
            setSaturation(Integer.valueOf(saturation.toString()));
        }
    }

    public void setSaturation(PercentType saturation) {
        setSaturation((int) Math.round(saturation.intValue() / SATURATION_FACTOR));
    }

    public void setBrightness(HSBType hsb) {
        setBrightness(hsb.getBrightness());
    }

    public void setBrightness(int brightness) {
        setBrightness(Integer.valueOf(brightness));
    }

    public void setBrightness(Integer brightness) {
        this.brightness = Utils.inRange(brightness, BRIGHTNESS_MIN, BRIGHTNESS_MAX);
    }

    public void setBrightness(@Nullable Object brightness) {
        if (Objects.nonNull(brightness)) {
            setBrightness(Integer.valueOf(brightness.toString()));
        }
    }

    public void setBrightness(PercentType brightness) {
        setBrightness((int) Math.round(brightness.intValue() / BRIGHTNESS_FACTOR));
    }

    public void setKelvin(@Nullable Object kelvin) {
        if (Objects.nonNull(kelvin)) {
            setKelvin(new PercentType(Integer.valueOf(kelvin.toString())));
        }
    }

    public void setKelvin(PercentType kelvin) {
        setKelvin(kelvinPercentageToAbsolute(kelvin));
    }

    public void setKelvin(Double kelvin) {
        kelvin = Utils.inRange(kelvin, kelvinTemperartureMin, kelvinTemperartureMax);
        final HSBType hsb = ColorUtil.xyToHsb(ColorUtil.kelvinToXY(kelvin));
        setHue(hsb);
        setSaturation(hsb);
    }

    private void setHSB(HSBType hsb) {
        setHue(hsb);
        setSaturation(hsb);
        setBrightness(hsb);
    }

    private Double kelvinPercentageToAbsolute(PercentType kelvin) {
        // 0% -> kelvinTemperartureMax (default 6500K)
        // 100% -> kelvinTemperartureMin (default 2000K)
        return kelvinTemperartureMin + ((kelvinTemperartureMax - kelvinTemperartureMin)
                / PercentType.HUNDRED.doubleValue() * (PercentType.HUNDRED.intValue() - Utils.inRange(kelvin.intValue(),
                        PercentType.ZERO.intValue(), PercentType.HUNDRED.intValue())));
    }
}
