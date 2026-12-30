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
import java.util.ListIterator;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.ImageItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingItem;
import org.openhab.io.ucintegration.internal.mapping.MappingMetadata;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerConfig;
import org.openhab.io.ucintegration.internal.uc.message.dto.MediaItem;
import org.openhab.io.ucintegration.internal.uc.message.dto.MediaMetadata;
import org.openhab.io.ucintegration.internal.uc.message.dto.SearchMedia;

/**
 * handles media brower actions
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MediaLibraryList {
    private List<MediaItem> list = new ArrayList<>();

    public MediaLibraryList() {
    }

    public MediaLibraryList(String itemId) {
        final MappingItem mappingItem = new MappingItem(itemId);
        if (mappingItem.isStringItem()) {
            list = buildLibraryList((StringItem) mappingItem.getItem());
        } else if (mappingItem.isGroupItem()) {
            list = buildLibraryList((GroupItem) mappingItem.getItem());
        }
    }

    private MediaLibraryList(SearchMedia searchMedia) {
        // groupitem -> add all members
        // stringitem -> add all subitems ???
        // possibel others:
        // - folder -> add subfolders & files (select folder functionality not build yet)
        // -

        if (Objects.isNull(searchMedia.mediaId) || searchMedia.mediaId.isEmpty()) {
            final MappingData mappingData = new MappingData(searchMedia.entityId);
            for (MappingData memberMappingData : mappingData.getMappingDataMembersByFeature(
                    Set.of(EntityFeatures.BROWSE_MEDIA, EntityFeatures.PLAY_MEDIA, EntityFeatures.SEARCH_MEDIA))) {
                if (memberMappingData.mappedItem().isStringItem()) {
                    list = buildLibraryList((StringItem) memberMappingData.mappedItem().getItem());
                } else if (memberMappingData.mappedItem().isGroupItem()) {
                    addMembersToList((GroupItem) memberMappingData.mappedItem().getItem());
                }
            }
        } else {
            // first search for media then add subitems (only groupitems ???)
            final Optional<MappingItem> mapping = Optional
                    .ofNullable(new MappingItem(Objects.requireNonNull(searchMedia.mediaId)));
            if (mapping.isPresent()) {
                // media id is openhab item
                if (mapping.get().isStringItem()) {
                    list = buildLibraryList((StringItem) mapping.get().getItem());
                } else if (mapping.get().isGroupItem()) {
                    addMembersToList((GroupItem) mapping.get().getItem());
                }
            } else {
                // media id is not openhab item
                // list will be empty
                // other solution ???
            }
        }
    }

    public MediaLibraryList(StringItem item) {
        list = buildLibraryList(item);
    }

    public MediaLibraryList(GroupItem item) {
        list = buildLibraryList(item);
    }

    public MediaLibraryList(MediaItem mediaItem) {
        list.add(mediaItem);
    }

    public MediaLibraryList(MediaItem mediaItem, Boolean recursive) {
        this(mediaItem);
        if (recursive) {
            list.addAll(Objects.requireNonNullElse(mediaItem.items, new ArrayList<>()));
        }
    }

    public void addToList(MediaItem mediaItem) {
        list.add(mediaItem);
    }

    public void addToList(List<MediaItem> mediaItems) {
        list.addAll(mediaItems);
    }

    private void addMembersToList(GroupItem groupItem) {
        for (Item item : ItemFunctions.getMemberItems(groupItem)) {
            if (item.getClass().equals(GroupItem.class)) {
                addMembersToList((GroupItem) item);
            } else if (item.getClass().equals(StringItem.class)) {
                list.addAll(buildLibraryList((StringItem) item).stream().filter(i -> !list.contains(i)).toList());
            } else if (item.getClass().equals(ImageItem.class)) {
                MediaItem mediaItem = MediaItem.createImageResult(new MediaLibraryItem(item.getName(), item),
                        ItemFunctions.getItemName(item));
                if (!list.contains(mediaItem)) {
                    list.add(mediaItem);
                }
            }
        }
    }

    public void clearList() {
        list = new ArrayList<>();
    }

    public List<MediaItem> getList() {
        return list;
    }

    public @Nullable MediaItem get(String mediaId) {
        final Optional<MediaItem> mediaItem = list.stream().filter(m -> m.mediaId.equalsIgnoreCase(mediaId))
                .findFirst();
        if (mediaItem.isPresent()) {
            return mediaItem.get();
        }
        return null;
    }

    public MediaItem getFirst() {
        return list.getFirst();
    }

    public MediaItem getLast() {
        return list.getLast();
    }

    public MediaItem getNext(String mediaId, Boolean loop) {
        final Optional<MediaItem> mediaItem = list.stream().filter(i -> i.mediaId.equals(mediaId)).findFirst();
        if (mediaItem.isPresent()) {
            final ListIterator<MediaItem> listIterator = list.listIterator(list.indexOf(mediaItem.get()));
            if (listIterator.hasNext()) {
                return listIterator.next();
            } else if (loop) {
                return list.getFirst();
            }
            return mediaItem.get();
        } else {
            return list.getFirst();
        }
    }

    public MediaLibraryItem getNextLibraryItem(String mediaId, Boolean loop) {
        return new MediaLibraryItem(getNext(mediaId, loop).mediaId);
    }

    public MediaLibraryItem getNextLibraryItem(MediaLibraryItem mediaLibraryItem, Boolean loop) {
        return getNextLibraryItem(mediaLibraryItem.mediaId, loop);
    }

    public MediaItem getPrevious(String mediaId, Boolean loop) {
        final Optional<MediaItem> mediaItem = list.stream().filter(i -> i.mediaId.equals(mediaId)).findFirst();
        if (mediaItem.isPresent()) {
            final ListIterator<MediaItem> listIterator = list.listIterator(list.indexOf(mediaItem.get()));
            if (listIterator.hasPrevious()) {
                return listIterator.previous();
            } else if (loop) {
                return list.getLast();
            }
            return mediaItem.get();
        } else {
            return list.getFirst();
        }
    }

    public void removeFromList(String mediaId) {
        list.removeIf(i -> i.mediaId.equals(mediaId));
    }

    public static List<MediaItem> buildLibraryList(GroupItem parent) {
        List<MediaItem> result = new ArrayList<>();
        for (Item item : ItemFunctions.getMemberItems(parent)) {
            if (item.getClass().equals(GroupItem.class)) {
                result.add(MediaItem.createFolderResult(item.getName(), ItemFunctions.getItemName(item)));
            } else if (item.getClass().equals(StringItem.class)) {
                result.addAll(buildLibraryList((StringItem) item));
            } else if (item.getClass().equals(ImageItem.class)) {
                result.add(MediaItem.createImageResult(new MediaLibraryItem(item.getName(), item),
                        ItemFunctions.getItemName(item)));
            }
        }
        return result;
    }

    public static List<MediaItem> buildLibraryList(StringItem item) {
        return buildLibraryList(item, getMediaMetadata(item));
    }

    public static List<MediaItem> buildLibraryList(StringItem item, MediaMetadata mediaMetadata) {
        List<MediaItem> result = new ArrayList<>();
        if (ItemFunctions.hasItemCommands(item)) {
            ItemFunctions.getItemCommands(item).forEach(
                    (key, value) -> result.add(new MediaItem(new MediaLibraryItem(key, item), value, mediaMetadata)));
        } else if (item.getState().toString().contains(",")) {
            // TODO how set item that receives value when 'played' ?
            for (String value : item.getState().toString().split(",")) {
                if (value.contains(";")) {
                    result.add(new MediaItem(value.split(";")[0].trim(), value.split(";")[1].trim(), mediaMetadata));
                } else {
                    result.add(new MediaItem((new MediaLibraryItem(value.trim(), item)).toJson(), value.trim(),
                            mediaMetadata));
                }
            }
        }
        return result;
    }

    public static MediaItem buildMediaItem(Item item) {
        return new MediaItem(item.getName(), ItemFunctions.getItemName(item), getMediaMetadata(item));
    }

    public static MediaMetadata getMediaMetadata(MappingMetadata mappingMetadata) {
        MediaMetadata mediaMetadata = new MediaMetadata();
        if (mappingMetadata.hasConfigSetting(MediaplayerConfig.MEDIA_CLASS)) {
            mediaMetadata.mediaClass = MediaClasses
                    .parse(mappingMetadata.getConfigSetting(MediaplayerConfig.MEDIA_CLASS));
            switch (mediaMetadata.mediaClass) {
                case MediaClasses.ALBUM:
                case MediaClasses.ARTIST:
                case MediaClasses.COMPOSER:
                case MediaClasses.EPISODE:
                case MediaClasses.GENRE:
                case MediaClasses.SEASON:
                case MediaClasses.TRACK:
                    mediaMetadata.canSearch = true;
                    break;
                case MediaClasses.APP:
                case MediaClasses.CHANNEL:
                case MediaClasses.DIRECTORY:
                case MediaClasses.GAME:
                    mediaMetadata.canBrowse = true;
                    break;
                case MediaClasses.MOVIE:
                case MediaClasses.MUSIC:
                case MediaClasses.PLAYLIST:
                case MediaClasses.PODCAST:
                case MediaClasses.RADIO:
                case MediaClasses.TV_SHOW:
                case MediaClasses.URL:
                case MediaClasses.VIDEO:
                    mediaMetadata.canPlay = true;
                    break;
                default:
                    break;
            }
        }
        if (mappingMetadata.hasConfigSetting(MediaplayerConfig.MEDIA_TYPE)) {
            mediaMetadata.mediaType = mappingMetadata.getConfigSetting(MediaplayerConfig.MEDIA_TYPE);
            switch (mediaMetadata.getContentType()) {
                case MediaContentTypes.ALBUM:
                case MediaContentTypes.ARTIST:
                case MediaContentTypes.COMPOSER:
                case MediaContentTypes.EPISODE:
                case MediaContentTypes.GENRE:
                case MediaContentTypes.SEASON:
                case MediaContentTypes.TRACK:
                    mediaMetadata.canSearch = true;
                    break;
                case MediaContentTypes.APP:
                case MediaContentTypes.APPS:
                case MediaContentTypes.CHANNEL:
                case MediaContentTypes.CHANNELS:
                case MediaContentTypes.GAME:
                    mediaMetadata.canBrowse = true;
                    break;
                case MediaContentTypes.MOVIE:
                case MediaContentTypes.MUSIC:
                case MediaContentTypes.PLAYLIST:
                case MediaContentTypes.PODCAST:
                case MediaContentTypes.RADIO:
                case MediaContentTypes.TV_SHOW:
                case MediaContentTypes.URL:
                case MediaContentTypes.VIDEO:
                    mediaMetadata.canPlay = true;
                    break;
                default:
                    break;
            }

        }
        return mediaMetadata;
    }

    public static MediaMetadata getMediaMetadata(String itemId) {
        return getMediaMetadata(new MappingMetadata(itemId));
    }

    public static MediaMetadata getMediaMetadata(Item item) {
        return getMediaMetadata(item.getName());
    }

    public static List<MediaItem> searchList(SearchMedia searchMedia) {
        Stream<MediaItem> searchStream = new MediaLibraryList(searchMedia).list.stream();
        List<MediaItem> search = new MediaLibraryList(searchMedia).list;

        if (searchMedia.hasMediaTypeFilter()) {
            searchStream = searchStream.filter(i -> i.mediaType.equalsIgnoreCase(searchMedia.getMediaTypeFilter()));
            search = search.stream().filter(i -> i.mediaType.equalsIgnoreCase(searchMedia.getMediaTypeFilter()))
                    .toList();
        }

        if (searchMedia.hasAlbumFilter()) {
            searchStream = searchStream.filter(i -> i.album.contains(searchMedia.getAlbumFilter()));
            search = search.stream().filter(i -> i.album.contains(searchMedia.getAlbumFilter())).toList();
        }
        if (searchMedia.hasArtistFilter()) {
            searchStream = searchStream.filter(i -> i.artist.contains(searchMedia.getArtistFilter()));
            search = search.stream().filter(i -> i.artist.contains(searchMedia.getArtistFilter())).toList();
        }
        if (searchMedia.hasMediaClassFilter()) {
            searchStream = searchStream.filter(i -> searchMedia.getMediaClassFilter().contains(i.mediaClass));
            search = search.stream().filter(i -> searchMedia.getMediaClassFilter().contains(i.mediaClass)).toList();
        }
        if (!searchMedia.query.isEmpty()) {
            searchStream = searchStream.filter(i -> i.title.contains(searchMedia.query)
                    || (Objects.nonNull(i.album) && i.album.contains(searchMedia.query))
                    || (Objects.nonNull(i.artist) && i.artist.contains(searchMedia.query))
                    || (Objects.nonNull(i.subtitle) && i.subtitle.contains(searchMedia.query)));
            search = search.stream()
                    .filter(i -> i.title.contains(searchMedia.query)
                            || (Objects.nonNull(i.album) && i.album.contains(searchMedia.query))
                            || (Objects.nonNull(i.artist) && i.artist.contains(searchMedia.query))
                            || (Objects.nonNull(i.subtitle) && i.subtitle.contains(searchMedia.query)))
                    .toList();
        }
        return searchStream.toList();
    }
}
