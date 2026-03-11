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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

/**
 * extra config option for sensor entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class SensorOptions {
    @SerializedName("custom_label")
    public @Nullable HashMap<String, String> customLabel;

    @SerializedName("custom_unit")
    public @Nullable HashMap<String, String> customUnit;

    @SerializedName("native_unit")
    public @Nullable String nativeUnit;

    public @Nullable Integer decimals;

    @SerializedName("min_value")
    public @Nullable Integer minValue;

    @SerializedName("max_value")
    public @Nullable Integer maxValue;
}
