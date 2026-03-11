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
import org.openhab.io.ucintegration.internal.uc.entity.EntityStates;

/**
 * states for cover entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class CoverState {
    public static final EntityStates UNAVAILABLE = EntityStates.UNAVAILABLE;
    public static final EntityStates UNKNOWN = EntityStates.UNKNOWN;
    public static final EntityStates OPENING = EntityStates.OPENING;
    public static final EntityStates OPEN = EntityStates.OPEN;
    public static final EntityStates CLOSING = EntityStates.CLOSING;
    public static final EntityStates CLOSED = EntityStates.CLOSED;
}
