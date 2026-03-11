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

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.StringItem;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * Entity Button (serialize/deserialize json use only)
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class VoiceAssistant extends Entity {
    public @Nullable VoiceAssistantOptions options;

    public VoiceAssistant() {
        entityType = EntityType.VOICE_ASSISTANT;
    }

    private VoiceAssistant(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
    }

    public VoiceAssistant(String id, String name, VoiceAssistantOptions options) {
        this();
        entityId = id;
        this.name.putAll(Utils.setLanguageText(name));
        this.features.add(EntityFeatures.TRANSCRIPTION);
        this.features.add(EntityFeatures.RESPONSE_TEXT);
        if (VoiceFunctions.hasTTSs()) {
            this.features.add(EntityFeatures.RESPONSE_SPEECH);
        }
        this.options = options;
    }

    public VoiceAssistant(GroupItem item) {
        this((Item) item);
    }

    public VoiceAssistant(StringItem item) {
        this((Item) item);
    }
}
