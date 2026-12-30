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
package org.openhab.io.ucintegration.internal.openhab.item;

import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * Channel type mapped to entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ChannelTypesUid {
    public static final Set<String> BUTTON = Set.of("harmonyhub:buttonPress");
    public static final Set<String> CLIMATE = Set.of("system.outdoor-temperature", "system.indoor-temperature",
            "deconz:temperature");
    public static final Set<String> COVER = Set.of("http:rollershutter", "mqtt:rollershutter", "deconz:position");
    public static final Set<String> IR_EMITTER = Set.of("");
    public static final Set<String> LIGHT = Set.of("system:brightness", "system:color", "system:color-temperature",
            "system:color-temperature-abs", "hue:advanced-color", "hue:advanced-brightness", "http:color",
            "http:dimmer", "mqtt:color", "mqtt:colorRGB", "mqtt:colorHSB", "mqtt:dimmer");
    public static final Set<String> MEDIAPLAYER = Set.of("system.media-control", "system.media-artist",
            "system.media-title", "system.mute", "system:volume", "http:player", "spotify:trackPlay",
            "spotify:currentlyPlayedTrackUri", "spotify:currentlyPlayedTrackDurationMs",
            "spotify:currentlyPlayedTrackProgressMs", "spotify:currentlyPlayedTrackDuration",
            "spotify:currentlyPlayedTrackProgress", "spotify:currentlyPlayedAlbumUri",
            "spotify:currentlyPlayedAlbumName", "squeezebox:album", "squeezebox:artist", "squeezebox:control",
            "squeezebox:currentPlayingTime", "squeezebox:duration", "squeezebox:next", "squeezebox:playPause",
            "squeezebox:prev", "squeezebox:stop", "squeezebox:title", "squeezebox:volume", "harmonyhub:player");
    public static final Set<String> NUMBER = Set.of("");
    public static final Set<String> REMOTE = Set.of("");
    public static final Set<String> SELECT = Set.of("hue:alert", "hue:alert-v2", "hue:effect-v2", "hue:scene",
            "heos:shuffleMode", "heos:repeatMode", "system.electric-voltage", "system.low-battery", "system.motion",
            "system.wind-direction", "system.wind-speed", "hue:flag", "hue:illuminance", "hue:light_level",
            "http:contact", "mqtt:contact", "deconz:lock", "deconz:open");
    public static final Set<String> SENSOR = Set.of("system.atmospheric-humidity", "system.barometric-pressure",
            "system.battery-level", "system.electric-current", "system.electric-energy", "system.electric-power",
            "system.electric-voltage", "system.low-battery", "system.motion", "system.wind-direction",
            "system.wind-speed", "hue:flag", "hue:illuminance", "hue:light_level", "http:contact", "mqtt:contact",
            "deconz:lock", "deconz:open");
    public static final Set<String> SWITCH = Set.of("system.mute", "system:power", "hue:advanced-power", "http:switch",
            "spotify:trackRepeat", "mqtt:switch", "deconz:button", "squeezebox:currentPlaylistShuffle",
            "squeezebox:currentPlaylistRepeat", "squeezebox:mute", "squeezebox:power");
    public static final Set<String> VOICE_ASSISTANT = Set.of("");
}
