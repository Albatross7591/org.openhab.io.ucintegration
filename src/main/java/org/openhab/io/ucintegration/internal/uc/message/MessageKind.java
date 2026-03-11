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
package org.openhab.io.ucintegration.internal.uc.message;

import org.eclipse.jdt.annotation.NonNullByDefault;

import com.google.gson.annotations.SerializedName;

/**
 * message types for communication with remotes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MessageKind {
    @SerializedName("event")
    EVENT("event"),
    @SerializedName("req")
    REQUEST("req"),
    @SerializedName("resp")
    RESPONSE("resp"),
    @SerializedName("")
    NONE("");

    private final String text;

    private MessageKind(final String text) {
        this.text = text;
    }

    public static MessageKind parse(final String text) {
        if (text.isEmpty()) {
            return NONE;
        }
        for (MessageKind enm : MessageKind.values()) {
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
}
