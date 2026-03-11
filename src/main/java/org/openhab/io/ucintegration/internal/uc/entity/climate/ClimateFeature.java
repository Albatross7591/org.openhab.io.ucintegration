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
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * features for climate entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class ClimateFeature {
    public static final EntityFeatures ON_OFF = EntityFeatures.ON_OFF;
    public static final EntityFeatures HEAT = EntityFeatures.HEAT;
    public static final EntityFeatures COOL = EntityFeatures.COOL;
    public static final EntityFeatures CURRENT_TEMPERATURE = EntityFeatures.CURRENT_TEMPERATURE;
    public static final EntityFeatures TARGET_TEMPERATURE = EntityFeatures.TARGET_TEMPERATURE;
    public static final EntityFeatures TARGET_TEMPERATURE_RANGE = EntityFeatures.TARGET_TEMPERATURE_RANGE;
    public static final EntityFeatures FAN = EntityFeatures.FAN;
    public static final EntityFeatures NONE = EntityFeatures.NONE;
}
