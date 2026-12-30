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

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.GroupItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.io.ucintegration.internal.connection.CommandHandler;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerCommandParams;
import org.openhab.io.ucintegration.internal.uc.message.dto.BrowseMedia;
import org.openhab.io.ucintegration.internal.uc.message.dto.BrowseMediaResult;
import org.openhab.io.ucintegration.internal.uc.message.dto.MediaItem;

/**
 * handles media brower actions
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MediaBrowser {

    public static BrowseMediaResult getBrowseResult(BrowseMedia browseMedia) {
        // TODO: if browseMedia.entityId doesnot exist? (should not happen!)
        final MappingData mappingData = MappingRegistry.getMappingData(browseMedia.entityId);
        BrowseMediaResult browseMediaResult = new BrowseMediaResult(
                MediaItem.createRootResult(mappingData.getId(), mappingData.getItemLabel()), browseMedia.paging);

        List<MediaItem> fullResult = new ArrayList<>();

        if (Objects.isNull(browseMedia.mediaId)) {
            // no media provided: return list with members
            for (MappingData memberMappingData : mappingData
                    .getMappingDataMembersByFeature(EntityFeatures.BROWSE_MEDIA)) {
                fullResult
                        .add(MediaItem.createFolderResult(memberMappingData.getId(), memberMappingData.getItemLabel()));
            }
        } else {
            MappingData memberMappingData = MappingRegistry
                    .getMappingDataOrNew(Objects.requireNonNull(browseMedia.mediaId));
            fullResult.addAll(createMediaSubItems(memberMappingData));
        }
        browseMediaResult.media.items = browseMediaResult.pagination.getListForSpecifiedPage(fullResult);
        return browseMediaResult;
    }

    private static List<MediaItem> createMediaSubItems(MappingData mappingData) {
        if (mappingData.mappedItem().isGroupItem()) {
            // group item, get members as directories
            return MediaLibraryList.buildLibraryList((GroupItem) mappingData.mappedItem().getItem());
        } else if (mappingData.mappedItem().isStringItem()) {
            // string item: get predifined commands or else read values, use metadata config to find class / type of
            // media
            return MediaLibraryList.buildLibraryList((StringItem) mappingData.mappedItem().getItem());
        }
        return List.of();
    }

    public static void playMediaItem(MappingData mappingData, MediaplayerCommandParams commandParams) {
        if (mappingData.mappedItem().isStringItem()
                && ItemFunctions.hasItemCommands(mappingData.mappedItem().getItem())) {
            MediaLibraryItem item = new MediaLibraryItem(commandParams);
            CommandHandler.sendCommand(item.playerItem, item.mediaId);
        }
    }

    public static void queueMediaItem(MappingData mappingData, MediaplayerCommandParams commandParams) {
    }
}
