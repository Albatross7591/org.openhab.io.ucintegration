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
package org.openhab.io.ucintegration.internal.uc.entity.webview;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * Authentication methods
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum AuthenticationMethod {
    NONE,
    BASIC,
    BEARER,
    HEADER;

    public static AuthenticationMethod parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (AuthenticationMethod enm : AuthenticationMethod.values()) {
            if (text.trim().equalsIgnoreCase(enm.name())) {
                return enm;
            }
        }
        return NONE;
    }
}
