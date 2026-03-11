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

import java.io.ByteArrayInputStream;
import java.util.Optional;

import javax.sound.sampled.AudioInputStream;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.audio.AudioStream;
import org.openhab.core.audio.ByteArrayAudioStream;
import org.openhab.core.voice.STTListener;
import org.openhab.core.voice.VoiceManager;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommandVoiceStart;
import org.openhab.io.ucintegration.internal.uc.message.dto.VoiceSessionData;
import org.osgi.service.component.annotations.Reference;

import com.google.protobuf.ByteString;
import com.unfoldedcircle.integration.UcrIntegrationVoice.AudioConfiguration;
import com.unfoldedcircle.integration.UcrIntegrationVoice.RemoteVoiceBegin;
import com.unfoldedcircle.integration.UcrIntegrationVoice.RemoteVoiceData;

/**
 * handles Voice command sessions
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class VoiceCommandSession {
    private Integer sessionId = 0;
    private VoiceSessionData sessionData = new VoiceSessionData();
    private ByteString storedSamples = ByteString.EMPTY;
    private Optional<AudioConfiguration> audioConfiguration = Optional.empty();

    @Reference
    private final VoiceManager VOICE_MANAGER = UcIntegrationServiceContext.getVoiceManager();

    public void initSession(EntityCommandVoiceStart command) {
        sessionId = command.params.sessionId;
        sessionData = command.params;
        storedSamples = ByteString.EMPTY;
        audioConfiguration = Optional.empty();
    }

    public void startSession(RemoteVoiceBegin begin, STTListener remote) {
        audioConfiguration = Optional.of(begin.getConfiguration());
    }

    public void addSamples(RemoteVoiceData data) {
        storedSamples = storedSamples.concat(data.getSamples());
    }

    public void stopSession() {
        sessionId = 0;
        storedSamples = ByteString.EMPTY;
        audioConfiguration = Optional.empty();
    }

    public @Nullable AudioStream getAudioStream() {
        return audioConfiguration.isPresent()
                ? new ByteArrayAudioStream(storedSamples.toByteArray(),
                        VoiceFunctions.createOpenhabAudioFormat(audioConfiguration.get()))
                : null;
    }

    public @Nullable AudioStream getAudioStreamVolumeAdjusted(Float volume) {
        return audioConfiguration.isPresent()
                ? new ByteArrayAudioStream(adjustVolume(storedSamples.toByteArray(), volume),
                        VoiceFunctions.createOpenhabAudioFormat(audioConfiguration.get()))
                : null;
    }

    public @Nullable AudioInputStream getAudioInputStream() {
        return audioConfiguration.isPresent()
                ? new AudioInputStream(new ByteArrayInputStream(storedSamples.toByteArray()),
                        VoiceFunctions.createJavaxAudioFormat(audioConfiguration.get()), storedSamples.size())
                : null;
    }

    public @Nullable AudioInputStream getAudioInputStreamVolumeAdjusted(Float volume) {

        return audioConfiguration.isPresent()
                ? new AudioInputStream(new ByteArrayInputStream(adjustVolume(storedSamples.toByteArray(), volume)),
                        VoiceFunctions.createJavaxAudioFormat(audioConfiguration.get()), storedSamples.size())
                : null;
    }

    public Integer getSessionId() {
        return sessionId;
    }

    public String getProfileId() {
        return sessionData.profileId;
    }

    public Boolean speechResponseEnabled() {
        return sessionData.speechResponse;
    }

    public long length() {
        return Integer.toUnsignedLong(storedSamples.size());
    }

    /*
     * the code to adjust the voluem is copied from:
     * https://stackoverflow.com/questions/14485873/audio-change-volume-of-samples-in-byte-array
     */
    private byte[] adjustVolume(byte[] audioSamples, float volume) {
        byte[] array = new byte[audioSamples.length];
        for (int i = 0; i < array.length; i += 2) {
            // convert byte pair to int
            short buf1 = audioSamples[i + 1];
            short buf2 = audioSamples[i];

            buf1 = (short) ((buf1 & 0xff) << 8);
            buf2 = (short) (buf2 & 0xff);

            short res = (short) (buf1 | buf2);
            res = (short) (res * volume);

            // convert back
            array[i] = (byte) res;
            array[i + 1] = (byte) (res >> 8);
        }
        return array;
    }
}
