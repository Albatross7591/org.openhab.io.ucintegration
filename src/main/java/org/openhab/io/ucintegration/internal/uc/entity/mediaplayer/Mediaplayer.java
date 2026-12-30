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

import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.ContactItem;
import org.openhab.core.library.items.DateTimeItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.ImageItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.PlayerItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;
import org.openhab.core.types.Command;
import org.openhab.io.ucintegration.internal.connection.CommandHandler;
import org.openhab.io.ucintegration.internal.json.Exclude;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.mapping.MappingItem;
import org.openhab.io.ucintegration.internal.mapping.MappingMetadata;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.media.MediaLibraryItem;
import org.openhab.io.ucintegration.internal.openhab.media.MediaLibraryList;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntitySimpleCommand;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.message.dto.MediaItem;
import org.openhab.io.ucintegration.internal.utils.Utils;

import com.google.gson.annotations.SerializedName;

/**
 * mediaplayer entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Mediaplayer extends Entity {
    @SerializedName("device_class")
    public @Nullable MediaplayerDeviceClass deviceClass;
    public @Nullable MediaplayerOptions options;

    @Exclude
    private HashMap<String, EntitySimpleCommand> simpleCommandDetails = new HashMap<>();

    // Playlist library with mediaitems
    @Exclude
    private MediaLibraryList playlist = new MediaLibraryList();

    public Mediaplayer() {
        entityType = EntityType.MEDIA_PLAYER;
        features = EnumSet.noneOf(EntityFeatures.class);
    }

    private Mediaplayer(Item item, MediaplayerDeviceClass deviceClass, EnumSet<EntityFeatures> defaultFeatures) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(metadata.getEntityFeatures());
        } else {
            features.addAll(defaultFeatures);
        }
        if (!deviceClass.equals(MediaplayerDeviceClass.NONE)) {
            this.deviceClass = deviceClass;
        }
    }

    public Mediaplayer(MediaplayerDeviceClass deviceClass) {
        this();
        this.deviceClass = deviceClass;
    }

    public Mediaplayer(MediaplayerDeviceClass deviceClass, Set<String> simpleCommands) {
        this(deviceClass);
        this.options = new MediaplayerOptions(simpleCommands);
    }

    public Mediaplayer(ContactItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(MediaplayerFeature.SEND_CMD));
    }

    public Mediaplayer(DateTimeItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(MediaplayerFeature.MEDIA_POSITION));
    }

    public Mediaplayer(DimmerItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(MediaplayerFeature.SEEK));
    }

    public Mediaplayer(GroupItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.noneOf(EntityFeatures.class)); // default no features for Mediaplayer
                                                                              // group item
    }

    public Mediaplayer(ImageItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(MediaplayerFeature.MEDIA_IMAGE_URL));
    }

    public Mediaplayer(NumberItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(MediaplayerFeature.MEDIA_POSITION));
    }

    public Mediaplayer(PlayerItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass,
                EnumSet.of(MediaplayerFeature.PLAY_PAUSE, MediaplayerFeature.PREVIOUS, MediaplayerFeature.NEXT));
    }

    public Mediaplayer(StringItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(MediaplayerFeature.SEND_CMD));
    }

    public Mediaplayer(SwitchItem item, MediaplayerDeviceClass deviceClass) {
        this((Item) item, deviceClass, EnumSet.of(MediaplayerFeature.ON_OFF));
    }

    @SuppressWarnings("null")
    public void setVolumeSteps(Byte volumeSteps) {
        if (Objects.nonNull(options)) {
            options.volumeSteps = volumeSteps;
        } else {
            options = new MediaplayerOptions(volumeSteps);
        }
    }

    @SuppressWarnings("null")
    public void addSimpleCommand(String entityCommand, String itemCommand, MappingBase mapping) {
        if (simpleCommandDetails.containsKey(entityCommand)) {
            return;
        }
        simpleCommandDetails.put(entityCommand, new EntitySimpleCommand(itemCommand, mapping));
        if (Objects.nonNull(options)) {
            options.simpleCommands = simpleCommandDetails.keySet();
        } else {
            options = new MediaplayerOptions(simpleCommandDetails.keySet());
        }
    }

    public void addSimpleCommand(String entityCommand, Command itemCommand, MappingBase mapping) {
        addSimpleCommand(entityCommand, itemCommand.toString(), mapping);
    }

    public @Nullable MappingBase getSimpleCommandMapping(String command) {
        Optional<EntitySimpleCommand> entitySimpleCommand = Optional
                .ofNullable(simpleCommandDetails.get(command.toUpperCase()));
        return entitySimpleCommand.isPresent() ? entitySimpleCommand.get().getDetails() : null;
    }

    public @Nullable MappingBase getSimpleCommandMapping(EntityCommands command) {
        return getSimpleCommandMapping(command.toString());
    }

    public @Nullable String getSimpleCommandItem(String command) {
        Optional<EntitySimpleCommand> entitySimpleCommand = Optional
                .ofNullable(simpleCommandDetails.get(command.toUpperCase()));
        return entitySimpleCommand.isPresent() ? entitySimpleCommand.get().getCommand() : null;
    }

    public @Nullable String getSimpleCommandItem(EntityCommands command) {
        return getSimpleCommandItem(command.toString());
    }

    @Override
    public Boolean hasSimpleCommand(String command) {
        return simpleCommandDetails.containsKey(command);
    }

    @Override
    public Boolean hasSimpleCommand(Command command) {
        return hasSimpleCommand(command.toString());
    }

    @Override
    public @Nullable EntitySimpleCommand getSimpleCommandDetails(String command) {
        return simpleCommandDetails.get(command.toUpperCase());
    }

    @Override
    public @Nullable EntitySimpleCommand getSimpleCommandDetails(EntityCommands command) {
        return getSimpleCommandDetails(command.toString());
    }

    @Override
    public TreeMap<String, String> getSimpleCommands(String itemId) {
        return new TreeMap<String, String>(
                simpleCommandDetails.entrySet().stream().filter(s -> s.getValue().getId().equals(itemId))
                        .collect(Collectors.toMap(s -> s.getKey(), s -> s.getValue().getId())));
    }

    @Override
    public TreeMap<String, String> getSimpleCommands() {
        return new TreeMap<String, String>(simpleCommandDetails.entrySet().stream()
                .collect(Collectors.toMap(s -> s.getKey(), s -> s.getValue().getId())));
    }

    public void addToPlaylist(MediaLibraryItem mediaLibraryItem) {
        Optional.ofNullable(new MediaLibraryList(mediaLibraryItem.playerItem).get(mediaLibraryItem.mediaId))
                .ifPresent(i -> playlist.addToList(i));
    }

    public void addToPlaylist(MediaItem mediaItem) {
        playlist.addToList(mediaItem);
    }

    public void addToPlaylist(List<MediaItem> mediaItems) {
        playlist.addToList(mediaItems);
    }

    public void setPlaylist(StringItem item) {
        playlist = new MediaLibraryList(item);
    }

    public void setPlaylist(GroupItem item) {
        playlist = new MediaLibraryList(item);
    }

    public void clearPlaylist() {
        playlist.clearList();
    }

    public void play(MappingItem mappingItem, MediaLibraryItem mediaLibraryItem) {
        if (mappingItem.isStringItem() && ItemFunctions.hasItemCommands(mappingItem.getItem())) {
            CommandHandler.sendCommand(mediaLibraryItem.playerItem, mediaLibraryItem.mediaId);
        }
    }

    public void playNext(MappingItem mappingItem, MediaLibraryItem mediaLibraryItem) {
        play(mappingItem, playlist.getNextLibraryItem(mediaLibraryItem, true));
    }

    public class MediaplayerOptions {
        @SerializedName("simple_commands")
        public @Nullable Set<String> simpleCommands;

        @SerializedName("volume_steps")
        public Byte volumeSteps = 100;

        public MediaplayerOptions() {
        }

        public MediaplayerOptions(Byte volumeSteps) {
            this.volumeSteps = volumeSteps;
        }

        public MediaplayerOptions(Set<String> simpleCommands) {
            this.simpleCommands = simpleCommands;
        }
    }
}
