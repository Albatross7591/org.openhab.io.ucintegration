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

import java.util.List;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.message.dto.MediaItem;
import org.openhab.io.ucintegration.internal.uc.message.dto.SearchMedia;

/**
 * handles media search actions
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MediaSearcher {

    public static List<MediaItem> getSearchResult(SearchMedia searchMedia) {
        return MediaLibraryList.searchList(searchMedia);
    }
}
