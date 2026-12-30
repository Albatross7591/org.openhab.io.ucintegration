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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityOptions;

/**
 * options for number entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class NumberOption {
    public static final String MIN = EntityOptions.MIN.toString();
    public static final String MAX = EntityOptions.MAX.toString();
    public static final String STEP = EntityOptions.STEP.toString();
    public static final String DECIMALS = EntityOptions.DECIMALS.toString();
    public static final String UNIT = EntityOptions.UNIT.toString();
    public static final String DISPLAY_MODE = EntityOptions.DISPLAY_MODE.toString();
    public static final String READABLE = EntityOptions.READABLE.toString();
}
