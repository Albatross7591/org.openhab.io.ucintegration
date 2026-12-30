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
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;

/**
 * attributes of a mediaplayer entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class MediaplayerAttribute {
    public static final EntityAttributes STATE = EntityAttributes.STATE;
    public static final EntityAttributes VOLUME = EntityAttributes.VOLUME;
    public static final EntityAttributes MUTED = EntityAttributes.MUTED;
    public static final EntityAttributes MEDIA_DURATION = EntityAttributes.MEDIA_DURATION;
    public static final EntityAttributes MEDIA_POSITION = EntityAttributes.MEDIA_POSITION;
    public static final EntityAttributes MEDIA_POSITION_UPDATED_AT = EntityAttributes.MEDIA_POSITION_UPDATED_AT;
    public static final EntityAttributes MEDIA_ID = EntityAttributes.MEDIA_ID;
    public static final EntityAttributes MEDIA_TYPE = EntityAttributes.MEDIA_TYPE;
    public static final EntityAttributes MEDIA_IMAGE_URL = EntityAttributes.MEDIA_IMAGE_URL;
    public static final EntityAttributes MEDIA_TITLE = EntityAttributes.MEDIA_TITLE;
    public static final EntityAttributes MEDIA_ARTIST = EntityAttributes.MEDIA_ARTIST;
    public static final EntityAttributes MEDIA_ALBUM = EntityAttributes.MEDIA_ALBUM;
    public static final EntityAttributes MEDIA_PLAYLIST = EntityAttributes.MEDIA_PLAYLIST;
    public static final EntityAttributes REPEAT = EntityAttributes.REPEAT;
    public static final EntityAttributes SHUFFLE = EntityAttributes.SHUFFLE;
    public static final EntityAttributes SOURCE = EntityAttributes.SOURCE;
    public static final EntityAttributes SOURCE_LIST = EntityAttributes.SOURCE_LIST;
    public static final EntityAttributes SOUND_MODE = EntityAttributes.SOUND_MODE;
    public static final EntityAttributes SOUND_MODE_LIST = EntityAttributes.SOUND_MODE_LIST;
    public static final EntityAttributes PLAY_MEDIA_ACTION = EntityAttributes.PLAY_MEDIA_ACTION;
    public static final EntityAttributes SEARCH_MEDIA_CLASSES = EntityAttributes.SEARCH_MEDIA_CLASSES;
    // public static final EntityAttributes SEARCH_MEDIA_FILTERS = EntityAttributes.SEARCH_MEDIA_FILTERS; // planned
}
