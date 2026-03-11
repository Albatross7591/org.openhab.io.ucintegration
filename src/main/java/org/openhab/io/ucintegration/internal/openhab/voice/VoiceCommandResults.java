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

import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;

import javax.servlet.http.HttpServletResponse;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.audio.AudioStream;
import org.openhab.core.voice.TTSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Stores text to audio results
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class VoiceCommandResults {
    private static HashMap<Long, String> sessionResult = new HashMap<>();
    private static final AtomicLong INSTANCE_COUNTER = new AtomicLong();
    private static final Logger LOGGER = LoggerFactory.getLogger(VoiceCommandResults.class);

    public static void serveResultInAudio(Long id, HttpServletResponse response) {
        String text = sessionResult.getOrDefault(id, "");
        try {
            AudioStream inputStream = VoiceFunctions.convertTextToAudio(text);
            inputStream.transferTo(response.getOutputStream());
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("Voice Command: Unable to read from audiostream!", e);
        } catch (TTSException e) {
            LOGGER.warn("Voice Command: TTS Exception", e);
        }
    }

    public static Long storeVoiceCommandResult(String result) {
        final Long newId = INSTANCE_COUNTER.incrementAndGet();
        sessionResult.put(newId, result);
        return newId;
    }
}
