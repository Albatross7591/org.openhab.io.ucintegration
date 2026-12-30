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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.json.SerializeNull;

import com.google.gson.annotations.SerializedName;

/**
 * extra config option for number entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class NumberOptions {

    @SerializeNull
    public @Nullable Integer min;

    @SerializeNull
    public @Nullable Integer max;

    public @Nullable Float step;

    public @Nullable Integer decimals;

    public @Nullable String unit;

    @SerializedName("display_mode")
    public @Nullable NumberDisplayMode displayMode;

    public @Nullable Boolean readable;
}
