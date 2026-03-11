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

import java.util.EnumSet;
import java.util.Objects;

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
import org.openhab.io.ucintegration.internal.openhab.item.ItemTags;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * light entity
 *
 * @author Marijn Clarijs - Initial contribution
 *         Tags: ColorTemperature, Control, Light, Switch Power
 * 
 */
@NonNullByDefault
public class Light extends Entity {
    public @Nullable LightOptions options;

    public Light() {
        entityType = EntityType.LIGHT;
        features = EnumSet.noneOf(EntityFeatures.class);
    }

    private Light(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
    }

    public Light(ColorItem item) {
        this((Item) item);
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else if (item.hasTag(ItemTags.COLOR_TEMPERATURE.toString())) {
            features.add(LightFeature.COLOR_TEMPERATURE);
        } else {
            features.addAll(
                    EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE, EntityFeatures.DIM, EntityFeatures.COLOR));
        }
        if (features.contains(LightFeature.COLOR_TEMPERATURE)) {
            options = new LightOptions();
        }
    }

    public Light(DimmerItem item) {
        this((Item) item);
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else if (item.hasTag(ItemTags.COLOR_TEMPERATURE.toString())) {
            // color temerature dimmer
            features.addAll(EnumSet.of(LightFeature.COLOR_TEMPERATURE));
        } else {
            // brightness dimmer
            features.addAll(EnumSet.of(LightFeature.ON_OFF, LightFeature.TOGGLE, LightFeature.DIM));
        }
        if (features.contains(LightFeature.COLOR_TEMPERATURE)) {
            options = new LightOptions();
        }
    }

    public Light(NumberItem item) {
        this((Item) item);
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else {
            features.addAll(EnumSet.of(EntityFeatures.COLOR_TEMPERATURE));
        }
        if (features.contains(LightFeature.COLOR_TEMPERATURE)) {
            options = new LightOptions();
        }
    }

    public Light(SwitchItem item) {
        this((Item) item);
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else {
            features.addAll(EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE));
        }
    }

    public Light(GroupItem item) {
        this((Item) item);
    }

    public Light(StringItem item) {
        this((Item) item);
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else {
            features.addAll(EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE, EntityFeatures.DIM));
        }
    }
}
