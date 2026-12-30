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

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.EnumWithDescription;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * display modes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum NumberDisplayMode implements EnumWithDescription {
    AUTO("auto", "Auto"),
    SLIDER("slider", "Slider"),
    STEPPER("stepper", "Stepper");

    private final String text;
    private final String description;

    private NumberDisplayMode(final String text, final String description) {
        this.text = text;
        this.description = description;
    }

    public static NumberDisplayMode parse(@Nullable final Object text) {
        return Objects.isNull(text) ? AUTO : parse(text.toString());
    }

    public static NumberDisplayMode parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return AUTO;
        }
        for (NumberDisplayMode enm : NumberDisplayMode.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }

        return AUTO;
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
