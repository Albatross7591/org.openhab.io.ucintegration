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
package org.openhab.io.ucintegration.internal.openhab.media;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * repeat options
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MediaPlayAction {
    PLAY_NOW("play_now"),
    PLAY_NEXT("play_next"),
    ADD_TO_QUEUE("add_to_queue");

    private final String text;

    private MediaPlayAction(final String text) {
        this.text = text;
    }

    public static MediaPlayAction parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return PLAY_NOW;
        }
        for (MediaPlayAction enm : MediaPlayAction.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }
        return PLAY_NOW;
    }

    @Override
    public String toString() {
        return text;
    }
}
