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
package org.openhab.io.ucintegration.internal.uc.entity.voiceassistant;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityOptions;

/**
 * options for voice assistant entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class VoiceAssistantOption {
    public static final String AUDIO_CFG = EntityOptions.AUDIO_CFG.toString();
    public static final String PROFILES = EntityOptions.PROFILES.toString();
    public static final String PREFERRED_PROFILE = EntityOptions.PREFERRED_PROFILE.toString();
}
