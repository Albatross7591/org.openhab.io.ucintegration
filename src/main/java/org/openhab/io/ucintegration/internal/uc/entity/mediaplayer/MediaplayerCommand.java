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
package org.openhab.io.ucintegration.internal.uc.entity.mediaplayer;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;

/**
 * commands of a mediaplayer entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MediaplayerCommand {
    public static final EntityCommands ON = EntityCommands.ON;
    public static final EntityCommands OFF = EntityCommands.OFF;
    public static final EntityCommands TOGGLE = EntityCommands.TOGGLE;
    public static final EntityCommands STOP = EntityCommands.STOP;
    public static final EntityCommands PLAY_PAUSE = EntityCommands.PLAY_PAUSE;
    public static final EntityCommands PREVIOUS = EntityCommands.PREVIOUS;
    public static final EntityCommands NEXT = EntityCommands.NEXT;
    public static final EntityCommands FAST_FORWARD = EntityCommands.FAST_FORWARD;
    public static final EntityCommands REWIND = EntityCommands.REWIND;
    public static final EntityCommands SEEK = EntityCommands.SEEK;
    public static final EntityCommands VOLUME = EntityCommands.VOLUME;
    public static final EntityCommands VOLUME_UP = EntityCommands.VOLUME_UP;
    public static final EntityCommands VOLUME_DOWN = EntityCommands.VOLUME_DOWN;
    public static final EntityCommands MUTE_TOGGLE = EntityCommands.MUTE_TOGGLE;
    public static final EntityCommands MUTE = EntityCommands.MUTE;
    public static final EntityCommands UNMUTE = EntityCommands.UNMUTE;
    public static final EntityCommands REPEAT = EntityCommands.REPEAT;
    public static final EntityCommands SHUFFLE = EntityCommands.SHUFFLE;
    public static final EntityCommands CHANNEL_UP = EntityCommands.CHANNEL_UP;
    public static final EntityCommands CHANNEL_DOWN = EntityCommands.CHANNEL_DOWN;
    public static final EntityCommands CURSOR_UP = EntityCommands.CURSOR_UP;
    public static final EntityCommands CURSOR_DOWN = EntityCommands.CURSOR_DOWN;
    public static final EntityCommands CURSOR_LEFT = EntityCommands.CURSOR_LEFT;
    public static final EntityCommands CURSOR_RIGHT = EntityCommands.CURSOR_RIGHT;
    public static final EntityCommands CURSOR_ENTER = EntityCommands.CURSOR_ENTER;
    public static final EntityCommands DIGIT_0 = EntityCommands.DIGIT_0;
    public static final EntityCommands DIGIT_1 = EntityCommands.DIGIT_1;
    public static final EntityCommands DIGIT_2 = EntityCommands.DIGIT_2;
    public static final EntityCommands DIGIT_3 = EntityCommands.DIGIT_3;
    public static final EntityCommands DIGIT_4 = EntityCommands.DIGIT_4;
    public static final EntityCommands DIGIT_5 = EntityCommands.DIGIT_5;
    public static final EntityCommands DIGIT_6 = EntityCommands.DIGIT_6;
    public static final EntityCommands DIGIT_7 = EntityCommands.DIGIT_7;
    public static final EntityCommands DIGIT_8 = EntityCommands.DIGIT_8;
    public static final EntityCommands DIGIT_9 = EntityCommands.DIGIT_9;
    public static final EntityCommands FUNCTION_RED = EntityCommands.FUNCTION_RED;
    public static final EntityCommands FUNCTION_GREEN = EntityCommands.FUNCTION_GREEN;
    public static final EntityCommands FUNCTION_YELLOW = EntityCommands.FUNCTION_YELLOW;
    public static final EntityCommands FUNCTION_BLUE = EntityCommands.FUNCTION_BLUE;
    public static final EntityCommands HOME = EntityCommands.HOME;
    public static final EntityCommands MENU = EntityCommands.MENU;
    public static final EntityCommands CONTEXT_MENU = EntityCommands.CONTEXT_MENU;
    public static final EntityCommands GUIDE = EntityCommands.GUIDE;
    public static final EntityCommands INFO = EntityCommands.INFO;
    public static final EntityCommands BACK = EntityCommands.BACK;
    public static final EntityCommands SELECT_SOURCE = EntityCommands.SELECT_SOURCE;
    public static final EntityCommands SELECT_SOUND_MODE = EntityCommands.SELECT_SOUND_MODE;
    public static final EntityCommands RECORD = EntityCommands.RECORD;
    public static final EntityCommands MY_RECORDINGS = EntityCommands.MY_RECORDINGS;
    public static final EntityCommands LIVE = EntityCommands.LIVE;
    public static final EntityCommands EJECT = EntityCommands.EJECT;
    public static final EntityCommands OPEN_CLOSE = EntityCommands.OPEN_CLOSE;
    public static final EntityCommands AUDIO_TRACK = EntityCommands.AUDIO_TRACK;
    public static final EntityCommands SUBTITLE = EntityCommands.SUBTITLE;
    public static final EntityCommands SEARCH = EntityCommands.SEARCH;
    public static final EntityCommands SETTINGS = EntityCommands.SETTINGS;
    public static final EntityCommands PLAY_MEDIA = EntityCommands.PLAY_MEDIA;
    public static final EntityCommands CLEAR_PLAYLIST = EntityCommands.CLEAR_PLAYLIST;
    public static final EntityCommands NONE = EntityCommands.NONE;
}
