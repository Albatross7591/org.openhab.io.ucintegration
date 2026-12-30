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

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.types.Command;
import org.openhab.core.types.PrimitiveType;
import org.openhab.core.types.State;

/**
 * mediaplayer commmands
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum MediaplayerCommandType implements PrimitiveType, State, Command {
    PLAY,
    PAUSE,
    RECORD,
    REPEAT_OFF,
    REPEAT_ONE,
    REPEAT_ALL,
    SHUFFLE_OFF,
    SHUFFLE_ON,
    OPEN,
    CLOSE,
    VOLUME_UP,
    VOLUME_DOWN,
    MUTE,
    UNMUTE,
    REPEAT,
    SHUFFLE,
    CHANNEL_UP,
    CHANNEL_DOWN,
    CURSOR_UP,
    CURSOR_DOWN,
    CURSOR_LEFT,
    CURSOR_RIGHT,
    CURSOR_ENTER,
    DIGIT_0,
    DIGIT_1,
    DIGIT_2,
    DIGIT_3,
    DIGIT_4,
    DIGIT_5,
    DIGIT_6,
    DIGIT_7,
    DIGIT_8,
    DIGIT_9,
    FUNCTION_RED,
    FUNCTION_GREEN,
    FUNCTION_YELLOW,
    FUNCTION_BLUE,
    HOME,
    MENU,
    CONTEXT_MENU,
    GUIDE,
    INFO,
    BACK,
    EJECT,
    AUDIO_TRACK,
    SUBTITLE,
    SEARCH,
    SETTINGS,
    PLAY_MEDIA,
    CLEAR_PLAYLIST,
    NONE;

    public static MediaplayerCommandType parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (MediaplayerCommandType enm : MediaplayerCommandType.values()) {
            if (text.trim().equalsIgnoreCase(enm.name())) {
                return enm;
            }
            ;
        }

        return NONE;
    }

    @Override
    public String format(String pattern) {
        return String.format(pattern, this.toString());
    }

    @Override
    public String toString() {
        return toFullString();
    }

    @Override
    public String toFullString() {
        return super.toString();
    }

    @Override
    public <T extends State> @Nullable T as(@Nullable Class<T> target) {
        return State.super.as(target);
    }
}
