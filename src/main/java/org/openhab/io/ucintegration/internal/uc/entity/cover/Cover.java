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
package org.openhab.io.ucintegration.internal.uc.entity.cover;

import java.util.EnumSet;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.RollershutterItem;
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
 * cover entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Cover extends Entity {
    @SerializedName("device_class")
    public @Nullable CoverDeviceClass deviceClass;

    public Cover() {
        entityType = EntityType.COVER;
        features = EnumSet.noneOf(EntityFeatures.class);
    }

    private Cover(Item item, CoverDeviceClass deviceClass, EnumSet<EntityFeatures> defaultFeatures) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else {
            features.addAll(defaultFeatures);
        }
        if (!deviceClass.equals(CoverDeviceClass.NONE)) {
            this.deviceClass = deviceClass;
        }
    }

    public Cover(GroupItem item, CoverDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.noneOf(EntityFeatures.class));
    }

    public Cover(DimmerItem item, CoverDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(CoverFeature.POSITION));
    }

    public Cover(SwitchItem item, CoverDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(CoverFeature.OPEN, CoverFeature.CLOSE));
    }

    public Cover(RollershutterItem item, CoverDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(CoverFeature.OPEN, CoverFeature.CLOSE, CoverFeature.STOP));
    }

    public Cover(StringItem item, CoverDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(EntityFeatures.OPEN, EntityFeatures.CLOSE, EntityFeatures.STOP));
    }

    public Cover(NumberItem item, CoverDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(CoverFeature.OPEN, CoverFeature.CLOSE, CoverFeature.POSITION));
    }
}
