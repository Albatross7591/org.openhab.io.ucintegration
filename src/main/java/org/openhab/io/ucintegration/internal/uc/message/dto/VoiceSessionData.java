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
package org.openhab.io.ucintegration.internal.uc.message.dto;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistantAudioConfiguration;

import com.google.gson.annotations.SerializedName;

/**
 * Voice assistant session data
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class VoiceSessionData {
    @SerializedName("session_id")
    public Integer sessionId = 0;
    @SerializedName("profile_id")
    public String profileId = "";
    @SerializedName("audio_cfg")
    public VoiceAssistantAudioConfiguration audioConfig = new VoiceAssistantAudioConfiguration();
    @SerializedName("speech_response")
    public Boolean speechResponse = false;
    public Integer timeout = 0;
}
