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
package org.openhab.io.ucintegration.internal.uc.entity.climate;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityOptions;

/**
 * options for climate entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ClimateOption {
    public static final String TEMPERATURE_UNIT = EntityOptions.TEMPERATURE_UNIT.toString();
    public static final String TARGET_TEMPERATURE_STEP = EntityOptions.TARGET_TEMPERATURE_STEP.toString();
    public static final String MAX_TEMPERATURE = EntityOptions.MAX_TEMPERATURE.toString();
    public static final String MIN_TEMPERATURE = EntityOptions.MIN_TEMPERATURE.toString();
    public static final String FAN_MODES = EntityOptions.FAN_MODES.toString();
}
