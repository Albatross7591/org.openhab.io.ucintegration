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
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * features for cover entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class CoverFeature {
    public static final EntityFeatures STOP = EntityFeatures.STOP;
    public static final EntityFeatures OPEN = EntityFeatures.OPEN;
    public static final EntityFeatures CLOSE = EntityFeatures.CLOSE;
    public static final EntityFeatures POSITION = EntityFeatures.POSITION;
    public static final EntityFeatures TILT = EntityFeatures.TILT;
    public static final EntityFeatures TILT_STOP = EntityFeatures.TILT_STOP;
    public static final EntityFeatures TILT_POSITION = EntityFeatures.TILT_POSITION;
    public static final EntityFeatures NONE = EntityFeatures.NONE;
}
