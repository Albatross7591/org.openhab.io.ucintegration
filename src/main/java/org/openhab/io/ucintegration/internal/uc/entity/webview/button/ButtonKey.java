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
package org.openhab.io.ucintegration.internal.uc.entity.webview.button;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.FixedcaseEnum;

/**
 * button keys for webview entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum ButtonKey {
    @FixedcaseEnum
    ArrowUp,
    @FixedcaseEnum
    ArrowDown,
    @FixedcaseEnum
    ArrowLeft,
    @FixedcaseEnum
    ArrowRight,
    @FixedcaseEnum
    Enter,
    @FixedcaseEnum
    Escape,
    @FixedcaseEnum
    Backspace,
    @FixedcaseEnum
    Tab,
    @FixedcaseEnum
    PageUp,
    @FixedcaseEnum
    PageDown,
    @FixedcaseEnum
    Home,
    @FixedcaseEnum
    End,
    @FixedcaseEnum
    ContextMenu,
    @FixedcaseEnum
    BrowserBack,
    @FixedcaseEnum
    BrowserForward,
    @FixedcaseEnum
    BrowserRefresh,
    @FixedcaseEnum
    BrowserStop,
    @FixedcaseEnum
    Exit,
    @FixedcaseEnum
    AudioVolumeUp,
    @FixedcaseEnum
    AudioVolumeDown,
    @FixedcaseEnum
    AudioVolumeMute,
    @FixedcaseEnum
    ChannelUp,
    @FixedcaseEnum
    ChannelDown,
    @FixedcaseEnum
    MediaPlayPause,
    @FixedcaseEnum
    MediaPlay,
    @FixedcaseEnum
    MediaPause,
    @FixedcaseEnum
    MediaStop,
    @FixedcaseEnum
    MediaRecord,
    @FixedcaseEnum
    MediaRewind,
    @FixedcaseEnum
    MediaFastForward,
    @FixedcaseEnum
    MediaTrackPrevious,
    @FixedcaseEnum
    MediaTrackNext,
    @FixedcaseEnum
    ColorF0Red,
    @FixedcaseEnum
    ColorF1Green,
    @FixedcaseEnum
    ColorF2Yellow,
    @FixedcaseEnum
    ColorF3Blu
}
