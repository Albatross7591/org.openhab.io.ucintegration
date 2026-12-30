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

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * command parameters of a select entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class NumberCommandParams {
    public static final String VALUE = "value";
    public static final String DURATION = "duration";
    public static final String STEP = "step";

    private HashMap<String, String> parameters;

    public NumberCommandParams(HashMap<String, String> params) {
        parameters = params;
    }

    public Float getValue() {
        return Float.valueOf(parameters.getOrDefault(VALUE, "0"));
    }

    public String getValue(Integer decimals) {
        return decimals == 0 ? String.valueOf(getValue().intValue()) : getValue().toString();
    }

    public Integer getDuration() {
        return Integer.valueOf(parameters.getOrDefault(DURATION, "0"));
    }

    public Float getStep() {
        return Float.valueOf(parameters.getOrDefault(STEP, "0"));
    }

    public Boolean hasValue() {
        return parameters.containsKey(VALUE);
    }

    public Boolean hasDuration() {
        return parameters.containsKey(DURATION);
    }

    public Boolean hasStep() {
        return parameters.containsKey(STEP);
    }
}
