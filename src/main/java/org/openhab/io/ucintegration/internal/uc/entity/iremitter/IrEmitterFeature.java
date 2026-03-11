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
package org.openhab.io.ucintegration.internal.uc.entity.iremitter;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * features for ir emitter entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class IrEmitterFeature {
    public static final EntityFeatures SEND_IR = EntityFeatures.SEND_IR;
    public static final EntityFeatures LEARN_IR = EntityFeatures.LEARN_IR;
    public static final EntityFeatures NONE = EntityFeatures.NONE;
}
