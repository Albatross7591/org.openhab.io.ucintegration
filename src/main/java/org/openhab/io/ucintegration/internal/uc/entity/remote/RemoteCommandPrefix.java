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

/**
 * prefixes for remote commands
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class RemoteCommandPrefix {

    public static final String INPUT = "INPUT_"; // source inputs, e.g. INPUT_AUX1, INPUT_TV, INPUT_RADIO
    public static final String APP = "APP_"; // applications, e.g. APP_MY_TV_STREAMING, APP_INTERNET
    public static final String MODE = "MODE_"; // mode changing functions, e.g. MODE_16/9, MODE_SURROUND,
                                               // MODE_FOOTBALL
    public static final String MENU = "MENU_"; // additional menus, e.g. MENU_SMART_HOME, MENU_QUICK
    public static final String DIGIT = "DIGIT_";// additional input digits besides the pre-defined numpad digits,
                                                // e.g. DIGIT_10, DIGIT_10+
    public static final String ZONE = "ZONE_";// multi-room functions, e.g. ZONE_A, ZONE_MULTIROOMpackage
}
