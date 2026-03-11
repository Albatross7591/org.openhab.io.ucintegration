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
package org.openhab.io.ucintegration.internal.uc.message.dto;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * Driver developer class
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class DriverDeveloper {

    public DriverDeveloper() {
    }

    public DriverDeveloper(String name) {
        this.name = name;
    }

    public @Nullable String name;

    public @Nullable String url;

    public @Nullable String email;
}
