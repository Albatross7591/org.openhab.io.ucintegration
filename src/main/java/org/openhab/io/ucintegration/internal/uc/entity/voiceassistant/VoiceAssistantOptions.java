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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.voice.STTService;

import com.google.gson.annotations.SerializedName;

/**
 * class to build list of available STTs in openHAB
 *
 * @author Marijn Clarijs - Initial contribution
 * 
 */
@NonNullByDefault
public class VoiceAssistantOptions {
    @SerializedName("audio_cfg")
    public @Nullable VoiceAssistantAudioConfiguration audioCfg;
    public List<VoiceAssistantProfile> profiles = new ArrayList<>();
    @SerializedName("preferred_profile")
    public @Nullable String preferredProfile;

    public VoiceAssistantOptions(Collection<STTService> services) {
        this(services, services.stream().findFirst().get().getId());
    }

    public VoiceAssistantOptions(Collection<STTService> services, String preferredProfile) {

        profiles.addAll(services.stream().map(s -> new VoiceAssistantProfile(s))
                .sorted(Comparator.comparing(p -> p.name)).toList());
        this.preferredProfile = preferredProfile;
        audioCfg = new VoiceAssistantAudioConfiguration();
    }
}
