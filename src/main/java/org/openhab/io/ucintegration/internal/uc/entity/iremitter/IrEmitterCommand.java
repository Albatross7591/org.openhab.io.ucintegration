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
package org.openhab.io.ucintegration.internal.uc.entity.iremitter;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;

/**
 * commands of a ir emitter entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class IrEmitterCommand {
    public static final EntityCommands SEND_IR = EntityCommands.SEND_IR;
    public static final EntityCommands STOP_IR = EntityCommands.STOP_IR;
    public static final EntityCommands START_LEARN = EntityCommands.START_LEARN;
    public static final EntityCommands STOP_LEARN = EntityCommands.STOP_LEARN;
    public static final EntityCommands NONE = EntityCommands.NONE;
}
