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
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataConfigKeys;

/**
 * metadata config for remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RemoteConfig {
    public static final String COMMANDS = MetadataConfigKeys.COMMANDS.toString();
    public static final String HOLD_PRESS = MetadataConfigKeys.HOLD_PRESS.toString();
    public static final String HOLD_RELEASE = MetadataConfigKeys.HOLD_RELEASE.toString();
    public static final String COMMAND_PREFIX = MetadataConfigKeys.COMMAND_PREFIX.toString();
}
