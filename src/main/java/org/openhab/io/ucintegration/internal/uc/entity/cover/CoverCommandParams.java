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

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * command parameters of a cover entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class CoverCommandParams {
    public static final String POSITION = "position";
    public static final String TILT_POSITION = "tilt_position";
    private HashMap<String, String> paramaters;

    public CoverCommandParams(HashMap<String, String> params) {
        paramaters = params;
    }

    public Integer getTiltPosition() {
        return Integer.valueOf(paramaters.getOrDefault(TILT_POSITION, "0"));
    }

    public Integer getPosition() {
        return Integer.valueOf(paramaters.getOrDefault(POSITION, "0"));
    }

    public Boolean hasTiltPosition() {
        return paramaters.containsKey(TILT_POSITION);
    }

    public Boolean hasPosition() {
        return paramaters.containsKey(POSITION);
    }
}
