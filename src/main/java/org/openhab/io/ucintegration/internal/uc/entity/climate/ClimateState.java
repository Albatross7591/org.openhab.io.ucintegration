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
import org.openhab.io.ucintegration.internal.uc.entity.EntityStates;

/**
 * states for climate entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ClimateState {
    public static final EntityStates UNAVAILABLE = EntityStates.UNAVAILABLE;
    public static final EntityStates UNKNOWN = EntityStates.UNKNOWN;
    public static final EntityStates OFF = EntityStates.OFF;
    public static final EntityStates HEAT = EntityStates.HEAT;
    public static final EntityStates COOL = EntityStates.COOL;
    public static final EntityStates HEAT_COOL = EntityStates.HEAT_COOL;
    public static final EntityStates FAN = EntityStates.FAN;
    public static final EntityStates AUTO = EntityStates.AUTO;
}
