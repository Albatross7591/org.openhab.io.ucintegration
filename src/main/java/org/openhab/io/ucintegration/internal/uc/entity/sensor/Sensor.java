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

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

import com.google.gson.annotations.SerializedName;

/**
 * sensor entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Sensor extends Entity {
    @SerializedName("device_class")
    public SensorDeviceClass deviceClass = SensorDeviceClass.CUSTOM;
    public @Nullable SensorOptions options;

    public Sensor() {
        entityType = EntityType.SENSOR;
    }

    public Sensor(Item item, SensorDeviceClass deviceClass) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
        if (!deviceClass.equals(SensorDeviceClass.NONE)) {
            this.deviceClass = deviceClass;
        }
    }

    public Sensor(Item item, SensorDeviceClass deviceClass, Map<String, Object> entityConfig) {
        this(item, deviceClass);
        SensorOptions sensorOptions = new SensorOptions();

        Optional<Object> customLabel = Optional.ofNullable(entityConfig.get(SensorOption.CUSTOM_LABEL));
        customLabel.ifPresent(l -> sensorOptions.customLabel = textToLanguageText(l.toString()));

        Optional<Object> customUnit = Optional.ofNullable(entityConfig.get(SensorOption.CUSTOM_UNIT));
        customUnit.ifPresent(u -> sensorOptions.customUnit = textToLanguageText(u.toString()));

        Optional<Object> decimals = Optional.ofNullable(entityConfig.get(SensorOption.DECIMALS));
        decimals.ifPresent(d -> sensorOptions.decimals = Double.valueOf(d.toString()).intValue());

        Optional<Object> minValue = Optional.ofNullable(entityConfig.get(SensorOption.MIN_VALUE));
        minValue.ifPresent(v -> sensorOptions.minValue = Double.valueOf(v.toString()).intValue());

        Optional<Object> maxValue = Optional.ofNullable(entityConfig.get(SensorOption.MAX_VALUE));
        maxValue.ifPresent(v -> sensorOptions.maxValue = Double.valueOf(v.toString()).intValue());

        if (customLabel.isPresent() || customUnit.isPresent() || decimals.isPresent() || minValue.isPresent()
                || maxValue.isPresent()) {
            options = sensorOptions;
        }
    }

    private HashMap<String, String> textToLanguageText(String text) {
        HashMap<String, String> result = new HashMap<>();
        if (text.contains(":") && text.contains(",")) {
            // multiple language text
            for (String languageText : text.split(",")) {
                // if more ':' are used, only use first two sections
                result.putAll(Utils.setLanguageText(languageText.split(":")[0], languageText.split(":")[1]));
            }
        } else if (text.contains(":")) {
            // on language text
            // if more ':' are used, only use first two sections
            result = Utils.setLanguageText(text.split(":")[0], text.split(":")[1]);
        } else {
            // just label, use default language
            result = Utils.setLanguageText(text);
        }
        return result;
    }
}
