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
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * Setting type for setup
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SettingTypeNumber {
    public SettingTypeNumber() {
    }

    public SettingTypeNumber(long value) {
        this.value = value;
    }

    public SettingTypeNumber(long value, String unit) {
        this();
        this.unit.putAll(Utils.setLanguageText(unit));
    }

    public SettingTypeNumber(long value, HashMap<String, String> unit) {
        this();
        this.unit = unit;
    }

    public SettingTypeNumber(long value, String language, String unit) {
        this();
        this.unit.putAll(Utils.setLanguageText(language, unit));
    }

    public SettingTypeNumber(long value, long min, long max, long steps, long decimals, HashMap<String, String> unit) {
        this(value, unit);
        this.min = min;
        this.max = max;
        this.steps = steps;
        this.decimals = decimals;
    }

    public SettingTypeNumber(long value, long min, long max, long steps, long decimals, String unit) {
        this(value, min, max, steps, decimals, Utils.setLanguageText(unit));
    }

    public SettingTypeNumber(long value, long min, long max, long steps, long decimals, String language, String unit) {
        this(value, min, max, steps, decimals, Utils.setLanguageText(language, unit));
    }

    public long value = 0;
    public long min;
    public long max;
    public long steps;
    public long decimals;
    public HashMap<String, String> unit = new HashMap<>();
}
