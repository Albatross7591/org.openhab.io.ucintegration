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
package org.openhab.io.ucintegration.internal.mapping;

import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.GroupItem;
import org.openhab.core.library.items.CallItem;
import org.openhab.core.library.items.ColorItem;
import org.openhab.core.library.items.ContactItem;
import org.openhab.core.library.items.DateTimeItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.ImageItem;
import org.openhab.core.library.items.LocationItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.PlayerItem;
import org.openhab.core.library.items.RollershutterItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;
import org.openhab.io.ucintegration.internal.openhab.item.ItemTags;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.button.ButtonFeature;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateFeature;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverFeature;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitterFeature;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightFeature;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerFeature;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberFeature;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteFeature;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchFeature;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistantFeature;

/**
 * Static mappings of openHAB and UC data
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Mappings {
    // used in Settings.getPropertiesItemIsEntity()
    public static final Map<EntityType, EnumSet<EntityFeatures>> ENTITY_TYPE_DEFAULT_FEATURES = Map.ofEntries(
            Map.entry(EntityType.BUTTON, EnumSet.of(ButtonFeature.PRESS)),
            Map.entry(EntityType.CLIMATE, EnumSet.of(ClimateFeature.TARGET_TEMPERATURE)),
            Map.entry(EntityType.COVER,
                    EnumSet.of(CoverFeature.OPEN, CoverFeature.CLOSE, CoverFeature.STOP, CoverFeature.POSITION)),
            Map.entry(EntityType.IR_EMITTER, EnumSet.of(IrEmitterFeature.SEND_IR)),
            Map.entry(EntityType.LIGHT, EnumSet.of(LightFeature.ON_OFF, LightFeature.TOGGLE)),
            Map.entry(EntityType.MEDIA_PLAYER,
                    EnumSet.of(EntityFeatures.ON_OFF, MediaplayerFeature.PLAY_PAUSE, MediaplayerFeature.NEXT,
                            MediaplayerFeature.PREVIOUS, MediaplayerFeature.FAST_FORWARD, MediaplayerFeature.REWIND)),
            Map.entry(EntityType.NUMBER, EnumSet.of(NumberFeature.VALUE)),
            Map.entry(EntityType.REMOTE, EnumSet.of(RemoteFeature.SEND_CMD)),
            Map.entry(EntityType.SELECT, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(EntityType.SENSOR, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(EntityType.SWITCH, EnumSet.of(SwitchFeature.ON_OFF, SwitchFeature.TOGGLE)),
            Map.entry(EntityType.VOICE_ASSISTANT, EnumSet.of(VoiceAssistantFeature.RESPONSE_TEXT)),
            Map.entry(EntityType.WEBVIEW, EnumSet.noneOf(EntityFeatures.class)),
            // Map.entry(EntityType.LIBRARY, EnumSet.of(MediaplayerFeature.BROWSE_MEDIA, MediaplayerFeature.PLAY_MEDIA,
            // MediaplayerFeature.SEARCH_MEDIA)), // TODO solution for mediabrowser?
            Map.entry(EntityType.OTHER, EnumSet.noneOf(EntityFeatures.class)));

    // used in ItemFunctions.discoverEntityType() (detection of EntityType for unknown type)
    public static final Map<ItemTags, EntityType> TAG_ENTITYTYPE = Map.ofEntries(
            Map.entry(ItemTags.COLOR_TEMPERATURE, EntityType.LIGHT), Map.entry(ItemTags.CONTROL, EntityType.OTHER),
            Map.entry(ItemTags.LIGHT, EntityType.LIGHT), Map.entry(ItemTags.SWITCH, EntityType.SWITCH),
            Map.entry(ItemTags.POWER, EntityType.SWITCH), Map.entry(ItemTags.SOUND_VOLUME, EntityType.MEDIA_PLAYER),
            Map.entry(ItemTags.OPEN_LEVEL, EntityType.COVER), Map.entry(ItemTags.STATUS, EntityType.SENSOR),
            Map.entry(ItemTags.MEASUREMENT, EntityType.SENSOR), Map.entry(ItemTags.SETPOINT, EntityType.CLIMATE),
            Map.entry(ItemTags.TEMPERATURE, EntityType.CLIMATE));

    @SuppressWarnings("null")
    public static final Map<Class<?>, EnumSet<EntityFeatures>> ITEM_TYPE_POSSIBLE_FEATURES = Map.ofEntries(
            Map.entry(CallItem.class, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(ColorItem.class,
                    EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE, EntityFeatures.DIM, EntityFeatures.COLOR,
                            EntityFeatures.COLOR_TEMPERATURE)),
            Map.entry(ContactItem.class, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(DateTimeItem.class, EnumSet.of(EntityFeatures.MEDIA_POSITION)), // EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(DimmerItem.class,
                    EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE, EntityFeatures.DIM, EntityFeatures.VOLUME,
                            EntityFeatures.TARGET_TEMPERATURE, EntityFeatures.VOLUME_UP_DOWN, EntityFeatures.SEEK,
                            EntityFeatures.POSITION)),
            // , EntityFeatures.TILT_POSITION
            // TODO solution for mediabrowser?
            Map.entry(GroupItem.class,
                    EnumSet.of(EntityFeatures.BROWSE_MEDIA, EntityFeatures.PLAY_MEDIA, EntityFeatures.SEARCH_MEDIA)),
            Map.entry(ImageItem.class, EnumSet.of(EntityFeatures.MEDIA_IMAGE_URL)),
            Map.entry(LocationItem.class, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(NumberItem.class,
                    EnumSet.of(EntityFeatures.COLOR_TEMPERATURE, EntityFeatures.CURRENT_TEMPERATURE,
                            EntityFeatures.TARGET_TEMPERATURE, // EntityFeatures.TARGET_TEMPERATURE_RANGE,
                            EntityFeatures.VOLUME, EntityFeatures.MEDIA_POSITION, EntityFeatures.MEDIA_DURATION,
                            EntityFeatures.POSITION, EntityFeatures.VALUE, EntityFeatures.TRANSITION)), // EntityFeatures.TILT_POSITION
            Map.entry(PlayerItem.class,
                    EnumSet.of(EntityFeatures.PLAY_PAUSE, EntityFeatures.PREVIOUS, EntityFeatures.NEXT,
                            EntityFeatures.FAST_FORWARD, EntityFeatures.REWIND)),
            Map.entry(RollershutterItem.class,
                    EnumSet.of(EntityFeatures.OPEN, EntityFeatures.CLOSE, EntityFeatures.STOP,
                            EntityFeatures.POSITION)),
            // , EntityFeatures.TILT,EntityFeatures.TILT_STOP, EntityFeatures.TILT_POSITION
            Map.entry(StringItem.class, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE, EntityFeatures.DIM,
                    EntityFeatures.COLOR, EntityFeatures.COLOR_TEMPERATURE, EntityFeatures.PRESS, EntityFeatures.HEAT,
                    EntityFeatures.COOL, EntityFeatures.FAN, EntityFeatures.VOLUME, EntityFeatures.VOLUME_UP_DOWN,
                    EntityFeatures.MUTE_TOGGLE, EntityFeatures.MUTE, EntityFeatures.UNMUTE, EntityFeatures.PLAY_PAUSE,
                    EntityFeatures.STOP, EntityFeatures.PREVIOUS, EntityFeatures.NEXT, EntityFeatures.FAST_FORWARD,
                    EntityFeatures.REWIND, EntityFeatures.REPEAT, EntityFeatures.SHUFFLE, EntityFeatures.SEEK,
                    EntityFeatures.MEDIA_POSITION, EntityFeatures.MEDIA_DURATION, EntityFeatures.MEDIA_TITLE,
                    EntityFeatures.MEDIA_ARTIST, EntityFeatures.MEDIA_ALBUM, EntityFeatures.MEDIA_IMAGE_URL,
                    EntityFeatures.MEDIA_TYPE, EntityFeatures.DPAD, EntityFeatures.NUMPAD, EntityFeatures.HOME,
                    EntityFeatures.MENU, EntityFeatures.CONTEXT_MENU, EntityFeatures.GUIDE, EntityFeatures.INFO,
                    EntityFeatures.COLOR_BUTTONS, EntityFeatures.CHANNEL_SWITCHER, EntityFeatures.SELECT_SOURCE,
                    EntityFeatures.SELECT_SOUND_MODE, EntityFeatures.EJECT, EntityFeatures.OPEN_CLOSE,
                    EntityFeatures.AUDIO_TRACK, EntityFeatures.SUBTITLE, EntityFeatures.RECORD, EntityFeatures.SETTINGS,
                    EntityFeatures.OPEN, EntityFeatures.CLOSE, EntityFeatures.SEND_CMD, EntityFeatures.SEND_IR,
                    EntityFeatures.LEARN_IR, EntityFeatures.BROWSE_MEDIA, EntityFeatures.PLAY_MEDIA,
                    EntityFeatures.SEARCH_MEDIA // TODO solution for mediabrowser?
            /* , EntityFeatures.CLEAR_PLAYLIST, EntityFeatures.SEARCH_MEDIA_CLASSES */
            )),
            // , EntityFeatures.POSITION, EntityFeatures.TILT,EntityFeatures.TILT_STOP, EntityFeatures.TILT_POSITION
            Map.entry(SwitchItem.class, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE,
                    EntityFeatures.MUTE_TOGGLE, EntityFeatures.MUTE, EntityFeatures.UNMUTE, EntityFeatures.RECORD,
                    EntityFeatures.FAST_FORWARD, EntityFeatures.REWIND, EntityFeatures.REPEAT, EntityFeatures.SHUFFLE,
                    EntityFeatures.OPEN, EntityFeatures.CLOSE, EntityFeatures.OPEN_CLOSE)));

    @SuppressWarnings("null")
    public static final Map<EntityType, EnumSet<EntityFeatures>> ENTTIY_TYPE_SUPPORTED_FEATURES = Map.ofEntries(
            Map.entry(EntityType.BUTTON, EnumSet.of(EntityFeatures.PRESS)),
            Map.entry(
                    EntityType.CLIMATE,
                    EnumSet.of(
                            EntityFeatures.ON_OFF, EntityFeatures.HEAT, EntityFeatures.COOL,
                            EntityFeatures.CURRENT_TEMPERATURE, EntityFeatures.TARGET_TEMPERATURE,
                            EntityFeatures.TARGET_TEMPERATURE_RANGE, EntityFeatures.FAN)),
            Map.entry(EntityType.COVER,
                    EnumSet.of(EntityFeatures.STOP, EntityFeatures.OPEN, EntityFeatures.CLOSE, EntityFeatures.POSITION,
                            EntityFeatures.TILT, EntityFeatures.TILT_STOP, EntityFeatures.TILT_POSITION)),
            Map.entry(EntityType.IR_EMITTER, EnumSet.of(EntityFeatures.SEND_IR, EntityFeatures.LEARN_IR)),
            Map.entry(EntityType.LIGHT,
                    EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE, EntityFeatures.DIM, EntityFeatures.COLOR,
                            EntityFeatures.COLOR_TEMPERATURE)),
            Map.entry(EntityType.MEDIA_PLAYER, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE,
                    EntityFeatures.VOLUME, EntityFeatures.VOLUME_UP_DOWN, EntityFeatures.MUTE_TOGGLE,
                    EntityFeatures.MUTE, EntityFeatures.UNMUTE, EntityFeatures.PLAY_PAUSE, EntityFeatures.STOP,
                    EntityFeatures.PREVIOUS, EntityFeatures.NEXT, EntityFeatures.FAST_FORWARD, EntityFeatures.REWIND,
                    EntityFeatures.REPEAT, EntityFeatures.SHUFFLE, EntityFeatures.SEEK, EntityFeatures.MEDIA_POSITION,
                    EntityFeatures.MEDIA_DURATION, EntityFeatures.MEDIA_TITLE, EntityFeatures.MEDIA_ARTIST,
                    EntityFeatures.MEDIA_ALBUM, EntityFeatures.MEDIA_IMAGE_URL, EntityFeatures.MEDIA_TYPE,
                    EntityFeatures.DPAD, EntityFeatures.NUMPAD, EntityFeatures.HOME, EntityFeatures.MENU,
                    EntityFeatures.CONTEXT_MENU, EntityFeatures.GUIDE, EntityFeatures.INFO,
                    EntityFeatures.COLOR_BUTTONS, EntityFeatures.CHANNEL_SWITCHER, EntityFeatures.SELECT_SOURCE,
                    EntityFeatures.SELECT_SOUND_MODE, EntityFeatures.EJECT, EntityFeatures.OPEN_CLOSE,
                    EntityFeatures.AUDIO_TRACK, EntityFeatures.SUBTITLE, EntityFeatures.RECORD, EntityFeatures.SETTINGS,
                    EntityFeatures.SEND_CMD, EntityFeatures.BROWSE_MEDIA, EntityFeatures.PLAY_MEDIA,
                    EntityFeatures.CLEAR_PLAYLIST, EntityFeatures.SEARCH_MEDIA, EntityFeatures.SEARCH_MEDIA_CLASSES)),
            Map.entry(EntityType.NUMBER, EnumSet.of(EntityFeatures.VALUE, EntityFeatures.TRANSITION)),
            Map.entry(EntityType.REMOTE, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE, EntityFeatures.DIM,
                    EntityFeatures.PLAY_PAUSE, EntityFeatures.PREVIOUS, EntityFeatures.NEXT,
                    EntityFeatures.FAST_FORWARD, EntityFeatures.REWIND, EntityFeatures.VOLUME,
                    EntityFeatures.VOLUME_UP_DOWN, EntityFeatures.MUTE_TOGGLE, EntityFeatures.MUTE,
                    EntityFeatures.UNMUTE, EntityFeatures.REPEAT, EntityFeatures.SHUFFLE, EntityFeatures.DPAD,
                    EntityFeatures.NUMPAD, EntityFeatures.HOME, EntityFeatures.MENU, EntityFeatures.CONTEXT_MENU,
                    EntityFeatures.GUIDE, EntityFeatures.INFO, EntityFeatures.COLOR_BUTTONS,
                    EntityFeatures.CHANNEL_SWITCHER, EntityFeatures.EJECT, EntityFeatures.OPEN_CLOSE,
                    EntityFeatures.AUDIO_TRACK, EntityFeatures.SUBTITLE, EntityFeatures.RECORD, EntityFeatures.SETTINGS,
                    EntityFeatures.OPEN, EntityFeatures.CLOSE, EntityFeatures.STOP, EntityFeatures.SEND_CMD)),
            // , EntityFeatures.TILT,EntityFeatures.TILT_STOP
            // Map.entry(EntityType.REMOTE,EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE,
            // EntityFeatures.SEND_CMD)),
            Map.entry(EntityType.SELECT, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(EntityType.SENSOR, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(EntityType.SWITCH, EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.TOGGLE)),
            Map.entry(EntityType.VOICE_ASSISTANT,
                    EnumSet.of(EntityFeatures.TRANSCRIPTION, EntityFeatures.RESPONSE_TEXT,
                            EntityFeatures.RESPONSE_SPEECH)),
            Map.entry(EntityType.WEBVIEW, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(EntityType.ENTITY, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(EntityType.EMPTY, EnumSet.noneOf(EntityFeatures.class)),
            Map.entry(EntityType.OTHER, EnumSet.noneOf(EntityFeatures.class)));

    @SuppressWarnings("null")
    public static final Map<Class<?>, EnumSet<EntityType>> ITEM_TYPE_ENTITY_TYPE = Map.ofEntries(
            Map.entry(CallItem.class, EnumSet.noneOf(EntityType.class)),
            Map.entry(ColorItem.class, EnumSet.of(EntityType.LIGHT, EntityType.NUMBER)),
            Map.entry(ContactItem.class, EnumSet.of(EntityType.SENSOR)),
            Map.entry(DateTimeItem.class, EnumSet.of(EntityType.MEDIA_PLAYER, EntityType.SENSOR)),
            Map.entry(DimmerItem.class,
                    EnumSet.of(EntityType.COVER, EntityType.LIGHT, EntityType.MEDIA_PLAYER, EntityType.NUMBER,
                            EntityType.SWITCH)),
            Map.entry(GroupItem.class,
                    EnumSet.of(EntityType.BUTTON, EntityType.CLIMATE, EntityType.COVER, EntityType.LIGHT,
                            EntityType.MEDIA_PLAYER, EntityType.REMOTE, EntityType.SENSOR, EntityType.SWITCH)),
            Map.entry(ImageItem.class, EnumSet.noneOf(EntityType.class)),
            Map.entry(LocationItem.class, EnumSet.noneOf(EntityType.class)),
            Map.entry(NumberItem.class,
                    EnumSet.of(EntityType.CLIMATE, EntityType.COVER, EntityType.MEDIA_PLAYER, EntityType.NUMBER,
                            EntityType.REMOTE, EntityType.SENSOR)),
            Map.entry(PlayerItem.class, EnumSet.of(EntityType.MEDIA_PLAYER, EntityType.SWITCH)),
            Map.entry(RollershutterItem.class, EnumSet.of(EntityType.COVER, EntityType.SWITCH)),
            Map.entry(StringItem.class,
                    EnumSet.of(EntityType.BUTTON, EntityType.CLIMATE, EntityType.COVER, EntityType.IR_EMITTER,
                            EntityType.REMOTE, EntityType.SELECT, EntityType.SENSOR, EntityType.WEBVIEW)),
            // For now StringItem minimized (if necessary to extend, also extend code in EntityFactory)
            // Map.entry(StringItem.class,
            // EnumSet.of(EntityType.BUTTON, EntityType.CLIMATE, EntityType.COVER, EntityType.IR_EMITTER,
            // EntityType.LIGHT, EntityType.MEDIA_PLAYER, EntityType.REMOTE, EntityType.SENSOR,
            // EntityType.SWITCH)),
            Map.entry(SwitchItem.class, EnumSet.of(EntityType.BUTTON, EntityType.COVER, EntityType.LIGHT,
                    EntityType.MEDIA_PLAYER, EntityType.SENSOR, EntityType.SWITCH))); // EntityType.REMOTE,

    public static final Set<Class<?>> getItemTypeForFeature(EntityFeatures features) {
        return ITEM_TYPE_POSSIBLE_FEATURES.entrySet().stream().filter(e -> e.getValue().contains(features))
                .map(e -> e.getKey()).collect(Collectors.toSet());
    }

    public static final EnumSet<EntityFeatures> getFeaturesForEntityType(EntityType entityType) {
        EnumSet<EntityFeatures> result = ENTTIY_TYPE_SUPPORTED_FEATURES.get(entityType);
        if (Objects.isNull(result)) {
            return EnumSet.noneOf(EntityFeatures.class);
        } else {
            return result;
        }
    }

    @SuppressWarnings("null")
    public static final EnumSet<EntityFeatures> getFeaturesForEntityFromItem(EntityType entityType, Class<?> itemType) {
        if (Objects.isNull(ENTTIY_TYPE_SUPPORTED_FEATURES.get(entityType))
                || Objects.isNull(ITEM_TYPE_POSSIBLE_FEATURES.get(itemType))) {
            return EnumSet.noneOf(EntityFeatures.class);
        }
        EnumSet<EntityFeatures> entityFeatures = ENTTIY_TYPE_SUPPORTED_FEATURES.get(entityType).clone();
        EnumSet<EntityFeatures> itemFeatures = ITEM_TYPE_POSSIBLE_FEATURES.get(itemType).clone();
        entityFeatures.retainAll(itemFeatures);
        return entityFeatures;
    }

    @SuppressWarnings("null")
    public static final Boolean hasItemClassFeaturesForEntityType(Class<?> itemClass, EntityType entityType) {
        EnumSet<EntityFeatures> entityTypeFeatures = ENTTIY_TYPE_SUPPORTED_FEATURES.get(entityType).clone();
        EnumSet<EntityFeatures> itemTypeFeatures = ITEM_TYPE_POSSIBLE_FEATURES.get(itemClass).clone();
        if (Objects.isNull(entityTypeFeatures) || Objects.isNull(itemTypeFeatures)) {
            return false;
        }
        entityTypeFeatures.retainAll(itemTypeFeatures);
        return !entityTypeFeatures.isEmpty();
    }

    public static final Boolean contains(EntityType entityType, EntityFeatures feature) {
        Optional<EnumSet<EntityFeatures>> features = Optional.ofNullable(ENTITY_TYPE_DEFAULT_FEATURES.get(entityType));
        return features.isPresent() ? features.get().contains(feature) : false;
    }
}
