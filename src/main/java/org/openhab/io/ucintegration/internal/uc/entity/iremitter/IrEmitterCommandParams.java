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
package org.openhab.io.ucintegration.internal.uc.entity.iremitter;

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * command parameters of a ir emitter entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class IrEmitterCommandParams {
    public static final String CODE = "code";
    public static final String FORMAT = "format";
    public static final String PORT = "port";
    public static final String REPEAT = "repeat";

    private HashMap<String, String> parameters;

    public IrEmitterCommandParams(HashMap<String, String> params) {
        parameters = params;
    }

    public String getCode() {
        return parameters.getOrDefault(CODE, "");
    }

    public String getFormat() {
        return parameters.getOrDefault(FORMAT, "");
    }

    public String getPort() {
        return parameters.getOrDefault(PORT, "");
    }

    public Integer getRepeat() {
        return Integer.valueOf(parameters.getOrDefault(REPEAT, "0"));
    }

    public Boolean hasCode() {
        return parameters.containsKey(CODE);
    }

    public Boolean hasFormat() {
        return parameters.containsKey(FORMAT);
    }

    public Boolean hasPort() {
        return parameters.containsKey(PORT);
    }

    public Boolean hasRepeat() {
        return parameters.containsKey(REPEAT);
    }
}
