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
package org.openhab.io.ucintegration.internal.uc.entity.remote.ui;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * UI grid location for remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UiGridLocation {

    public Integer x = 1;
    public Integer y = 1;

    public UiGridLocation() {
    }

    public UiGridLocation(Integer x, Integer y) {
        this.x = x;
        this.y = y;
    }
}
