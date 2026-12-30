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
package org.openhab.io.ucintegration.internal.remote;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.eclipse.jetty.websocket.api.RemoteEndpoint;
import org.eclipse.jetty.websocket.api.Session;
import org.openhab.core.audio.AudioStream;
import org.openhab.core.thing.Thing;
import org.openhab.core.voice.STTEvent;
import org.openhab.core.voice.STTListener;
import org.openhab.core.voice.STTService;
import org.openhab.core.voice.SpeechRecognitionErrorEvent;
import org.openhab.core.voice.SpeechRecognitionEvent;
import org.openhab.core.voice.text.InterpretationException;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.monitoring.MonitoredItems;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceCommandResults;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceCommandSession;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.message.dto.AssistantError;
import org.openhab.io.ucintegration.internal.uc.message.dto.AssistantErrorCode;
import org.openhab.io.ucintegration.internal.uc.message.dto.AssistantEvent;
import org.openhab.io.ucintegration.internal.uc.message.dto.AssistantEventType;
import org.openhab.io.ucintegration.internal.uc.message.dto.AssistantSpeechResponse;
import org.openhab.io.ucintegration.internal.uc.message.dto.AssistantTextResponse;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommandVoiceStart;
import org.openhab.io.ucintegration.internal.uc.message.event.AssistantEventEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.unfoldedcircle.integration.UcrIntegrationVoice.IntegrationMessage;

