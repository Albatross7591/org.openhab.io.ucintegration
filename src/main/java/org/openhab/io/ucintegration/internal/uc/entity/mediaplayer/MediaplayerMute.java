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
package org.openhab.io.ucintegration.internal.uc.entity.mediaplayer;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * repeat options
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MediaplayerMute {
    OFF("off", Boolean.FALSE),
    ON("on", Boolean.TRUE);

    private final String text;
    private final Boolean value;

    private MediaplayerMute(final String text, Boolean value) {
        this.text = text;
        this.value = value;
    }

    public static MediaplayerMute parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return OFF;
        }
        for (MediaplayerMute enm : MediaplayerMute.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }
        return OFF;
    }

    @Override
    public String toString() {
        return text;
    }

    public Boolean value() {
        return value;
    }
}
