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

package org.openhab.io.ucintegration.internal.uc.entity.remote;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;

/**
 * commands of a remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class RemoteCommand {
    public static final EntityCommands ON = EntityCommands.ON;
    public static final EntityCommands OFF = EntityCommands.OFF;
    public static final EntityCommands TOGGLE = EntityCommands.TOGGLE;
    public static final EntityCommands SEND_CMD = EntityCommands.SEND_CMD;
    public static final EntityCommands SEND_CMD_SEQUENCE = EntityCommands.SEND_CMD_SEQUENCE;
    public static final EntityCommands NONE = EntityCommands.NONE;
}