/**
 * class with UC remote specific data
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RemoteHandler implements STTListener {
    private final Logger logger = LoggerFactory.getLogger(RemoteHandler.class);

    private boolean standbyMode = false;
    private HashMap<String, EntityType> subscribeEntities = new HashMap<>();
    private String hostname = "";
    private Optional<Session> activeSession = Optional.empty();
    private Optional<Thing> remote = Optional.empty();
    private LinkedList<String> archivedEvents = new LinkedList<>();
    private VoiceCommandSession voiceCommands = new VoiceCommandSession();

    public RemoteHandler(Thing remote) {
        this.remote = Optional.of(remote);
        hostname = new RemoteConfig(remote).hostname;
    }

    public RemoteHandler(String ip) {
        hostname = ip;
        setThing();
    }

    public RemoteHandler(Session session) {
        activeSession = Optional.of(session);
        hostname = session.getRemoteAddress().getHostString();
        setThing();
    }

    public String getId() {
        return hostname;
    }

    public String getLabel() {
        String label = null;
        if (remote.isPresent()) {
            label = remote.get().getLabel();
        }
        return Objects.requireNonNullElse(label, hostname);
    }

    public @Nullable Thing getThing() {
        return remote.isPresent() ? remote.get() : null;
    }

    private void setThing() {
        Optional.ofNullable(RemoteFactory.getRemote(hostname))
                .ifPresent(r -> remote = Optional.ofNullable(r.getThing()));
    }

    public void setSubcribeEntities(List<String> entities) {
        // only process known entities
        final List<String> knownEntities = entities.stream().filter(s -> MappingRegistry.keySet().contains(s)).toList();

        // remove all entities not on known entity list
        MonitoredItems.removeItems(getId(),
                subscribeEntities.keySet().stream().filter(s -> !knownEntities.contains(s)).toList());

        MonitoredItems.addItems(getId(), knownEntities);
        subscribeEntities.clear();
        for (String entity : knownEntities) {
            final Entity subscribeEntity = MappingRegistry.getEntity(entity);
            if (Objects.nonNull(subscribeEntity)) {
                subscribeEntities.put(entity, subscribeEntity.entityType);
            }
        }
    }

    public Map<String, EntityType> getSubcribeEntities() {
        return subscribeEntities;
    }

    public Set<String> getSubcribeEntityKeys() {
        return subscribeEntities.keySet();
    }

    public void setStandbyMode(boolean standbyMode) {
        if (!standbyMode && !archivedEvents.isEmpty()) {
            for (String string : archivedEvents) {
                sendMessage(string);
            }
        }
        archivedEvents.clear();
        this.standbyMode = standbyMode;
    }

    public @Nullable Session getActiveSession() {
        return activeSession.isPresent() ? activeSession.get() : null;
    }

    public boolean hasActiveSession() {
        return activeSession.isPresent() ? activeSession.get().isOpen() : false;
    }

    public void setActiveSession(Session session) {
        activeSession = Optional.of(session);
    }

    public boolean inStandbyMode() {
        return standbyMode;
    }

    public boolean sendMessage(String messageJson, boolean archive) {
        if (!standbyMode) {
            return sendMessage(messageJson);
        } else if (archive) {
            archivedEvents.addLast(messageJson);
            return true;
        } else {
            return false;
        }
    }

    public boolean sendMessage(String messageJson) {
        if (activeSession.isEmpty()) {
            return false;
        }
        final RemoteEndpoint remote = activeSession.get().getRemote();
        logger.debug("Send to {} message {}", activeSession.get().getRemoteAddress().getHostString(), messageJson);

        try {
            remote.sendString(messageJson);
        } catch (IOException e) {
            logger.warn("{} encountered an error while sending message {}",
                    activeSession.get().getRemoteAddress().toString(), messageJson, e);
            return false;
        }
        return true;
    }

    public String getRemoteAddress() {
        return activeSession.isPresent() ? activeSession.get().getRemoteAddress().toString() : "0.0.0.0";
    }

    public String getApiKey() {
        return remote.isPresent() ? new RemoteConfig(remote.get()).apikey : "";
    }

    public Boolean hasApiKey() {
        return remote.isPresent() ? !new RemoteConfig(remote.get()).apikey.isEmpty() : false;
    }

    public void startVoiceCommand(EntityCommandVoiceStart command) {
        voiceCommands.initSession(command);
        logger.debug("Init voice command session");
    }

    public void processIntegrationMessage(IntegrationMessage msg) {
        if (msg.hasVoiceBegin()) {
            voiceCommands.startSession(msg.getVoiceBegin(), this);
            logger.debug("Starting voice command session");
        } else if (msg.hasVoiceData()) {
            voiceCommands.addSamples(msg.getVoiceData());
        } else if (msg.hasVoiceEnd()) {
            logger.debug("Starting voice command recognition");
            final Optional<AudioStream> audio = Optional.ofNullable(voiceCommands.getAudioStreamVolumeAdjusted(32f));
            final Optional<STTService> service = Optional
                    .ofNullable(VoiceFunctions.getSTT(voiceCommands.getProfileId()));
            if (service.isPresent() && audio.isPresent()) {
                try {
                    // received object not used
                    // STTServiceHandle serviceHandle =
                    service.get().recognize((STTListener) this, audio.get(), Locale.getDefault(), Set.of());
                } catch (Exception e) {
                    logger.error("Service voice recognition error: {}", e.getMessage());
                }
            }
        }
    }

    @Override
    public void sttEventReceived(STTEvent sttEvent) {
        final AssistantEvent assistantEventData = new AssistantEvent(voiceCommands.getSessionId());
        if (sttEvent instanceof SpeechRecognitionEvent) {
            SpeechRecognitionEvent speechRecognitionEvent = (SpeechRecognitionEvent) sttEvent;
            logger.debug("Received recognition result: {}", speechRecognitionEvent.getTranscript());
            try {
                VoiceFunctions.interpret(speechRecognitionEvent.getTranscript());
                final Long resultId = VoiceCommandResults
                        .storeVoiceCommandResult(speechRecognitionEvent.getTranscript());
                if (VoiceFunctions.hasTTSs() && voiceCommands.speechResponseEnabled()) {
                    assistantEventData.type = AssistantEventType.SPEECH_RESPONSE;
                    assistantEventData.data = new AssistantSpeechResponse(resultId);
                } else {
                    assistantEventData.type = AssistantEventType.TEXT_RESPONSE;
                    assistantEventData.data = new AssistantTextResponse(speechRecognitionEvent.getTranscript());
                }
            } catch (InterpretationException e) {
                assistantEventData.type = AssistantEventType.ERROR;
                assistantEventData.data = new AssistantTextResponse(
                        Objects.requireNonNullElse(e.getMessage(), "There was an interpretation error"));
            }
            sendMessage(new AssistantEventEvent(assistantEventData).toJson());
            sendMessage(new AssistantEventEvent(
                    new AssistantEvent(voiceCommands.getSessionId(), AssistantEventType.FINISHED)).toJson());
            voiceCommands.stopSession();
        } else if (sttEvent instanceof SpeechRecognitionErrorEvent) {
            final SpeechRecognitionErrorEvent speechRecognitionErrorEvent = (SpeechRecognitionErrorEvent) sttEvent;
            assistantEventData.type = AssistantEventType.ERROR;
            assistantEventData.data = new AssistantError(AssistantErrorCode.NO_TEXT_RECOGNIZED,
                    speechRecognitionErrorEvent.getMessage());
            sendMessage(new AssistantEventEvent(assistantEventData).toJson());
            logger.debug("Received Speech recognition error: {}", speechRecognitionErrorEvent.getMessage());
            voiceCommands.stopSession();
        }
    }
}
