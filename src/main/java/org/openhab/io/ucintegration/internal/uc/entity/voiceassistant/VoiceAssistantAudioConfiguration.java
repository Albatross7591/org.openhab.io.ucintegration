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

import java.util.HashMap;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.json.UppercaseEnum;
import org.openhab.io.ucintegration.internal.utils.Utils;

import com.google.gson.annotations.SerializedName;

/**
 * stores voice assitant audio configuration
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class VoiceAssistantAudioConfiguration {
    private final String CONFIG_CHANNELS = "channels";
    private final String CONFIG_SAMPLE_RATE = "sample_rate";
    private final String CONFIG_SAMPLE_FORMAT = "sample_format";

    public Integer channels = 1;
    @SerializedName("sample_rate")
    public Integer sampleRate = 16000;
    @SerializedName("sample_format")
    public SampleFormats sampleFormat = SampleFormats.I16;

    public VoiceAssistantAudioConfiguration() {
    };

    public VoiceAssistantAudioConfiguration(@Nullable HashMap<String, String> config) {
        if (Objects.nonNull(config)) {
            if (config.containsKey(CONFIG_CHANNELS)) {
                channels = Integer.valueOf(config.getOrDefault(CONFIG_CHANNELS, "1"));
                sampleRate = Integer.valueOf(config.getOrDefault(CONFIG_SAMPLE_RATE, "16000"));
                sampleFormat = SampleFormats.parse(config.getOrDefault(CONFIG_SAMPLE_FORMAT, "I16"));
            }
        }
    };

    public VoiceAssistantAudioConfiguration(Integer sampleRate, SampleFormats sampleFormat) {
        switch (sampleRate) {
            case 8000:
            case 11025:
            case 16000:
            case 22050:
            case 24000:
            case 44100:
            case 48000:
                this.sampleFormat = sampleFormat;
                break;
            default:
                break;
        }
    };

    public VoiceAssistantAudioConfiguration(Integer channels, Integer sampleRate, SampleFormats sampleFormat) {
        this(sampleRate, sampleFormat);
        this.channels = Utils.inRange(sampleRate, 1, 2);
    };

    public enum SampleFormats {
        @UppercaseEnum
        I16,
        @UppercaseEnum
        I32,
        @UppercaseEnum
        U16,
        @UppercaseEnum
        U32,
        @UppercaseEnum
        F32;

        public static SampleFormats parse(@Nullable final String text) {
            if (Objects.isNull(text) || text.isEmpty()) {
                return I16;
            }
            for (SampleFormats enm : SampleFormats.values()) {
                if (text.trim().equalsIgnoreCase(enm.name())) {
                    return enm;
                }
            }

            return I16;
        }
    }
}
