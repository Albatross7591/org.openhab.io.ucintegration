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
import org.openhab.io.ucintegration.internal.json.UppercaseEnum;

/**
 * buttons on remote
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum RemoteButtons {
    @UppercaseEnum
    BACK,
    @UppercaseEnum
    HOME,
    @UppercaseEnum
    VOICE,
    @UppercaseEnum
    VOLUME_UP,
    @UppercaseEnum
    VOLUME_DOWN,
    @UppercaseEnum
    MUTE,
    @UppercaseEnum
    DPAD_UP,
    @UppercaseEnum
    DPAD_DOWN,
    @UppercaseEnum
    DPAD_LEFT,
    @UppercaseEnum
    DPAD_RIGHT,
    @UppercaseEnum
    DPAD_MIDDLE,
    @UppercaseEnum
    GREEN, // only remote Two
    @UppercaseEnum
    YELLOW, // only remote Two
    @UppercaseEnum
    RED, // only remote Two
    @UppercaseEnum
    BLUE, // only remote Two
    @UppercaseEnum
    CHANNEL_UP,
    @UppercaseEnum
    CHANNEL_DOWN,
    @UppercaseEnum
    PREV,
    @UppercaseEnum
    PLAY,
    @UppercaseEnum
    NEXT,
    @UppercaseEnum
    POWER,
    @UppercaseEnum
    STOP, // only remote 3
    @UppercaseEnum
    RECORD, // only remote 3
    @UppercaseEnum
    MENU // only remote 3
}
