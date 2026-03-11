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
package org.openhab.io.ucintegration.internal.uc.entity.select;

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * command parameters of a select entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class SelectCommandParams {
    public static final String CYCLE = "cycle";
    public static final String OPTION = "option";

    private HashMap<String, String> parameters;

    public SelectCommandParams(HashMap<String, String> params) {
        parameters = params;
    }

    public Boolean getCycle() {
        return Boolean.valueOf(parameters.getOrDefault(CYCLE, "false"));
    }

    public String getOption() {
        return parameters.getOrDefault(OPTION, "");
    }

    public Boolean hasCycle() {
        return parameters.containsKey(CYCLE);
    }

    public Boolean hasOption() {
        return parameters.containsKey(OPTION);
    }
}
