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
package org.openhab.io.ucintegration.internal.uc.entity.remote;

import java.util.Map;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * entity features mapped to remote entity commands
 *
 * @author Marijn Clarijs - Initial contribution
 * 
 */

@NonNullByDefault
public class RemoteMappings {
    public static final Map<EntityFeatures, Set<String>> MAP_FEATURE_COMMANDS = Map.ofEntries(
            // Map.entry(EntityFeatures.ON_OFF, Set.of(EntityCommands.ON.toString(), EntityCommands.OFF.toString())),
            // Map.entry(EntityFeatures.TOGGLE, Set.of(EntityCommands.TOGGLE.toString())),
            Map.entry(EntityFeatures.DIM,
                    Set.of(RemoteCommandType.DIM.toString(), RemoteCommandType.BRIGHT.toString())),
            Map.entry(EntityFeatures.PLAY_PAUSE, Set.of(EntityCommands.PLAY_PAUSE.toString())),
            Map.entry(EntityFeatures.PREVIOUS, Set.of(EntityCommands.PREVIOUS.toString())),
            Map.entry(EntityFeatures.NEXT, Set.of(EntityCommands.NEXT.toString())),
            Map.entry(EntityFeatures.FAST_FORWARD, Set.of(EntityCommands.FAST_FORWARD.toString())),
            Map.entry(EntityFeatures.REWIND, Set.of(EntityCommands.REWIND.toString())),
            Map.entry(EntityFeatures.VOLUME,
                    Set.of(EntityCommands.VOLUME_DOWN.toString(), EntityCommands.VOLUME_UP.toString())),
            Map.entry(EntityFeatures.VOLUME_UP_DOWN,
                    Set.of(EntityCommands.VOLUME_DOWN.toString(), EntityCommands.VOLUME_UP.toString())),
            Map.entry(EntityFeatures.MUTE_TOGGLE, Set.of(EntityCommands.MUTE_TOGGLE.toString())),
            Map.entry(EntityFeatures.MUTE, Set.of(EntityCommands.MUTE.toString())),
            Map.entry(EntityFeatures.UNMUTE, Set.of(EntityCommands.UNMUTE.toString())),
            Map.entry(EntityFeatures.REPEAT,
                    Set.of(RemoteCommandType.REPEAT_OFF.toString(), RemoteCommandType.REPEAT_ONE.toString(),
                            RemoteCommandType.REPEAT_ALL.toString())),
            Map.entry(EntityFeatures.SHUFFLE,
                    Set.of(RemoteCommandType.SHUFFLE_OFF.toString(), RemoteCommandType.SHUFFLE_ON.toString())),
            Map.entry(EntityFeatures.DPAD,
                    Set.of(EntityCommands.CURSOR_DOWN.toString(), EntityCommands.CURSOR_UP.toString(),
                            EntityCommands.CURSOR_LEFT.toString(), EntityCommands.CURSOR_RIGHT.toString(),
                            EntityCommands.CURSOR_ENTER.toString())),
            Map.entry(EntityFeatures.NUMPAD,
                    Set.of(EntityCommands.DIGIT_0.toString(), EntityCommands.DIGIT_1.toString(),
                            EntityCommands.DIGIT_2.toString(), EntityCommands.DIGIT_3.toString(),
                            EntityCommands.DIGIT_4.toString(), EntityCommands.DIGIT_5.toString(),
                            EntityCommands.DIGIT_6.toString(), EntityCommands.DIGIT_7.toString(),
                            EntityCommands.DIGIT_8.toString(), EntityCommands.DIGIT_9.toString())),
            Map.entry(EntityFeatures.HOME, Set.of(EntityCommands.HOME.toString())),
            Map.entry(EntityFeatures.MENU, Set.of(EntityCommands.MENU.toString())),
            Map.entry(EntityFeatures.CONTEXT_MENU, Set.of(EntityCommands.CONTEXT_MENU.toString())),
            Map.entry(EntityFeatures.GUIDE, Set.of(EntityCommands.GUIDE.toString())),
            Map.entry(EntityFeatures.INFO, Set.of(EntityCommands.INFO.toString())),
            Map.entry(EntityFeatures.COLOR_BUTTONS,
                    Set.of(EntityCommands.FUNCTION_BLUE.toString(), EntityCommands.FUNCTION_GREEN.toString(),
                            EntityCommands.FUNCTION_RED.toString(), EntityCommands.FUNCTION_YELLOW.toString())),
            Map.entry(EntityFeatures.CHANNEL_SWITCHER,
                    Set.of(EntityCommands.CHANNEL_DOWN.toString(), EntityCommands.CHANNEL_UP.toString())),
            Map.entry(EntityFeatures.EJECT, Set.of(EntityCommands.EJECT.toString())),
            Map.entry(EntityFeatures.OPEN_CLOSE,
                    Set.of(RemoteCommandType.OPEN.toString(), RemoteCommandType.CLOSE.toString())),
            Map.entry(EntityFeatures.AUDIO_TRACK, Set.of(EntityCommands.AUDIO_TRACK.toString())),
            Map.entry(EntityFeatures.SUBTITLE, Set.of(EntityCommands.SUBTITLE.toString())),
            Map.entry(EntityFeatures.RECORD, Set.of(EntityCommands.RECORD.toString())),
            Map.entry(EntityFeatures.SETTINGS, Set.of(EntityCommands.SETTINGS.toString())),
            Map.entry(EntityFeatures.OPEN, Set.of(EntityCommands.OPEN.toString())),
            Map.entry(EntityFeatures.CLOSE, Set.of(EntityCommands.CLOSE.toString())),
            Map.entry(EntityFeatures.STOP, Set.of(EntityCommands.STOP.toString())),
            Map.entry(EntityFeatures.TILT,
                    Set.of(EntityCommands.TILT_UP.toString(), EntityCommands.TILT_DOWN.toString())),
            Map.entry(EntityFeatures.TILT_STOP, Set.of(EntityCommands.TILT_STOP.toString())));
}
