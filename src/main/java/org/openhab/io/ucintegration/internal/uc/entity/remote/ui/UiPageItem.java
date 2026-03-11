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
package org.openhab.io.ucintegration.internal.uc.entity.remote.ui;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.remote.button.RemoteButtonCommand;

import com.google.gson.annotations.SerializedName;

/**
 * UI page item for remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UiPageItem {
    public UiPageItemTypes type = UiPageItemTypes.text;
    public @Nullable String icon;
    public @Nullable String text;
    @SerializedName("media_player_id")
    public @Nullable String mediaplayerId;
    public RemoteButtonCommand command = new RemoteButtonCommand();
    public UiGridLocation location = new UiGridLocation();
    public UiGridItemSize size = new UiGridItemSize();

    public UiPageItem() {
    }

    public UiPageItem(String text, RemoteButtonCommand command, UiGridLocation location) {
        this.type = UiPageItemTypes.text;
        this.text = text;
        this.command = command;
        this.location = location;
    }

    public UiPageItem(String icon, RemoteButtonCommand command, UiGridLocation location, UiGridItemSize size) {
        this.type = UiPageItemTypes.icon;
        this.icon = icon;
        this.command = command;
        this.location = location;
        this.size = size;
    }

    public UiPageItem(String mediaplayerId, RemoteButtonCommand command, UiGridItemSize size) {
        this.type = UiPageItemTypes.media_player;
        this.mediaplayerId = mediaplayerId;
        this.command = command;
        this.size = size;
    }
}
