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
package org.openhab.io.ucintegration.internal.uc.entity.number;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

import com.google.gson.annotations.SerializedName;

/**
 * number entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Number extends Entity {
    @SerializedName("device_class")
    public NumberDeviceClass deviceClass = NumberDeviceClass.CUSTOM;
    public @Nullable NumberOptions options;

    public Number() {
        entityType = EntityType.NUMBER;
    }

    public Number(MappingBase mappingBase) {
        this(mappingBase.mappedItem().getItem(), mappingBase.mappedMetadata().getEntityConfiguration());
        setDeviceClass(NumberDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
    }

    private Number(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
    }

    public Number(Item item, NumberDeviceClass deviceClass) {
        this(item);
        setDeviceClass(deviceClass);
    }

    public Number(Item item, NumberOptions options) {
        this(item);
        this.options = options;
    }

    public Number(Item item, NumberDeviceClass deviceClass, NumberOptions options) {
        this(item, options);
        setDeviceClass(deviceClass);
    }

    public Number(Item item, Map<String, Object> entityConfig) {
        this(item);
        NumberOptions numberOptions = new NumberOptions();

        final Optional<Object> min = Optional.ofNullable(entityConfig.get(NumberOption.MIN));
        min.ifPresent(v -> numberOptions.min = (!v.equals("null") ? Double.valueOf(v.toString()).intValue() : null));

        final Optional<Object> max = Optional.ofNullable(entityConfig.get(NumberOption.MAX));
        max.ifPresent(v -> numberOptions.max = (!v.equals("null") ? Double.valueOf(v.toString()).intValue() : null));

        final Optional<Object> step = Optional.ofNullable(entityConfig.get(NumberOption.STEP));
        step.ifPresent(s -> numberOptions.step = Float.valueOf(s.toString()));

        final Optional<Object> decimals = Optional.ofNullable(entityConfig.get(NumberOption.DECIMALS));
        decimals.ifPresent(d -> numberOptions.decimals = Double.valueOf(d.toString()).intValue());

        final Optional<Object> unit = Optional.ofNullable(entityConfig.get(NumberOption.UNIT));
        unit.ifPresent(u -> numberOptions.unit = u.toString());

        final Optional<Object> displayMode = Optional.ofNullable(entityConfig.get(NumberOption.DISPLAY_MODE));
        displayMode.ifPresent(d -> numberOptions.displayMode = NumberDisplayMode.parse(d.toString()));

        final Optional<Object> readable = Optional.ofNullable(entityConfig.get(NumberOption.READABLE));
        readable.ifPresent(r -> numberOptions.readable = Boolean.parseBoolean(r.toString()));

        if (min.isPresent() || max.isPresent() || step.isPresent() || decimals.isPresent() || unit.isPresent()
                || displayMode.isPresent() || readable.isPresent()) {
            options = numberOptions;
        }
    }

    public Number(Item item, NumberDeviceClass deviceClass, Map<String, Object> entityConfig) {
        this(item, entityConfig);
        setDeviceClass(deviceClass);
    }

    private void setDeviceClass(NumberDeviceClass deviceClass) {
        if (!deviceClass.equals(NumberDeviceClass.NONE)) {
            this.deviceClass = deviceClass;
        }
    }
}
