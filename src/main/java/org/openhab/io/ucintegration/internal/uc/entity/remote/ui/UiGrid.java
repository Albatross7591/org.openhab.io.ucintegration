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
 * UI grid for remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UiGrid {
    public Integer width = 4;
    public Integer height = 6;

    public UiGrid() {
    }

    public UiGrid(Integer width, Integer height) {
        this.width = width;
        this.height = height;
    }

    public UiGrid(Integer total) {
        if (total < 13) {
            width = 3;
            height = 4;
        } else if (total < 16) {
            width = 3;
            height = 5;
        } else if (total < 19) {
            width = 3;
            height = 6;
        } else if (total < 25) {
            width = 4;
            height = 6;
        } else if (total < 29) {
            width = 4;
            height = 7;
        } else if (total < 33) {
            width = 4;
            height = 8;
        } else if (total < 37) {
            width = 4;
            height = 9;
        } else {
            width = 4;
            height = 10;
        }
    }
}
