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
package org.openhab.io.ucintegration.internal.uc.entity.sensor;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityOptions;

/**
 * options for sensor entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SensorOption {
    public static final String CUSTOM_LABEL = EntityOptions.CUSTOM_LABEL.toString();
    public static final String CUSTOM_UNIT = EntityOptions.CUSTOM_UNIT.toString();
    public static final String NATIVE_UNIT = EntityOptions.NATIVE_UNIT.toString();
    public static final String DECIMALS = EntityOptions.DECIMALS.toString();
    public static final String MIN_VALUE = EntityOptions.MIN_VALUE.toString();
    public static final String MAX_VALUE = EntityOptions.MAX_VALUE.toString();
}
