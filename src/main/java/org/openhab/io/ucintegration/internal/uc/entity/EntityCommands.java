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

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.library.types.NextPreviousType;
import org.openhab.core.library.types.OnOffType;
import org.openhab.core.library.types.OpenClosedType;
import org.openhab.core.library.types.PercentType;
import org.openhab.core.library.types.PlayPauseType;
import org.openhab.core.library.types.RewindFastforwardType;
import org.openhab.core.library.types.StopMoveType;
import org.openhab.core.library.types.StringType;
import org.openhab.core.library.types.UpDownType;
import org.openhab.core.types.Command;
import org.openhab.core.types.State;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.mapping.MappingState;
import org.openhab.io.ucintegration.internal.mapping.Mappings;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataConfigKeys;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerCommandType;

/**
 * Commands received form UC remotes with mapping to OH Items (Call, Contact, DateTime, Group, Image, Location items are
 * ignored and must be processed seperately )
 * 
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum EntityCommands {
    // text, EntityFeatures, ColorItem, DimmerItem, NumberItem, PlayerItem, Rollershutter, StringItem, SwitchItem,
    // Toggle commands
    PUSH("push", EntityFeatures.PRESS, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            Map.of(OnOffType.class, List.of(OnOffType.ON, OnOffType.OFF), PlayPauseType.class,
                    List.of(PlayPauseType.PLAY, PlayPauseType.PAUSE))),
    ON("on", EntityFeatures.ON_OFF, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            OnOffType.ON, EntityCommandType.NONE, OnOffType.ON, OnOffType.ON, Map.of()),
    OFF("off", EntityFeatures.ON_OFF, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            OnOffType.OFF, EntityCommandType.NONE, OnOffType.OFF, OnOffType.OFF, Map.of()),
    TOGGLE("toggle", EntityFeatures.TOGGLE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            Map.of(OnOffType.class, List.of(OnOffType.ON, OnOffType.OFF), PercentType.class,
                    List.of(PercentType.ZERO, PercentType.HUNDRED), PlayPauseType.class,
                    List.of(PlayPauseType.PLAY, PlayPauseType.PAUSE))),
    HVAC_MODE("hvac_mode", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    TARGET_TEMPERATURE("target_temperature", EntityFeatures.TARGET_TEMPERATURE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    TARGET_TEMPERATURE_RANGE("target_temperature_range", EntityFeatures.TARGET_TEMPERATURE_RANGE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    FAN_MOD("fan_mod", EntityFeatures.FAN, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    OPEN("open", EntityFeatures.OPEN, EntityCommandType.NONE, PercentType.HUNDRED, PercentType.HUNDRED,
            EntityCommandType.NONE, UpDownType.UP, OpenClosedType.OPEN, OnOffType.ON, Map.of()),
    CLOSE("close", EntityFeatures.CLOSE, EntityCommandType.NONE, PercentType.ZERO, PercentType.ZERO,
            EntityCommandType.NONE, UpDownType.DOWN, OpenClosedType.CLOSED, OnOffType.OFF, Map.of()),
    STOP("stop", EntityFeatures.STOP, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, StopMoveType.STOP, StopMoveType.STOP, OnOffType.ON, Map.of()),
    POSITION("position", EntityFeatures.POSITION, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of()),
    TILT("tilt", EntityFeatures.TILT_POSITION, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    TILT_UP("tilt_up", EntityFeatures.TILT, EntityCommandType.NONE, PercentType.HUNDRED, EntityCommandType.NONE,
            EntityCommandType.NONE, UpDownType.UP, UpDownType.UP, EntityCommandType.NONE, Map.of()),
    TILT_DOWN("tilt_down", EntityFeatures.TILT, EntityCommandType.NONE, PercentType.ZERO, EntityCommandType.NONE,
            EntityCommandType.NONE, UpDownType.DOWN, UpDownType.DOWN, EntityCommandType.NONE, Map.of()),
    TILT_STOP("tilt_stop", EntityFeatures.TILT_STOP, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, StopMoveType.STOP, StopMoveType.STOP,
            EntityCommandType.NONE, Map.of()),
    PLAY_PAUSE("play_pause", EntityFeatures.PLAY_PAUSE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE,
            Map.of(PlayPauseType.class, List.of(PlayPauseType.PLAY, PlayPauseType.PAUSE), OnOffType.class,
                    List.of(OnOffType.ON, OnOffType.OFF), RewindFastforwardType.class,
                    List.of(PlayPauseType.PLAY, PlayPauseType.PLAY))), // when fastforward or rewind type then play->
                                                                       // play
    PREVIOUS("previous", EntityFeatures.PREVIOUS, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, NextPreviousType.PREVIOUS, EntityCommandType.NONE, NextPreviousType.PREVIOUS,
            EntityCommandType.NONE, Map.of()),
    NEXT("next", EntityFeatures.NEXT, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            NextPreviousType.NEXT, EntityCommandType.NONE, NextPreviousType.NEXT, EntityCommandType.NONE, Map.of()),
    FAST_FORWARD("fast_forward", EntityFeatures.FAST_FORWARD, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, RewindFastforwardType.FASTFORWARD, EntityCommandType.NONE,
            RewindFastforwardType.FASTFORWARD, EntityCommandType.NONE, Map.of()),
    REWIND("rewind", EntityFeatures.REWIND, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            RewindFastforwardType.REWIND, EntityCommandType.NONE, RewindFastforwardType.REWIND, EntityCommandType.NONE,
            Map.of()),
    SEEK("seek", EntityFeatures.SEEK, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    VOLUME("volume", EntityFeatures.VOLUME, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    // IncreaseDecreaseType.INCREASE and IncreaseDecreaseType.DECREASE removed from DimmerItem (to use custom volume
    // steps)
    VOLUME_UP("volume_up", Set.of(EntityFeatures.VOLUME, EntityFeatures.VOLUME_UP_DOWN), EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            MediaplayerCommandType.VOLUME_UP, EntityCommandType.NONE, Map.of()),
    VOLUME_DOWN("volume_down", Set.of(EntityFeatures.VOLUME, EntityFeatures.VOLUME_UP_DOWN), EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            MediaplayerCommandType.VOLUME_DOWN, EntityCommandType.NONE, Map.of()),
    MUTE_TOGGLE("mute_toggle", EntityFeatures.MUTE_TOGGLE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of(OnOffType.class, List.of(OnOffType.ON, OnOffType.OFF))),
    MUTE("mute", EntityFeatures.MUTE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.MUTE, OnOffType.ON, Map.of()),
    UNMUTE("unmute", EntityFeatures.UNMUTE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.UNMUTE, OnOffType.OFF, Map.of()),
    REPEAT("repeat", EntityFeatures.REPEAT, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.REPEAT, EntityCommandType.NONE,
            Map.of(OnOffType.class, List.of(OnOffType.ON, OnOffType.OFF))),
    SHUFFLE("shuffle", EntityFeatures.SHUFFLE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.SHUFFLE, EntityCommandType.NONE,
            Map.of(OnOffType.class, List.of(OnOffType.ON, OnOffType.OFF))),
    CHANNEL_UP("channel_up", EntityFeatures.CHANNEL_SWITCHER, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.CHANNEL_UP,
            EntityCommandType.NONE, Map.of()),
    CHANNEL_DOWN("channel_down", EntityFeatures.CHANNEL_SWITCHER, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.CHANNEL_DOWN,
            EntityCommandType.NONE, Map.of()),
    CURSOR_UP("cursor_up", EntityFeatures.DPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.CURSOR_UP, EntityCommandType.NONE,
            Map.of()),
    CURSOR_DOWN("cursor_down", EntityFeatures.DPAD, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.CURSOR_DOWN,
            EntityCommandType.NONE, Map.of()),
    CURSOR_LEFT("cursor_left", EntityFeatures.DPAD, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.CURSOR_LEFT,
            EntityCommandType.NONE, Map.of()),
    CURSOR_RIGHT("cursor_right", EntityFeatures.DPAD, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.CURSOR_RIGHT,
            EntityCommandType.NONE, Map.of()),
    CURSOR_ENTER("cursor_enter", EntityFeatures.DPAD, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.CURSOR_ENTER,
            EntityCommandType.NONE, Map.of()),
    DIGIT_0("digit_0", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_0, EntityCommandType.NONE,
            Map.of()),
    DIGIT_1("digit_1", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_1, EntityCommandType.NONE,
            Map.of()),
    DIGIT_2("digit_2", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_2, EntityCommandType.NONE,
            Map.of()),
    DIGIT_3("digit_3", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_3, EntityCommandType.NONE,
            Map.of()),
    DIGIT_4("digit_4", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_4, EntityCommandType.NONE,
            Map.of()),
    DIGIT_5("digit_5", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_5, EntityCommandType.NONE,
            Map.of()),
    DIGIT_6("digit_6", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_6, EntityCommandType.NONE,
            Map.of()),
    DIGIT_7("digit_7", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_7, EntityCommandType.NONE,
            Map.of()),
    DIGIT_8("digit_8", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_8, EntityCommandType.NONE,
            Map.of()),
    DIGIT_9("digit_9", EntityFeatures.NUMPAD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.DIGIT_9, EntityCommandType.NONE,
            Map.of()),
    FUNCTION_RED("function_red", EntityFeatures.COLOR_BUTTONS, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.FUNCTION_RED,
            EntityCommandType.NONE, Map.of()),
    FUNCTION_GREEN("function_green", EntityFeatures.COLOR_BUTTONS, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            MediaplayerCommandType.FUNCTION_GREEN, EntityCommandType.NONE, Map.of()),
    FUNCTION_YELLOW("function_yellow", EntityFeatures.COLOR_BUTTONS, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            MediaplayerCommandType.FUNCTION_YELLOW, EntityCommandType.NONE, Map.of()),
    FUNCTION_BLUE("function_blue", EntityFeatures.COLOR_BUTTONS, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            MediaplayerCommandType.FUNCTION_BLUE, EntityCommandType.NONE, Map.of()),
    HOME("home", EntityFeatures.HOME, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.HOME, EntityCommandType.NONE,
            Map.of()),
    MENU("menu", EntityFeatures.MENU, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.MENU, EntityCommandType.NONE,
            Map.of()),
    CONTEXT_MENU("context_menu", EntityFeatures.CONTEXT_MENU, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.CONTEXT_MENU,
            EntityCommandType.NONE, Map.of()),
    GUIDE("guide", EntityFeatures.GUIDE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.GUIDE, EntityCommandType.NONE,
            Map.of()),
    INFO("info", EntityFeatures.INFO, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.INFO, EntityCommandType.NONE,
            Map.of()),
    BACK("back", Set.of(EntityFeatures.GUIDE, EntityFeatures.HOME, EntityFeatures.INFO), EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            MediaplayerCommandType.BACK, EntityCommandType.NONE, Map.of()),
    SELECT_SOURCE("select_source", EntityFeatures.SELECT_SOURCE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of()),
    SELECT_SOUND_MODE("select_sound_mode", EntityFeatures.SELECT_SOUND_MODE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    RECORD("record", EntityFeatures.RECORD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.RECORD, EntityCommandType.NONE,
            Map.of()),
    MY_RECORDINGS("my_recordings", EntityFeatures.RECORD, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of()),
    LIVE("live", EntityFeatures.RECORD, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    EJECT("eject", EntityFeatures.EJECT, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.EJECT, EntityCommandType.NONE,
            Map.of()),
    OPEN_CLOSE("open_close", EntityFeatures.OPEN_CLOSE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of(OpenClosedType.class, List.of(OpenClosedType.OPEN, OpenClosedType.CLOSED))),
    AUDIO_TRACK("audio_track", EntityFeatures.AUDIO_TRACK, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.AUDIO_TRACK,
            EntityCommandType.NONE, Map.of()),
    SUBTITLE("subtitle", EntityFeatures.SUBTITLE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.SUBTITLE,
            EntityCommandType.NONE, Map.of()),
    SEARCH("search", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.SEARCH, EntityCommandType.NONE,
            Map.of()),
    SETTINGS("settings", EntityFeatures.SETTINGS, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.SETTINGS,
            EntityCommandType.NONE, Map.of()),
    PLAY_MEDIA("play_media", EntityFeatures.PLAY_MEDIA, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, MediaplayerCommandType.PLAY_MEDIA,
            EntityCommandType.NONE, Map.of()),
    CLEAR_PLAYLIST("clear_playlist", EntityFeatures.CLEAR_PLAYLIST, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            MediaplayerCommandType.CLEAR_PLAYLIST, EntityCommandType.NONE, Map.of()),
    SEND_CMD("send_cmd", EntityFeatures.SEND_CMD, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of()),
    SEND_CMD_SEQUENCE("send_cmd_sequence", EntityFeatures.SEND_CMD, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of()),
    SEND_IR("send_ir", EntityFeatures.SEND_IR, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    STOP_IR("stop_ir", EntityFeatures.SEND_IR, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommands.STOP, EntityCommandType.NONE, Map.of()),
    START_LEARN("start_learn", EntityFeatures.LEARN_IR, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of()),
    STOP_LEARN("stop_learn", EntityFeatures.LEARN_IR, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommands.STOP,
            EntityCommandType.NONE, Map.of()),
    VOICE_START("voice_start", EntityFeatures.TRANSCRIPTION, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, Map.of()),
    SELECT_OPTION("select_option", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    SELECT_FIRST("select_first", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    SELECT_LAST("select_last", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    SELECT_NEXT("select_next", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    SELECT_PREVIOUS("select_previous", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    // text, EntityFeatures, ColorItem, DimmerItem, NumberItem, PlayerItem, Rollershutter, StringItem, SwitchItem,
    // Toggle commands

    SET_VALUE("set_value", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    INCREMENT("increment", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    DECREMENT("decrement", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    // different OPEN command for webview necessary?
    // OPEN("open", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
    // EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    RELOAD("reload", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    CLEAR_CACHE("clear_cache", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),
    CLEAR_DATA("clear_data", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of()),

    NONE("", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of());

    private static final Map<Command, Command> INVERT_COMMAND = Map.of(OnOffType.ON, OnOffType.OFF, OnOffType.OFF,
            OnOffType.ON, UpDownType.UP, UpDownType.DOWN, UpDownType.DOWN, UpDownType.UP, PercentType.ZERO,
            PercentType.HUNDRED, PercentType.HUNDRED, PercentType.ZERO);

    private final String text;
    private final Set<EntityFeatures> featuresItem;
    private final @Nullable Command colorItem;
    private final @Nullable Command dimmerItem;
    private final @Nullable Command numberItem;
    private final @Nullable Command playerItem;
    private final @Nullable Command rollershutter;
    private final @Nullable Command stringItem;
    private final @Nullable Command switchItem;
    private final @Nullable Map<Class<?>, List<Command>> toggleItem;

    private EntityCommands(final String text, Set<EntityFeatures> featuresItem, final Command colorItem,
            final Command dimmerItem, final Command numberItem, final Command playerItem, final Command rollershutter,
            final Object stringItem, final Command switchItem, final Map<Class<?>, List<Command>> toggleItem) {
        this.text = text;
        this.featuresItem = featuresItem;
        // convert empty commands to null values (using null instead of EntityCommandType.NONE gives
        // java.lang.NoClassDefFoundError )
        this.colorItem = !colorItem.equals(EntityCommandType.NONE) ? colorItem : null;
        this.dimmerItem = !dimmerItem.equals(EntityCommandType.NONE) ? dimmerItem : null;
        this.numberItem = !numberItem.equals(EntityCommandType.NONE) ? numberItem : null;
        this.playerItem = !playerItem.equals(EntityCommandType.NONE) ? playerItem : null;
        this.rollershutter = !rollershutter.equals(EntityCommandType.NONE) ? rollershutter : null;
        this.stringItem = !stringItem.equals(EntityCommandType.NONE) ? new StringType(stringItem.toString()) : null;
        this.switchItem = !switchItem.equals(EntityCommandType.NONE) ? switchItem : null;
        this.toggleItem = !toggleItem.isEmpty() ? toggleItem : null;
    }

    private EntityCommands(final String text, final EntityFeatures featureItem, final Command colorItem,
            final Command dimmerItem, final Command numberItem, final Command playerItem, final Command rollershutter,
            final Object stringItem, final Command switchItem, final Map<Class<?>, List<Command>> toggleItem) {
        this(text, Set.of(featureItem), colorItem, dimmerItem, numberItem, playerItem, rollershutter, stringItem,
                switchItem, toggleItem);
    }

    public static EntityCommands parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (EntityCommands enm : EntityCommands.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }

        return NONE;
    }

    public Boolean hasCommandMapping(MappingBase mappingBase) {
        return (Objects.nonNull(getCommandMapping(mappingBase)));
    }

    public @Nullable Command getCommandMapping(MappingBase mappingBase) {
        return getCommandMapping(mappingBase, Boolean
                .valueOf(mappingBase.mappedMetadata().getConfigSettingOrDefault(MetadataConfigKeys.INVERT, "false")));
    }

    @SuppressWarnings("null")
    public @Nullable Command getCommandMapping(MappingBase mappingBase, Boolean invert) {
        // check default and extra feature(s) with required feature for command (at least one match)
        if (getFeatures().stream().filter(f -> mappingBase.mappedMetadata().getEntityFeatures().contains(f)
                || (Mappings.contains(mappingBase.mappedMetadata().getEntityType(), f))).count() == 0) {
            return null;
        }
        // is command Toggle type?
        if (Objects.nonNull(toggleItem)) {
            State state;
            if (mappingBase.mappedMetadata().isGroup()) {
                state = MappingState.getState(mappingBase.getId()).getState();
            } else {
                state = mappingBase.mappedItem().getItem().getState();
            }
            // if not matching command class is found, continue with normal command matching
            final List<Command> toggleCommands = toggleItem.get(state.getClass());
            if (Objects.nonNull(toggleCommands)) {
                if (state.equals((State) toggleCommands.get(0))) {
                    return toggleCommands.get(1);
                } else {
                    return toggleCommands.get(0);
                }
            }
        }

        if (mappingBase.mappedItem().isCallItem()) {
            return null;
        } else if (mappingBase.mappedItem().isColorItem() && hasColorCommand()) {
            return getColorCommand(invert);
        } else if ((mappingBase.mappedItem().isDimmerItem() || mappingBase.mappedItem().isColorItem())
                && hasDimmerCommand()) {
            return getDimmerCommand(invert);
        } else if ((mappingBase.mappedItem().isSwitchItem() || mappingBase.mappedItem().isDimmerItem()
                || mappingBase.mappedItem().isColorItem()) && hasSwitchCommand()) {
            return getSwitchCommand(invert);
        } else if (mappingBase.mappedItem().isContactItem()) {
            return null;
        } else if (mappingBase.mappedItem().isDateTimeItem()) {
            return null;
        } else if (mappingBase.mappedItem().isEmptyItem()) {
            return null;
        } else if (mappingBase.mappedItem().isGroupItem()) {
            return null;
        } else if (mappingBase.mappedItem().isImageItem()) {
            return null;
        } else if (mappingBase.mappedItem().isLocationItem()) {
            return null;
        } else if (mappingBase.mappedItem().isNumberItem()) {
            return getNumberCommand(invert);
        } else if (mappingBase.mappedItem().isPlayerItem()) {
            return getMediaplayerCommand(invert);
        } else if (mappingBase.mappedItem().isRollershutterItem()) {
            return getRollershutterCommand(invert);
        } else if (mappingBase.mappedItem().isStringItem()) {
            return getStringCommand(invert);
        }
        return null;
    }

    public Set<EntityFeatures> getFeatures() {
        return featuresItem;
    }

    public Boolean hasColorCommand() {
        return (Objects.nonNull(colorItem));
    }

    public @Nullable Command getColorCommand() {
        return colorItem;
    }

    public @Nullable Command getColorCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(colorItem);
        } else {
            return colorItem;
        }
    }

    public Boolean hasDimmerCommand() {
        return (Objects.nonNull(dimmerItem));
    }

    public @Nullable Command getDimmerCommand() {
        return dimmerItem;
    }

    public @Nullable Command getDimmerCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(dimmerItem);
        } else {
            return dimmerItem;
        }
    }

    public Boolean hasNumberCommand() {
        return (Objects.nonNull(numberItem));
    }

    public @Nullable Command getNumberCommand() {
        return numberItem;
    }

    public @Nullable Command getNumberCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(numberItem);
        } else {
            return numberItem;
        }
    }

    public Boolean hasMediaplayerCommand() {
        return (Objects.nonNull(playerItem));
    }

    public @Nullable Command getMediaplayerCommand() {
        return playerItem;
    }

    public @Nullable Command getMediaplayerCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(playerItem);
        } else {
            return playerItem;
        }
    }

    public Boolean hasRollershutterCommand() {
        return (Objects.nonNull(rollershutter));
    }

    public @Nullable Command getRollershutterCommand() {
        return rollershutter;
    }

    public @Nullable Command getRollershutterCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(rollershutter);
        } else {
            return rollershutter;
        }
    }

    public Boolean hasStringCommand() {
        return (Objects.nonNull(stringItem));
    }

    public @Nullable Command getStringCommand() {
        return stringItem;
    }

    public @Nullable Command getStringCommand(Boolean inverted) {
        // ignore inverted
        return stringItem;
    }

    public Boolean hasSwitchCommand() {
        return (Objects.nonNull(switchItem));
    }

    public @Nullable Command getSwitchCommand() {
        return switchItem;
    }

    public @Nullable Command getSwitchCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(switchItem);
        } else {
            return switchItem;
        }
    }

    private @Nullable Command getInvertedCommand(@Nullable Command command) {
        if (Objects.isNull(command) || command.equals(EntityCommandType.NONE)) {
            return null;
        }
        return INVERT_COMMAND.get(command);
    }

    @Override
    public String toString() {
        return text;
    }
}
