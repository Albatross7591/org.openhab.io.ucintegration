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
package org.openhab.io.ucintegration.internal.uc.entity.remote;

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * command parameters of a remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RemoteCommandParams {
    public static final String COMMAND = "command";
    public static final String SEQUENCE = "sequence";
    public static final String REPEAT = "repeat";
    public static final String DELAY = "delay";
    public static final String HOLD = "hold";

    private HashMap<String, String> parameters;

    public RemoteCommandParams(HashMap<String, String> params) {
        parameters = params;
    }

    public String getCommand() {
        return parameters.getOrDefault(COMMAND, "");
    }

    public String[] getSequence() {
        return parameters.getOrDefault(SEQUENCE, "").split(",");
    }

    public Integer getRepeat() {
        return Integer.valueOf(parameters.getOrDefault(REPEAT, "1"));
    }

    public Integer getDelay() {
        return Integer.valueOf(parameters.getOrDefault(DELAY, "100"));
    }

    public Integer getHold() {
        return Integer.valueOf(parameters.getOrDefault(HOLD, "0"));
    }

    public Boolean hasCommand() {
        return parameters.containsKey(COMMAND);
    }

    public Boolean hasSequence() {
        return parameters.containsKey(SEQUENCE);
    }

    public Boolean hasRepeat() {
        return parameters.containsKey(REPEAT);
    }

    public Boolean hasDelay() {
        return parameters.containsKey(DELAY);
    }

    public Boolean hasHold() {
        return parameters.containsKey(HOLD);
    }
}
