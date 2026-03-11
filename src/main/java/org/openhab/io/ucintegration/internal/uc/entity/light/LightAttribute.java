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
package org.openhab.io.ucintegration.internal.uc.entity.light;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;

/**
 * attributes of a light entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class LightAttribute {
    public static final EntityAttributes STATE = EntityAttributes.STATE;
    public static final EntityAttributes HUE = EntityAttributes.HUE;
    public static final EntityAttributes SATURATION = EntityAttributes.SATURATION;
    public static final EntityAttributes BRIGHTNESS = EntityAttributes.BRIGHTNESS;
    public static final EntityAttributes COLOR_TEMPERATURE = EntityAttributes.COLOR_TEMPERATURE;
}
