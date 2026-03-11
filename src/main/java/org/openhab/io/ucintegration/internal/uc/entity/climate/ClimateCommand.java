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
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;

/**
 * commands of a climate entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class ClimateCommand {
    public static final EntityCommands ON = EntityCommands.ON;
    public static final EntityCommands OFF = EntityCommands.OFF;
    public static final EntityCommands HVAC_MODE = EntityCommands.HVAC_MODE;
    public static final EntityCommands TARGET_TEMPERATURE = EntityCommands.TARGET_TEMPERATURE;
    public static final EntityCommands TARGET_TEMPERATURE_RANGE = EntityCommands.TARGET_TEMPERATURE_RANGE;
    public static final EntityCommands FAN_MOD = EntityCommands.FAN_MOD;
    public static final EntityCommands NONE = EntityCommands.NONE;
}
