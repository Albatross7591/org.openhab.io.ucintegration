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
package org.openhab.io.ucintegration.internal.uc.entity.sw1tch;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.EnumWithDescription;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * switch device types
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum SwitchDeviceClass implements EnumWithDescription {
    SWITCH("switch", "Switchable power outlet"),
    OUTLET("outlet", "Generic switch"),
    NONE("", "Select devicetype");

    private final String text;
    private final String description;

    private SwitchDeviceClass(final String text, final String description) {
        this.text = text;
        this.description = description;
    }

    public static SwitchDeviceClass parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (SwitchDeviceClass enm : SwitchDeviceClass.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }
        return NONE;
    }

    @Override
    public String toString() {
        return text;
    }

    public String toTitleCase() {
        return Utils.toTitleCase(text);
    }

    public String getDescription() {
        return description;
    }
}
