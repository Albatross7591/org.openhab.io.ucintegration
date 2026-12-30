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
package org.openhab.io.ucintegration.internal.uc.entity;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.settings.page.Templates;
import org.openhab.io.ucintegration.internal.uc.entity.button.Button;
import org.openhab.io.ucintegration.internal.uc.entity.climate.Climate;
import org.openhab.io.ucintegration.internal.uc.entity.cover.Cover;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitter;
import org.openhab.io.ucintegration.internal.uc.entity.light.Light;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.Mediaplayer;
import org.openhab.io.ucintegration.internal.uc.entity.number.Number;
import org.openhab.io.ucintegration.internal.uc.entity.remote.Remote;
import org.openhab.io.ucintegration.internal.uc.entity.select.Select;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.Sensor;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.Switch;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistant;
import org.openhab.io.ucintegration.internal.uc.entity.webview.Webview;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * all entity types
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum EntityType implements EnumWithDescriptionAndIcon {
    BUTTON("button", "button", Button.class, "Button", Templates.Icons.ENTITY_BUTTON),
    CLIMATE("climate", "climate", Climate.class, "Climate", Templates.Icons.ENTITY_CLIMATE),
    COVER("cover", "cover", Cover.class, "Cover", Templates.Icons.ENTITY_COVER),
    IR_EMITTER("iremitter", "ir_emitter", IrEmitter.class, "IR Emitter", Templates.Icons.ENTITY_IR_EMITTER),
    LIGHT("light", "light", Light.class, "Light", Templates.Icons.ENTITY_LIGHT),
    MEDIA_PLAYER("mediaplayer", "media_player", Mediaplayer.class, "Mediaplayer", Templates.Icons.ENTITY_MEDIAPLAYER),
    NUMBER("number", "number", Number.class, "Number", Templates.Icons.ENTITY_NUMBER),
    REMOTE("remote", "remote", Remote.class, "Remote", Templates.Icons.ENTITY_REMOTE),
    SENSOR("sensor", "sensor", Sensor.class, "Sensor", Templates.Icons.ENTITY_SENSOR),
    SELECT("select", "select", Select.class, "Select", Templates.Icons.ENTITY_SELECT),
    SWITCH("switch", "switch", Switch.class, "Switch", Templates.Icons.ENTITY_SWITCH),
    VOICE_ASSISTANT("voiceassistant", "voice_assistant", VoiceAssistant.class, "Voice Assistant",
            Templates.Icons.ENTITY_VOICEASSISTANT),
    WEBVIEW("webview", "webview", Webview.class, "Webview", Templates.Icons.ENTITY_WEBVIEW),
    ENTITY("entity", "entity", Entity.class, "Entity", Templates.Icons.QUESTION),
    EMPTY("empty", "empty", Entity.class, "Empty", Templates.Icons.QUESTION),
    // LIBRARY("library", "library"), // TODO solution for mediabrowser?
    OTHER("other", "other", Entity.class, "Select entitytype", Templates.Icons.QUESTION);

    private final String id;
    private final String text;
    private Class<? extends Entity> itemClass;
    private final String description;
    private final String icon;

    private EntityType(final String id, final String text, Class<? extends Entity> itemClass, final String description,
            final String icon) {
        this.id = id;
        this.text = text;
        this.itemClass = itemClass;
        this.description = description;
        this.icon = icon;
    }

    public static EntityType parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return OTHER;
        }
        for (EntityType enm : EntityType.values()) {
            if (text.trim().equalsIgnoreCase(enm.text) || text.replace(" ", "").replace("_", "")
                    .equalsIgnoreCase(enm.text.replace(" ", "").replace("_", ""))) {
                return enm;
            }
        }

        return OTHER;
    }

    public static EntityType parseId(@Nullable final String id) {
        if (Objects.isNull(id) || id.isEmpty()) {
            return OTHER;
        }
        for (EntityType enm : EntityType.values()) {
            if (id.equalsIgnoreCase(enm.id)) {
                return enm;
            }
        }

        return OTHER;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return text;
    }

    public String toTitleCase() {
        return Utils.toTitleCase(text.replace("_", " "));
    }

    public String getDescription() {
        return description;
    }

    public Class<? extends Entity> getEntityClass() {
        return itemClass;
    }

    public String getIcon() {
        return icon;
    }
}
