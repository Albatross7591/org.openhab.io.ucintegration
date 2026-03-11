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
import org.openhab.io.ucintegration.internal.uc.entity.EntityOptions;

/**
 * options for remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RemoteOption {
    public static final String SIMPLE_COMMANDS = EntityOptions.SIMPLE_COMMANDS.toString();
    public static final String BUTTON_MAPPING = EntityOptions.BUTTON_MAPPING.toString();
    public static final String USER_INTERFACE = EntityOptions.USER_INTERFACE.toString();
}
