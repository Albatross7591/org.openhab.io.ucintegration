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
package org.openhab.io.ucintegration.internal.openhab.voice;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.VOICE_ASSISTANT_ID;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.audio.AudioStream;
import org.openhab.core.voice.STTService;
import org.openhab.core.voice.TTSException;
import org.openhab.core.voice.TTSService;
import org.openhab.core.voice.Voice;
import org.openhab.core.voice.VoiceManager;
import org.openhab.core.voice.text.HumanLanguageInterpreter;
import org.openhab.core.voice.text.InterpretationException;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistant;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistantOptions;
import org.osgi.service.component.annotations.Reference;

import com.unfoldedcircle.integration.UcrIntegrationVoice.AudioConfiguration;
import com.unfoldedcircle.integration.UcrIntegrationVoice.SampleFormat;

/**
 * Voice assistant functions
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class VoiceFunctions {

    @Reference
    private static final VoiceManager VOICE_MANAGER = UcIntegrationServiceContext.getVoiceManager();

    public static @Nullable HumanLanguageInterpreter getHLI() {
        return VOICE_MANAGER.getHLI();
    }

    public static @Nullable HumanLanguageInterpreter getHLI(String id) {
        return VOICE_MANAGER.getHLI(id);
    }

    public static Map<String, String> getHLIs() {
        return VOICE_MANAGER.getHLIs().stream().collect(Collectors.toMap(s -> s.getId(), s -> s.getLabel(null)));
    }

    public static @Nullable STTService getSTT() {
        return VOICE_MANAGER.getSTT();
    }

    public static @Nullable STTService getSTT(String id) {
        return VOICE_MANAGER.getSTT(id);
    }

    public static Map<String, String> getSTTs() {
        return VOICE_MANAGER.getSTTs().stream().collect(Collectors.toMap(s -> s.getId(), s -> s.getLabel(null)));
    }

    public static @Nullable TTSService getTTS() {
        return VOICE_MANAGER.getTTS();
    }

    public static @Nullable TTSService getTTS(String id) {
        return VOICE_MANAGER.getTTS(id);
    }

    public static Map<String, String> getTTSs() {
        return VOICE_MANAGER.getTTSs().stream().collect(Collectors.toMap(s -> s.getId(), s -> s.getLabel(null)));
    }

    public static @Nullable VoiceAssistant getVoiceAssistant() {
        Optional<STTService> defaultSTTService = Optional.ofNullable(VOICE_MANAGER.getSTT());

        if (defaultSTTService.isEmpty() && !hasSTTs()) {
            return null;
        }

        final VoiceAssistantOptions options = defaultSTTService.isPresent()
                ? new VoiceAssistantOptions(VOICE_MANAGER.getSTTs(), defaultSTTService.get().getId())
                : new VoiceAssistantOptions(VOICE_MANAGER.getSTTs());

        return new VoiceAssistant(VOICE_ASSISTANT_ID, "openHAB", options);
    }

    public static Boolean hasHLIs() {
        return !VOICE_MANAGER.getHLIs().isEmpty();
    }

    public static Boolean hasSTTs() {
        return !VOICE_MANAGER.getSTTs().isEmpty();
    }

    public static Boolean hasTTSs() {
        return !VOICE_MANAGER.getTTSs().isEmpty();
    }

    public static Boolean containsSTTs(String id) {
        return Optional.ofNullable(VOICE_MANAGER.getSTT(id)).isPresent();
    }

    public static Boolean containsTTSs(String id) {
        return Optional.ofNullable(VOICE_MANAGER.getTTS(id)).isPresent();
    }

    public static org.openhab.core.audio.AudioFormat createOpenhabAudioFormat(AudioConfiguration config) {
        String codec = null;
        Integer bitDepth = 16;
        switch (config.getSampleFormat()) {
            case SampleFormat.I8:
            case SampleFormat.I16:
            case SampleFormat.I32:
                codec = org.openhab.core.audio.AudioFormat.CODEC_PCM_SIGNED;
                break;
            case SampleFormat.U8:
            case SampleFormat.U16:
            case SampleFormat.U32:
                codec = org.openhab.core.audio.AudioFormat.CODEC_PCM_UNSIGNED;
                break;
            case SampleFormat.F32:
                break;
            default:
                break;
        }
        switch (config.getSampleFormat()) {
            case SampleFormat.I8:
            case SampleFormat.U8:
                bitDepth = 8;
                break;
            case SampleFormat.I16:
            case SampleFormat.U16:
                bitDepth = 16;
                break;
            case SampleFormat.I32:
            case SampleFormat.U32:
            case SampleFormat.F32:
                bitDepth = 32;
                break;
            default:
                break;
        }
        return new org.openhab.core.audio.AudioFormat(org.openhab.core.audio.AudioFormat.CONTAINER_NONE, codec, false,
                bitDepth, config.getChannels() * bitDepth * config.getSampleRate(), (long) config.getSampleRate(),
                config.getChannels());
    }

    public static javax.sound.sampled.AudioFormat createJavaxAudioFormat(AudioConfiguration config) {
        Boolean signed = true;
        Integer sampleSizeInBits = 16;

        switch (config.getSampleFormat()) {
            case SampleFormat.I8:
            case SampleFormat.I16:
            case SampleFormat.I32:
                signed = true;
                break;
            case SampleFormat.U8:
            case SampleFormat.U16:
            case SampleFormat.U32:
                signed = false;
                break;
            case SampleFormat.F32:
                break;
            default:
                break;
        }
        switch (config.getSampleFormat()) {
            case SampleFormat.I8:
            case SampleFormat.U8:
                sampleSizeInBits = 8;
                break;
            case SampleFormat.I16:
            case SampleFormat.U16:
                sampleSizeInBits = 16;
                break;
            case SampleFormat.I32:
            case SampleFormat.U32:
            case SampleFormat.F32:
                sampleSizeInBits = 32;
                break;
            default:
                break;
        }
        return new javax.sound.sampled.AudioFormat(config.getSampleRate(), sampleSizeInBits, config.getChannels(),
                signed, false);
    }

    public static AudioStream convertTextToAudio(String text) throws TTSException {
        final Optional<TTSService> service = Optional.ofNullable(VOICE_MANAGER.getTTS());
        final Optional<Voice> voice = Optional.ofNullable(VOICE_MANAGER.getDefaultVoice());
        if (service.isEmpty()) {
            throw new TTSException("No TTS service defined");
        } else if (voice.isEmpty()) {
            throw new TTSException("No voice defined");
        }
        return service.get().synthesize(text, voice.get(), org.openhab.core.audio.AudioFormat.MP3);
    }

    public static String convertAudioToText(AudioStream audioStream, String sstId) {
        return VOICE_MANAGER.transcribe(audioStream, sstId, null);
    }

    public static String interpret(String text) throws InterpretationException {
        return VOICE_MANAGER.interpret(text);
    }
}
