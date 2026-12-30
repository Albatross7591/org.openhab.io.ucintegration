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

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EnumWithDescription;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * cover types
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum CoverDeviceClass implements EnumWithDescription {
    BLIND("blind", "Window blinds or shutters"),
    CURTAIN("curtain", "Window curtain or drapes"),
    GARAGE("garage", "Garage door"),
    SHADE("shade", "Sun shades"),
    DOOR("door", "Door"),
    GATE("gate", "Gate"),
    WINDOW("window", "Window"),
    NONE("", "Select devicetype");

    private final String text;
    private final String description;

    private CoverDeviceClass(final String text, final String description) {
        this.text = text;
        this.description = description;
    }

    public static CoverDeviceClass parse(final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (CoverDeviceClass enm : CoverDeviceClass.values()) {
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
