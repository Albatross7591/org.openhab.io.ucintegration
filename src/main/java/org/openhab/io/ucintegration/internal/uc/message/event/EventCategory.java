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
package org.openhab.io.ucintegration.internal.uc.message.event;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * Event categories
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class EventCategory {
    public static final String DEVICE = "DEVICE";
    public static final String ENTITY = "ENTITY";
    public static final String REMOTE = "REMOTE";
    public static final String NONE = "";
}
