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
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * features for mediaplayer entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MediaplayerFeature {
    public static final EntityFeatures ON_OFF = EntityFeatures.ON_OFF;
    public static final EntityFeatures TOGGLE = EntityFeatures.TOGGLE;
    public static final EntityFeatures VOLUME = EntityFeatures.VOLUME;
    public static final EntityFeatures VOLUME_UP_DOWN = EntityFeatures.VOLUME_UP_DOWN;
    public static final EntityFeatures MUTE_TOGGLE = EntityFeatures.MUTE_TOGGLE;
    public static final EntityFeatures MUTE = EntityFeatures.MUTE;
    public static final EntityFeatures UNMUTE = EntityFeatures.UNMUTE;
    public static final EntityFeatures PLAY_PAUSE = EntityFeatures.PLAY_PAUSE;
    public static final EntityFeatures STOP = EntityFeatures.STOP;
    public static final EntityFeatures PREVIOUS = EntityFeatures.PREVIOUS;
    public static final EntityFeatures NEXT = EntityFeatures.NEXT;
    public static final EntityFeatures FAST_FORWARD = EntityFeatures.FAST_FORWARD;
    public static final EntityFeatures REWIND = EntityFeatures.REWIND;
    public static final EntityFeatures REPEAT = EntityFeatures.REPEAT;
    public static final EntityFeatures SHUFFLE = EntityFeatures.SHUFFLE;
    public static final EntityFeatures SEEK = EntityFeatures.SEEK;
    public static final EntityFeatures MEDIA_POSITION = EntityFeatures.MEDIA_POSITION;
    public static final EntityFeatures MEDIA_DURATION = EntityFeatures.MEDIA_DURATION;
    public static final EntityFeatures MEDIA_TITLE = EntityFeatures.MEDIA_TITLE;
    public static final EntityFeatures MEDIA_ARTIST = EntityFeatures.MEDIA_ARTIST;
    public static final EntityFeatures MEDIA_ALBUM = EntityFeatures.MEDIA_ALBUM;
    public static final EntityFeatures MEDIA_IMAGE_URL = EntityFeatures.MEDIA_IMAGE_URL;
    public static final EntityFeatures MEDIA_TYPE = EntityFeatures.MEDIA_TYPE;
    public static final EntityFeatures DPAD = EntityFeatures.DPAD;
    public static final EntityFeatures NUMPAD = EntityFeatures.NUMPAD;
    public static final EntityFeatures HOME = EntityFeatures.HOME;
    public static final EntityFeatures MENU = EntityFeatures.MENU;
    public static final EntityFeatures CONTEXT_MENU = EntityFeatures.CONTEXT_MENU;
    public static final EntityFeatures GUIDE = EntityFeatures.GUIDE;
    public static final EntityFeatures INFO = EntityFeatures.INFO;
    public static final EntityFeatures COLOR_BUTTONS = EntityFeatures.COLOR_BUTTONS;
    public static final EntityFeatures CHANNEL_SWITCHER = EntityFeatures.CHANNEL_SWITCHER;
    public static final EntityFeatures SELECT_SOURCE = EntityFeatures.SELECT_SOURCE;
    public static final EntityFeatures SELECT_SOUND_MODE = EntityFeatures.SELECT_SOUND_MODE;
    public static final EntityFeatures EJECT = EntityFeatures.EJECT;
    public static final EntityFeatures OPEN_CLOSE = EntityFeatures.OPEN_CLOSE;
    public static final EntityFeatures AUDIO_TRACK = EntityFeatures.AUDIO_TRACK;
    public static final EntityFeatures SUBTITLE = EntityFeatures.SUBTITLE;
    public static final EntityFeatures RECORD = EntityFeatures.RECORD;
    public static final EntityFeatures SETTINGS = EntityFeatures.SETTINGS;
    public static final EntityFeatures SEND_CMD = EntityFeatures.SEND_CMD;
    public static final EntityFeatures PLAY_MEDIA = EntityFeatures.PLAY_MEDIA;
    public static final EntityFeatures PLAY_MEDIA_ACTION = EntityFeatures.PLAY_MEDIA_ACTION;
    public static final EntityFeatures CLEAR_PLAYLIST = EntityFeatures.CLEAR_PLAYLIST;
    public static final EntityFeatures BROWSE_MEDIA = EntityFeatures.BROWSE_MEDIA;
    public static final EntityFeatures SEARCH_MEDIA = EntityFeatures.SEARCH_MEDIA;
    public static final EntityFeatures SEARCH_MEDIA_CLASSES = EntityFeatures.SEARCH_MEDIA_CLASSES;
    public static final EntityFeatures NONE = EntityFeatures.NONE;
}
