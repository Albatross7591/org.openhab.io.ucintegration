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
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * features for remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RemoteFeature {
    public static final EntityFeatures ON_OFF = EntityFeatures.ON_OFF;
    public static final EntityFeatures TOGGLE = EntityFeatures.TOGGLE;
    public static final EntityFeatures SEND_CMD = EntityFeatures.SEND_CMD;
    public static final EntityFeatures NONE = EntityFeatures.NONE;
}
