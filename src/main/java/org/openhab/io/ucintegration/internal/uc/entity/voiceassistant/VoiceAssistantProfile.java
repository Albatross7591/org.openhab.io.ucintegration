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

import java.util.EnumSet;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.voice.STTService;
import org.openhab.core.voice.TTSService;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * voice assistant profile
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class VoiceAssistantProfile {

    public String id = "";
    public String name = "";
    public @Nullable String language;
    public EnumSet<EntityFeatures> features = EnumSet.noneOf(EntityFeatures.class);

    public VoiceAssistantProfile(STTService service) {
        this(service, service.getLabel(null));
    }

    public VoiceAssistantProfile(STTService service, String label) {
        id = service.getId();
        name = label;
        if (VoiceFunctions.hasTTSs()) {
            features = EnumSet.of(EntityFeatures.TRANSCRIPTION, EntityFeatures.RESPONSE_TEXT,
                    EntityFeatures.RESPONSE_SPEECH);
        } else {
            features = EnumSet.of(EntityFeatures.TRANSCRIPTION, EntityFeatures.RESPONSE_TEXT);
        }
    }

    public VoiceAssistantProfile(TTSService service) {
        id = service.getId();
        name = service.getLabel(null);
        features = EnumSet.of(EntityFeatures.RESPONSE_SPEECH);
    }
}
