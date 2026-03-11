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
package org.openhab.io.ucintegration.internal.uc.entity.cover;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;

/**
 * commands of a cover entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class CoverCommand {
    public static final EntityCommands OPEN = EntityCommands.OPEN;
    public static final EntityCommands CLOSE = EntityCommands.CLOSE;
    public static final EntityCommands STOP = EntityCommands.STOP;
    public static final EntityCommands POSITION = EntityCommands.POSITION;
    public static final EntityCommands TILT = EntityCommands.TILT;
    public static final EntityCommands TILT_UP = EntityCommands.TILT_UP;
    public static final EntityCommands TILT_DOWN = EntityCommands.TILT_DOWN;
    public static final EntityCommands TILT_STOP = EntityCommands.TILT_STOP;
    public static final EntityCommands NONE = EntityCommands.NONE;
}
