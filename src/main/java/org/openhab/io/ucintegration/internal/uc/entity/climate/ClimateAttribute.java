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
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;

/**
 * attributes of a climate entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class ClimateAttribute {
    public static final EntityAttributes STATE = EntityAttributes.STATE;
    public static final EntityAttributes CURRENT_TEMPERATURE = EntityAttributes.CURRENT_TEMPERATURE;
    public static final EntityAttributes TARGET_TEMPERATURE = EntityAttributes.TARGET_TEMPERATURE;
    public static final EntityAttributes TARGET_TEMPERATURE_HIGH = EntityAttributes.TARGET_TEMPERATURE_HIGH;
    public static final EntityAttributes TARGET_TEMPERATURE_LOW = EntityAttributes.TARGET_TEMPERATURE_LOW;
    public static final EntityAttributes FAN_MOD = EntityAttributes.FAN_MOD;
}
