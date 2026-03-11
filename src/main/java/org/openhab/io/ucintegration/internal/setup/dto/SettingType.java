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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * Setting type for setup
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SettingType {

    public @Nullable SettingTypeNumber number;
    public @Nullable SettingTypeText text;
    public @Nullable SettingTypeTextArea textarea;
    public @Nullable SettingTypePassword password;
    public @Nullable SettingTypeCheckbox checkbox;
    public @Nullable SettingTypeDropdown dropdown;
    public @Nullable SettingTypeLabel label;

    public SettingType(SettingTypeNumber number) {
        this.number = number;
    }

    public SettingType(SettingTypeText text) {
        this.text = text;
    }

    public SettingType(SettingTypeTextArea textarea) {
        this.textarea = textarea;
    }

    public SettingType(SettingTypePassword password) {
        this.password = password;
    }

    public SettingType(SettingTypeCheckbox checkbox) {
        this.checkbox = checkbox;
    }

    public SettingType(SettingTypeDropdown dropdown) {
        this.dropdown = dropdown;
    }

    public SettingType(SettingTypeLabel label) {
        this.label = label;
    }
}
