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
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;

/**
 * commands of a select entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class NumberCommand {
    public static final EntityCommands SET_VALUE = EntityCommands.SET_VALUE;
    public static final EntityCommands INCREMENT = EntityCommands.INCREMENT;
    public static final EntityCommands DECREMENT = EntityCommands.DECREMENT;
}
