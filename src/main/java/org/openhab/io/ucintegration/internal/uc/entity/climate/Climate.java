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

import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.ColorItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;
import org.openhab.io.ucintegration.internal.mapping.MappingMetadata;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

import com.google.gson.annotations.SerializedName;

/**
 * climate entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Climate extends Entity {
    public @Nullable ClimateOptions options;

    public Climate() {
        entityType = EntityType.CLIMATE;
        features = EnumSet.noneOf(EntityFeatures.class);
    }

    private Climate(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
    }

    public Climate(GroupItem item) {
        this((Item) item);
    }

    public Climate(GroupItem item, EnumSet<EntityFeatures> itemFeatures) {
        this(item);
        features.addAll(itemFeatures);
    }

    public Climate(ColorItem item) {
        this((Item) item);
        features.add(ClimateFeature.ON_OFF);
    }

    public Climate(DimmerItem item) {
        this((Item) item);
        features.add(ClimateFeature.TARGET_TEMPERATURE);
    }

    public Climate(DimmerItem item, Integer minTemp, Integer maxTemp) {
        this((Item) item);
        options = new ClimateOptions(minTemp, maxTemp);
        features.addAll(Set.of(ClimateFeature.TARGET_TEMPERATURE, ClimateFeature.TARGET_TEMPERATURE_RANGE));
    }

    public Climate(NumberItem item) {
        this((Item) item);
        features.add(ClimateFeature.TARGET_TEMPERATURE);
    }

    public Climate(StringItem item) {
        this((Item) item);
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else {
            features.addAll(EnumSet.of(EntityFeatures.HEAT, EntityFeatures.COOL, EntityFeatures.FAN));
        }
    }

    public Climate(SwitchItem item) {
        this((Item) item);
        features.add(ClimateFeature.ON_OFF);
    }

    public class ClimateOptions {
        @SerializedName("temperature_unit")
        public ClimateTemperatureUnit temperatureUnit = ClimateTemperatureUnit.CELSIUS;

        @SerializedName("target_temperature_step")
        public Float targetTemperatureStep = 0.5f;

        @SerializedName("max_temperature")
        public Integer maxTemperature = 30;

        @SerializedName("min_temperature")
        public Integer minTemperature = 10;

        // Planned feature
        // @SerializedName("fan_modes")
        // public ???? fanModes
        //
        public ClimateOptions() {
        }

        public ClimateOptions(Integer minTemp, Integer maxTemp) {
            this.minTemperature = minTemp;
            this.maxTemperature = maxTemp;
        }
    }
}
