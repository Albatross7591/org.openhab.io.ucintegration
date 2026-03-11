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
 * Setting page for setup
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Setting {
    public String id = "";
    public HashMap<String, String> label = new HashMap<>();
    public SettingType field;

    public Setting(String id, String text, SettingType settingType) {
        this(id, Utils.setLanguageText(text), settingType);
    }

    public Setting(String id, String language, String text, SettingType settingType) {
        this(id, Utils.setLanguageText(language, text), settingType);
    }

    public Setting(String id, HashMap<String, String> text, SettingType settingType) {
        this.id = id;
        this.label.putAll(text);
        this.field = settingType;
    }
}
