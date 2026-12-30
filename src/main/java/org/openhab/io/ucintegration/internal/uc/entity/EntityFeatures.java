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

import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * all features used by entities
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum EntityFeatures implements EnumWithDescription {
    ON_OFF("on_off", "On / Off"),
    TOGGLE("toggle", "On / Off toggle"),
    DIM("dim", "Dim light"),
    COLOR("color", "Color light"),
    COLOR_TEMPERATURE("color_temperature", "Color temperature"),
    PRESS("press", "Press"),
    HEAT("heat", "Heat"),
    COOL("cool", "Cool"),
    CURRENT_TEMPERATURE("current_temperature", "Current temperature (cold/warm)"),
    TARGET_TEMPERATURE("target_temperature", "Target temperature"),
    TARGET_TEMPERATURE_RANGE("target_temperature_range", "Target temperature range"),
    FAN("fan", "Fan"),
    VOLUME("volume", "Volume percentage"),
    VOLUME_UP_DOWN("volume_up_down", "Volume Up / Down"),
    MUTE_TOGGLE("mute_toggle", "Mute toggle"),
    MUTE("mute", "Mute"),
    UNMUTE("unmute", "Unmute"),
    PLAY_PAUSE("play_pause", "Play / Pause"),
    STOP("stop", "Stop"),
    PREVIOUS("previous", "Previous"),
    NEXT("next", "Next"),
    FAST_FORWARD("fast_forward", "Fast Forward"),
    REWIND("rewind", "Rewind"),
    REPEAT("repeat", "Repeat"),
    SHUFFLE("shuffle", "Shuffle"),
    SEEK("seek", "Seek to position"),
    MEDIA_POSITION("media_position", "Media position"),
    MEDIA_DURATION("media_duration", "Media duration"),
    MEDIA_TITLE("media_title", "Media title"),
    MEDIA_ARTIST("media_artist", "Media artist"),
    MEDIA_ALBUM("media_album", "Media album"),
    MEDIA_IMAGE_URL("media_image_url", "Media image (url or image)"),
    MEDIA_TYPE("media_type", "Media type"),
    DPAD("dpad", "Navigation (up/down/left/right/enter)"),
    NUMPAD("numpad", "Numberpad (0 ... 9"),
    HOME("home", "Home"),
    MENU("menu", "Menu"),
    CONTEXT_MENU("context_menu", "Context menu"),
    GUIDE("guide", "Guide"),
    INFO("info", "Info"),
    COLOR_BUTTONS("color_buttons", "Color buttons (red/green/yellow/blue)"),
    CHANNEL_SWITCHER("channel_switcher", "Channel switcher (up/down)"),
    SELECT_SOURCE("select_source", "Source"),
    SELECT_SOUND_MODE("select_sound_mode", "Sound mode"),
    EJECT("eject", "Eject"),
    OPEN_CLOSE("open_close", " Open / Close"),
    AUDIO_TRACK("audio_track", "Audio track"),
    SUBTITLE("subtitle", "Subtitle"),
    RECORD("record", "Record"),
    SETTINGS("settings", "Settings"),
    PLAY_MEDIA("play_media", "Play media"),
    PLAY_MEDIA_ACTION("play_media_action", "Supports the play_media action parameter to either play or enqueue"),
    CLEAR_PLAYLIST("clear_playlist", "Clear playlist"),
    BROWSE_MEDIA("browse_media", "Browse media"),
    SEARCH_MEDIA("search_media", "Search media"),
    SEARCH_MEDIA_CLASSES("search_media_classes", "Provides a list of media classes as filter for searches"),
    OPEN("open", "Open"),
    CLOSE("close", "Close"),
    POSITION("position", "Position"),
    TILT("tilt", "Tilt"),
    TILT_STOP("tilt_stop", "Tilt stop"),
    TILT_POSITION("tilt_position", "Tilt position"),
    SEND_CMD("send_cmd", " Send command"),
    SEND_IR("send_ir", "Send IR"),
    LEARN_IR("learn_ir", "Learn IR"),
    TRANSCRIPTION("transcription", "Speech to text response of the transcribed voice command"),
    RESPONSE_TEXT("response_text", "Textual response of the performed action"),
    RESPONSE_SPEECH("response_speech", "Voice response of the performed action"),
    VALUE("value", "Value"),
    TRANSITION("transition",
            "The device supports a transition time to reach a new value: duration parameter of the set_value command"),

    NONE("", "");

    private final String text;
    private final String description;

    private EntityFeatures(final String text, final String description) {
        this.text = text;
        this.description = description;
    }

    public static EntityFeatures parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (EntityFeatures enm : EntityFeatures.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }

        return NONE;
    }

    public static Boolean hasFeatureMatches(MappingData mappingData, String command) {
        return hasFeatureMatches(mappingData.mappedMetadata().getEntityFeatures(),
                EntityCommands.parse(command).getFeatures());
    }

    public static Boolean hasFeatureMatches(MappingData mappingData, Set<EntityFeatures> features) {
        return hasFeatureMatches(mappingData.mappedMetadata().getEntityFeatures(), features);
    }

    public static Boolean hasFeatureMatches(EnumSet<EntityFeatures> list1, Set<EntityFeatures> list2) {
        if (list1.isEmpty() || list2.isEmpty()) {
            return false;
        }
        return hasFeatureMatches(list1, EnumSet.copyOf(list2));
    }

    public static Boolean hasFeatureMatches(EnumSet<EntityFeatures> list1, EnumSet<EntityFeatures> list2) {
        EnumSet<EntityFeatures> cloneList1 = list1.clone();
        EnumSet<EntityFeatures> cloneList2 = list2.clone();
        if (cloneList1.isEmpty() || cloneList2.isEmpty()) {
            return false;
        }
        cloneList1.retainAll(cloneList2);
        return !cloneList1.isEmpty();
    }

    public static Boolean hasFeatureMatches(EntityFeatures feature, EnumSet<EntityFeatures> list) {
        return list.isEmpty() ? false : list.contains(feature);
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

    public String getTemplateFeatureText() {
        return String.format("feature_%s", text);
    }

    public String getTemplateVisibleTag() {
        return String.format("feature_%sVisible", text);
    }
}
