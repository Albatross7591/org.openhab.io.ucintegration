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
package org.openhab.io.ucintegration.internal.setup.dto;

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;

import com.google.gson.annotations.SerializedName;

/**
 * user data for integration setup
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UserDataResponse implements SetupDriver {
    @SerializedName("input_values")
    public HashMap<String, String> inputValues = new HashMap<>();
}
