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
package org.openhab.io.ucintegration.internal.uc.entity.sw1tch;

import java.util.EnumSet;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.ContactItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.PlayerItem;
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
 * switch entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Switch extends Entity {
    @SerializedName("device_class")
    public @Nullable SwitchDeviceClass deviceClass;
    public @Nullable SwitchOptions options;

    public Switch() {
        entityType = EntityType.SWITCH;
        features = EnumSet.noneOf(EntityFeatures.class);
    }

    private Switch(Item item, SwitchDeviceClass deviceClass, EnumSet<EntityFeatures> defaultFeatures) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else {
            features.addAll(defaultFeatures);
        }
        if (!deviceClass.equals(SwitchDeviceClass.NONE)) {
            this.deviceClass = deviceClass;
        }
    }

    public Switch(ContactItem item, SwitchDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(SwitchFeature.TOGGLE));
    }

    public Switch(SwitchItem item, SwitchDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE));
    }

    public Switch(GroupItem item, SwitchDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE));
    }

    public Switch(StringItem item, SwitchDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE));
    }

    public Switch(DimmerItem item, SwitchDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE));
    }

    public Switch(PlayerItem item, SwitchDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE));
    }

    public Switch(RollershutterItem item, SwitchDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE));
    }

    public class SwitchOptions {
        public boolean readable = true;
    }
}
