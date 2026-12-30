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
package org.openhab.io.ucintegration.internal.openhab.media;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.Item;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerCommandParams;

/**
 * Media result for media browsing and searching
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MediaLibraryItem {
    final public String mediaId;
    final public String playerItem;

    public MediaLibraryItem(String json) {
        final MediaLibraryItem mediaLibraryItem = JsonFunctions.fromJson(json, MediaLibraryItem.class);
        this.mediaId = mediaLibraryItem.mediaId;
        this.playerItem = mediaLibraryItem.playerItem;
    }

    public MediaLibraryItem(String mediaId, String playerItem) {
        this.mediaId = mediaId;
        this.playerItem = playerItem;
    }

    public MediaLibraryItem(MediaplayerCommandParams commandParams) {
        this(commandParams.getMediaId());
    }

    public MediaLibraryItem(String mediaId, Item playerItem) {
        this.mediaId = mediaId;
        this.playerItem = playerItem.getUID();
    }

    public String toJson() {
        return JsonFunctions.toJson(this);
    }
}
