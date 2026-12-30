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

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.openhab.media.MediaPlayAction;

/**
 * command parameters of a mediaplayer entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class MediaplayerCommandParams {
    public static final String MEDIA_POSITION = "media_position";
    public static final String VOLUME = "volume";
    public static final String REPEAT = "repeat";
    public static final String SHUFFLE = "shuffle";
    public static final String SELECT_SOURCE = "source";
    public static final String SELECT_SOUND_MODE = "mode";
    public static final String MEDIA_ID = "media_id";
    public static final String MEDIA_TYPE = "media_type";
    public static final String ACTION = "action";

    private HashMap<String, String> parameters;

    public MediaplayerCommandParams(HashMap<String, String> params) {
        parameters = params;
    }

    public Integer getMediaPosition() {
        return Integer.valueOf(parameters.getOrDefault(MEDIA_POSITION, "0"));
    }

    public Integer getVolume() {
        return Integer.valueOf(parameters.getOrDefault(VOLUME, "0"));
    }

    public MediaplayerRepeat getRepeat() {
        return MediaplayerRepeat.parse(parameters.get(REPEAT));
    }

    public Boolean getShuffle() {
        return Boolean.parseBoolean(parameters.getOrDefault(SHUFFLE, "false"));
    }

    public String getSource() {
        return parameters.getOrDefault(SELECT_SOURCE, "");
    }

    public String getSoundMode() {
        return parameters.getOrDefault(SELECT_SOUND_MODE, "");
    }

    public String getMediaId() {
        return parameters.getOrDefault(MEDIA_ID, "");
    }

    public String getMediaType() {
        return parameters.getOrDefault(MEDIA_TYPE, "");
    }

    public MediaPlayAction getAction() {
        return MediaPlayAction.parse(parameters.get(ACTION));
    }

    public Boolean hasMediaPosition() {
        return parameters.containsKey(MEDIA_POSITION);
    }

    public Boolean hasVolume() {
        return parameters.containsKey(VOLUME);
    }

    public Boolean hasRepeat() {
        return parameters.containsKey(REPEAT);
    }

    public Boolean hasShuffle() {
        return parameters.containsKey(SHUFFLE);
    }

    public Boolean hasSource() {
        return parameters.containsKey(SELECT_SOURCE);
    }

    public Boolean hasSoundMode() {
        return parameters.containsKey(SELECT_SOUND_MODE);
    }

    public Boolean hasMediaId() {
        return parameters.containsKey(MEDIA_ID);
    }

    public Boolean hasMediaType() {
        return parameters.containsKey(MEDIA_TYPE);
    }

    public Boolean hasAction() {
        return parameters.containsKey(ACTION);
    }
}
