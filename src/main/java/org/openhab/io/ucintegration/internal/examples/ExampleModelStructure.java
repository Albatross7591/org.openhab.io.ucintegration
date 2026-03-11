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
package org.openhab.io.ucintegration.internal.examples;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.EXAMPLES_ROOT_NODE;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.SEMANTICS_NAMESPACE;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.SEMANTICS_VALUE_EQUIPEMENT;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.SEMANTICS_VALUE_POINT;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.i18n.UnitProvider;
import org.openhab.core.items.GroupItem;
import org.openhab.core.library.items.ColorItem;
import org.openhab.core.library.items.ContactItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.ImageItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.PlayerItem;
import org.openhab.core.library.items.RollershutterItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;
import org.openhab.core.library.types.ArithmeticGroupFunction;
import org.openhab.core.library.types.OnOffType;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataParameterNames;
import org.openhab.io.ucintegration.internal.uc.entity.button.ButtonFeature;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateFeature;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverFeature;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitterFeature;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightFeature;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerFeature;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteFeature;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchFeature;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * this class builds (or removes) the examples to show possibilities for configuring UC entities
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ExampleModelStructure {

    public static void buildModelStructure() {
        final HashSet<String> equipmentTag = new HashSet<String>(Set.of(SEMANTICS_VALUE_EQUIPEMENT));
        final HashSet<String> pointTag = new HashSet<String>(Set.of(SEMANTICS_VALUE_POINT));

        final UnitProvider unitProvider = (UnitProvider) UcIntegrationServiceContext.getTranslationProvider();

        HashMap<String, Object> config = new HashMap<>();

        GroupItem groupRoot = ItemFunctions.addGroupItem(EXAMPLES_ROOT_NODE, "UC integration examples", equipmentTag);
        MetadataFunctions.addMetadata(SEMANTICS_NAMESPACE, groupRoot, SEMANTICS_VALUE_EQUIPEMENT);

        // Button group
        GroupItem groupButton = ItemFunctions.addGroupItem("UcButtonGroup", "UC button", EXAMPLES_ROOT_NODE,
                equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.BUTTON);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH button example");
        MetadataFunctions.addMetadata(groupButton, MetadataParameterNames.Values.GROUP, config);

        StringItem buttonStringItem1 = (StringItem) ItemFunctions.addItem(new StringItem("OhButtonString1"),
                "OH button command 1", groupButton.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, ButtonFeature.PRESS);
        config.put("command", "command1");
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.BUTTON);
        MetadataFunctions.addMetadata(buttonStringItem1, MetadataParameterNames.Values.MEMBER, config);

        StringItem buttonStringItem2 = (StringItem) ItemFunctions.addItem(new StringItem("OhButtonString2"),
                "OH button command 2", groupButton.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, ButtonFeature.PRESS);
        config.put("command", "command2");
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.BUTTON);
        MetadataFunctions.addMetadata(buttonStringItem2, MetadataParameterNames.Values.MEMBER, config);

        // Climate group
        GroupItem groupClimate = ItemFunctions.addGroupItem("UcClimateGroup", "UC climate", EXAMPLES_ROOT_NODE,
                equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.CLIMATE);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH adv climate example");
        MetadataFunctions.addMetadata(groupClimate, MetadataParameterNames.Values.GROUP, config);

        NumberItem climateNumberItemCurrent = (NumberItem) ItemFunctions.addItem(
                new NumberItem("Number:Temperature", "OhClimateCurrentTemperatureNumber", unitProvider),
                "OH climate current temperature", groupClimate.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, ClimateFeature.CURRENT_TEMPERATURE);
        MetadataFunctions.addMetadata(climateNumberItemCurrent, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem climateSwitchItem = (SwitchItem) ItemFunctions.addItem(new SwitchItem("OhClimateOnOffSwitch"),
                "OH climate on/off", groupClimate.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, ClimateFeature.ON_OFF);
        MetadataFunctions.addMetadata(climateSwitchItem, MetadataParameterNames.Values.MEMBER, config);

        NumberItem climateNumberItemTarget = (NumberItem) ItemFunctions.addItem(
                new NumberItem("Number:Temperature", "OhClimateTargetTemperatureNumber", unitProvider),
                "OH climate target temperature", groupClimate.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, ClimateFeature.TARGET_TEMPERATURE);
        config.put("min_temperature", 10);
        config.put("max_temperature", 30);
        config.put("target_temperature_step", 0.25);
        MetadataFunctions.addMetadata(climateNumberItemTarget, MetadataParameterNames.Values.MEMBER, config);

        StringItem climateStringItem = (StringItem) ItemFunctions.addItem(new StringItem("OhClimateHvacString"),
                "OH climate hvac mode", groupClimate.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(ClimateFeature.COOL, ClimateFeature.HEAT)).toUpperCase());
        MetadataFunctions.addMetadata(climateStringItem, MetadataParameterNames.Values.MEMBER, config);

        // Cover group
        GroupItem groupCover = ItemFunctions.addGroupItem("UcCoverGroup", "UC cover", EXAMPLES_ROOT_NODE, equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.COVER);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH adv cover example");
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, CoverDeviceClass.CURTAIN);
        MetadataFunctions.addMetadata(groupCover, MetadataParameterNames.Values.GROUP, config);

        SwitchItem coverSwitchItemOpenClose = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhCoverOpenCloseSwitch"), "OH cover open/close", groupCover.getName(),
                Set.of("Opening", "Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(CoverFeature.OPEN, CoverFeature.CLOSE)).toUpperCase());
        MetadataFunctions.addMetadata(coverSwitchItemOpenClose, MetadataParameterNames.Values.MEMBER, config);

        NumberItem coverNumberItem = (NumberItem) ItemFunctions.addItem(new NumberItem("OhCoverPositionNumber"),
                "OH cover position", groupCover.getName(), Set.of("OpenLevel"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, CoverFeature.POSITION);
        MetadataFunctions.addMetadata(coverNumberItem, MetadataParameterNames.Values.MEMBER, config);

        RollershutterItem coverRollershutter = (RollershutterItem) ItemFunctions.addItem(
                new RollershutterItem("OhCoverRollershutter"), "OH cover rollershutter", groupCover.getName(),
                Set.of("OpenLevel"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(CoverFeature.POSITION, CoverFeature.OPEN, CoverFeature.CLOSE))
                        .toUpperCase());

        MetadataFunctions.addMetadata(coverRollershutter, MetadataParameterNames.Values.MEMBER, config);

        // Color light group
        GroupItem groupColorLight = ItemFunctions.addGroupItem("UcColorLightGroup", "UC color light",
                EXAMPLES_ROOT_NODE, equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.LIGHT);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH adv light example");
        MetadataFunctions.addMetadata(groupColorLight, MetadataParameterNames.Values.GROUP, config);

        SwitchItem lightSwitchItem = (SwitchItem) ItemFunctions.addItem(new SwitchItem("OhLightOnOffSwitch"),
                "OH light on/off", groupColorLight.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(LightFeature.ON_OFF, LightFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(lightSwitchItem, MetadataParameterNames.Values.MEMBER, config);

        DimmerItem lightDimmerItem = (DimmerItem) ItemFunctions.addItem(new DimmerItem("OhLightBrightnessDimmer"),
                "OH light brightness", groupColorLight.getName(), Set.of("Light", "Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, LightFeature.DIM);
        MetadataFunctions.addMetadata(lightDimmerItem, MetadataParameterNames.Values.MEMBER, config);

        ColorItem lightColorItem = (ColorItem) ItemFunctions.addItem(new ColorItem("OhLightHSBColor"), "OH light color",
                groupColorLight.getName(), Set.of("Light", "Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, LightFeature.COLOR);
        MetadataFunctions.addMetadata(lightColorItem, MetadataParameterNames.Values.MEMBER, config);

        NumberItem lichtNumberItem = (NumberItem) ItemFunctions.addItem(
                new NumberItem("Number:Temperature", "OhLightColorTemperatureNumber", unitProvider),
                "OH light color temperature", groupColorLight.getName(), Set.of("Control", "ColorTemperature"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, LightFeature.COLOR_TEMPERATURE);
        config.put("target_temperature_steps", 50);
        MetadataFunctions.addMetadata(lichtNumberItem, MetadataParameterNames.Values.MEMBER, config);

        // Mediaplayer group
        GroupItem groupMediaplayer = ItemFunctions.addGroupItem("UcMediaplayerGroup", "UC mediaplayer",
                EXAMPLES_ROOT_NODE, equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.MEDIAPLAYER);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH adv mediaplayer example");
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, MediaplayerDeviceClass.RECEIVER);
        MetadataFunctions.addMetadata(groupMediaplayer, MetadataParameterNames.Values.GROUP, config);

        NumberItem mediaplayerDateTimeItem = (NumberItem) ItemFunctions.addItem(
                new NumberItem("OhMediaplayerDurationNumber"), "OH mediaplayer media duration",
                groupMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MEDIA_DURATION);
        MetadataFunctions.addMetadata(mediaplayerDateTimeItem, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemTitle = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerTitleString"), "OH mediaplayer media title", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MEDIA_TITLE);
        MetadataFunctions.addMetadata(mediaplayerStringItemTitle, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemArtist = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerArtistString"), "OH mediaplayer media artist", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MEDIA_ARTIST);
        MetadataFunctions.addMetadata(mediaplayerStringItemArtist, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemAlbum = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerAlbumString"), "OH mediaplayer media album", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MEDIA_ALBUM);
        MetadataFunctions.addMetadata(mediaplayerStringItemAlbum, MetadataParameterNames.Values.MEMBER, config);

        ImageItem mediaplayerImageItem = (ImageItem) ItemFunctions.addItem(new ImageItem("OhMediaplayerImage"),
                "OH mediaplayer media (image)", groupMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MEDIA_IMAGE_URL);
        MetadataFunctions.addMetadata(mediaplayerImageItem, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemImageUrl = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerImageUrlString"), "OH mediaplayer media (url)", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MEDIA_IMAGE_URL);
        MetadataFunctions.addMetadata(mediaplayerStringItemImageUrl, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemMediaType = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerMediaTypeString"), "OH mediaplayer media media type",
                groupMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MEDIA_TYPE);
        MetadataFunctions.addMetadata(mediaplayerStringItemMediaType, MetadataParameterNames.Values.MEMBER, config);

        PlayerItem mediaplayerPlayerItem = (PlayerItem) ItemFunctions.addItem(new PlayerItem("OhMediaplayerPlayer"),
                "OH mediaplayer player", groupMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(MediaplayerFeature.PLAY_PAUSE, MediaplayerFeature.NEXT,
                        MediaplayerFeature.PREVIOUS, MediaplayerFeature.REWIND, MediaplayerFeature.FAST_FORWARD))
                        .toUpperCase());
        MetadataFunctions.addMetadata(mediaplayerPlayerItem, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem mediaplayerSwitchItem = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhMediaplayerOnOffSwitch"), "OH mediaplayer on/off", groupMediaplayer.getName(),
                Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, String
                .join(",", MediaplayerFeature.ON_OFF.toString(), MediaplayerFeature.TOGGLE.toString()).toUpperCase());
        MetadataFunctions.addMetadata(mediaplayerSwitchItem, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem mediaplayerSwitchItemRecord = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhMediaplayerRecordSwitch"), "OH mediaplayer record", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.RECORD);
        MetadataFunctions.addMetadata(mediaplayerSwitchItemRecord, MetadataParameterNames.Values.MEMBER, config);

        NumberItem mediaplayerNumberItem = (NumberItem) ItemFunctions.addItem(
                new NumberItem("OhMediaplayerPositionNumber"), "OH mediaplayer position", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MEDIA_POSITION);
        MetadataFunctions.addMetadata(mediaplayerNumberItem, MetadataParameterNames.Values.MEMBER, config);

        DimmerItem mediaplayerDimmerItem = (DimmerItem) ItemFunctions.addItem(
                new DimmerItem("OhMediaplayerVolumeDimmer"), "OH mediaplayer volume", groupMediaplayer.getName(),
                Set.of("Control", "SoundVolume"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(MediaplayerFeature.VOLUME, MediaplayerFeature.VOLUME_UP_DOWN))
                        .toUpperCase());
        MetadataFunctions.addMetadata(mediaplayerDimmerItem, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem mediaplayerSwitchItemMute = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhMediaplayerMuteSwitch"), "OH mediaplayer mute", groupMediaplayer.getName(),
                Set.of("SoundVolume", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, Utils
                .enumerationToString(EnumSet.of(MediaplayerFeature.MUTE, MediaplayerFeature.UNMUTE)).toUpperCase());
        MetadataFunctions.addMetadata(mediaplayerSwitchItemMute, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem mediaplayerSwitchItemRepeat = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhMediaplayerRepeatSwitch"), "OH mediaplayer repeat (on/off)",
                groupMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.REPEAT);
        MetadataFunctions.addMetadata(mediaplayerSwitchItemRepeat, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemRepeat = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerRepeatString"), "OH mediaplayer repeat (mode)", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.REPEAT);
        MetadataFunctions.addMetadata(mediaplayerStringItemRepeat, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem mediaplayerSwitchItemShuffle = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhMediaplayerShuffleSwitch"), "OH mediaplayer shuffle (on/off)",
                groupMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.SHUFFLE);
        MetadataFunctions.addMetadata(mediaplayerSwitchItemShuffle, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemShuffle = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerShuffleString"), "OH mediaplayer shuffle (mode)",
                groupMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.SHUFFLE);
        MetadataFunctions.addMetadata(mediaplayerStringItemShuffle, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemChannel = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerChannelString"), "OH mediaplayer channel switcher",
                groupMediaplayer.getName(), Set.of("Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.CHANNEL_SWITCHER);
        MetadataFunctions.addMetadata(mediaplayerStringItemChannel, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemSource = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerSourceString"), "OH mediaplayer source", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.SELECT_SOURCE);
        MetadataFunctions.addMetadata(mediaplayerStringItemSource, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemSound = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerSoundString"), "OH mediaplayer sound mode", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.SELECT_SOUND_MODE);
        MetadataFunctions.addMetadata(mediaplayerStringItemSound, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemAudio = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerAudioString"), "OH mediaplayer audio track", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.AUDIO_TRACK);
        MetadataFunctions.addMetadata(mediaplayerStringItemAudio, MetadataParameterNames.Values.MEMBER, config);

        StringItem mediaplayerStringItemOutput = (StringItem) ItemFunctions.addItem(
                new StringItem("OhMediaplayerOutputString"), "OH mediaplayer output", groupMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.SEND_CMD);
        config.put(MetadataParameterNames.ConfigKeys.OPTION_COMMANDS, "speaker, headphone");
        config.put(MetadataParameterNames.ConfigKeys.COMMAND_PREFIX, "output");
        MetadataFunctions.addMetadata(mediaplayerStringItemOutput, MetadataParameterNames.Values.MEMBER, config);

        // Remote group (device)
        GroupItem groupRemoteDevice = ItemFunctions.addGroupItem("UcRemoteGroupDevice", "UC remote (device)",
                EXAMPLES_ROOT_NODE, equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.REMOTE);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH adv remote example (device)");
        MetadataFunctions.addMetadata(groupRemoteDevice, MetadataParameterNames.Values.GROUP, config);

        StringItem remoteDeviceActionStringItem = (StringItem) ItemFunctions.addItem(
                new StringItem("OhRemoteDeviceActionString"), "OH device action", groupRemoteDevice.getName(),
                Set.of("Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, RemoteFeature.SEND_CMD);
        config.put(MetadataParameterNames.ConfigKeys.OPTION_COMMANDS, "start, stop");
        config.put(MetadataParameterNames.ConfigKeys.COMMAND_PREFIX, "action");
        MetadataFunctions.addMetadata(remoteDeviceActionStringItem, MetadataParameterNames.Values.MEMBER, config);

        StringItem remoteDeviceProgramStringItem = (StringItem) ItemFunctions.addItem(
                new StringItem("OhRemoteDeviceProgramString"), "OH device program", groupRemoteDevice.getName(),
                Set.of("Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, RemoteFeature.SEND_CMD);
        config.put(MetadataParameterNames.ConfigKeys.OPTION_COMMANDS, "short, long");
        config.put(MetadataParameterNames.ConfigKeys.COMMAND_PREFIX, "program");
        MetadataFunctions.addMetadata(remoteDeviceProgramStringItem, MetadataParameterNames.Values.MEMBER, config);

        // Remote group (light)
        GroupItem groupRemoteLight = ItemFunctions.addGroupItem("UcRemoteGroupLight", "UC remote (light)",
                EXAMPLES_ROOT_NODE, equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.REMOTE);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH adv remote example (light)");
        MetadataFunctions.addMetadata(groupRemoteLight, MetadataParameterNames.Values.GROUP, config);

        SwitchItem remoteLightSwitchItem = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhRemoteLightOnOffSwitch"), "OH light on/off", groupRemoteLight.getName(),
                Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(RemoteFeature.ON_OFF, RemoteFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(remoteLightSwitchItem, MetadataParameterNames.Values.MEMBER, config);

        DimmerItem remoteLightDimmerItem = (DimmerItem) ItemFunctions.addItem(
                new DimmerItem("OhRemoteLightBrightnessDimmer"), "OH light brightness", groupRemoteLight.getName(),
                Set.of("Light", "Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, LightFeature.DIM);
        MetadataFunctions.addMetadata(remoteLightDimmerItem, MetadataParameterNames.Values.MEMBER, config);

        StringItem remoteLightStringItem = (StringItem) ItemFunctions.addItem(
                new StringItem("OhRemoteLightSceneString"), "OH light scene", groupRemoteLight.getName(),
                Set.of("Light", "Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, RemoteFeature.SEND_CMD);
        MetadataFunctions.addMetadata(remoteLightStringItem, MetadataParameterNames.Values.MEMBER, config);

        // Remote group (mediaplayer)
        GroupItem groupRemoteMediaplayer = ItemFunctions.addGroupItem("UcRemoteGroupMediaplayer",
                "UC remote (mediaplayer)", EXAMPLES_ROOT_NODE, equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.REMOTE);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH adv remote example (mediaplayer)");
        MetadataFunctions.addMetadata(groupRemoteMediaplayer, MetadataParameterNames.Values.GROUP, config);

        PlayerItem remotePlayerItem = (PlayerItem) ItemFunctions.addItem(new PlayerItem("OhRemoteMediaPlayer"),
                "OH mediaplayer player", groupRemoteMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(MediaplayerFeature.PLAY_PAUSE, MediaplayerFeature.NEXT,
                        MediaplayerFeature.PREVIOUS, MediaplayerFeature.REWIND, MediaplayerFeature.FAST_FORWARD))
                        .toUpperCase());
        MetadataFunctions.addMetadata(remotePlayerItem, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem remoteSwitchItem = (SwitchItem) ItemFunctions.addItem(new SwitchItem("OhRemoteMediaOnOffSwitch"),
                "OH mediaplayer on/off", groupRemoteMediaplayer.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(RemoteFeature.ON_OFF, RemoteFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(remoteSwitchItem, MetadataParameterNames.Values.MEMBER, config);

        StringItem remoteStringItemStop = (StringItem) ItemFunctions.addItem(new StringItem("OhRemoteMediaStopString"),
                "OH mediaplayer stop", groupRemoteMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.STOP);
        MetadataFunctions.addMetadata(remoteStringItemStop, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem remoteSwitchItemRecord = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhRemoteMediaRecordSwitch"), "OH mediaplayer record", groupRemoteMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.RECORD);
        MetadataFunctions.addMetadata(remoteSwitchItemRecord, MetadataParameterNames.Values.MEMBER, config);

        DimmerItem remoteDimmerItemVolume = (DimmerItem) ItemFunctions.addItem(
                new DimmerItem("OhRemoteMediaVolumeDimmer"), "OH mediaplayer volume", groupRemoteMediaplayer.getName(),
                Set.of("Control", "SoundVolume"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(MediaplayerFeature.VOLUME, MediaplayerFeature.VOLUME_UP_DOWN))
                        .toUpperCase());
        MetadataFunctions.addMetadata(remoteDimmerItemVolume, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem remoteSwitchItemMute = (SwitchItem) ItemFunctions.addItem(new SwitchItem("OhRemoteMediaMuteSwitch"),
                "OH mediaplayer mute", groupRemoteMediaplayer.getName(), Set.of("SoundVolume", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.MUTE_TOGGLE);
        MetadataFunctions.addMetadata(remoteSwitchItemMute, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem remoteSwitchItemRepeat = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhRemoteMediaRepeatSwitch"), "OH mediaplayer repeat (on/off)",
                groupRemoteMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.REPEAT);
        MetadataFunctions.addMetadata(remoteSwitchItemRepeat, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem remoteSwitchItemShuffle = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhRemoteMediaShuffleSwitch"), "OH mediaplayer shuffle (on/off)",
                groupRemoteMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, MediaplayerFeature.SHUFFLE);
        MetadataFunctions.addMetadata(remoteSwitchItemShuffle, MetadataParameterNames.Values.MEMBER, config);

        StringItem remoteStringItemSource = (StringItem) ItemFunctions.addItem(
                new StringItem("OhRemoteMediaSourceString"), "OH mediaplayer source", groupRemoteMediaplayer.getName(),
                pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, RemoteFeature.SEND_CMD.toString());
        MetadataFunctions.addMetadata(remoteStringItemSource, MetadataParameterNames.Values.MEMBER, config);

        StringItem remoteStringItemSound = (StringItem) ItemFunctions.addItem(
                new StringItem("OhRemoteMediaSoundString"), "OH mediaplayer sound mode",
                groupRemoteMediaplayer.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, RemoteFeature.SEND_CMD.toString());
        MetadataFunctions.addMetadata(remoteStringItemSound, MetadataParameterNames.Values.MEMBER, config);

        // Switch group
        GroupItem groupSwitch = ItemFunctions.addGroupItem("UcSwitchGroup", "UC switch", EXAMPLES_ROOT_NODE,
                equipmentTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.TYPE, MetadataParameterNames.TypeNames.SWITCH);
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH adv switch example");
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, SwitchDeviceClass.OUTLET);
        MetadataFunctions.addMetadata(groupSwitch, MetadataParameterNames.Values.GROUP, config);

        SwitchItem switchSwitchItem1 = (SwitchItem) ItemFunctions.addItem(new SwitchItem("OhSwitchSwitchItem1"),
                "OH on/off switch 1 (group member)", groupSwitch.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(LightFeature.ON_OFF, LightFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(switchSwitchItem1, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem switchSwitchItem2 = (SwitchItem) ItemFunctions.addItem(new SwitchItem("OhSwitchSwitchItem2"),
                "OH on/off switch 2 (group member)", groupSwitch.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(LightFeature.ON_OFF, LightFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(switchSwitchItem2, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem switchSwitchItem3 = (SwitchItem) ItemFunctions.addItem(new SwitchItem("OhSwitchSwitchItem3"),
                "OH on/off switch 3 (stand alone)", groupSwitch.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, SwitchDeviceClass.SWITCH);
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(LightFeature.ON_OFF, LightFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(switchSwitchItem3, MetadataParameterNames.TypeNames.SWITCH, config);

        // Single OH items

        ColorItem colorItem = (ColorItem) ItemFunctions.addItem(new ColorItem("OhColorItem"), "OH color light",
                groupRoot.getName(), Set.of("Light", "Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(LightFeature.ON_OFF, LightFeature.TOGGLE, LightFeature.DIM))
                        .toUpperCase());
        MetadataFunctions.addMetadata(colorItem, MetadataParameterNames.TypeNames.LIGHT, config);

        ColorItem colorItemWithColorTemp = (ColorItem) ItemFunctions.addItem(new ColorItem("OhColorItemColorTemp"),
                "OH color light with color temperature", groupRoot.getName(), Set.of("Control", "ColorTemperature"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(LightFeature.ON_OFF, LightFeature.TOGGLE, LightFeature.DIM,
                        LightFeature.COLOR, LightFeature.COLOR_TEMPERATURE)).toUpperCase());
        MetadataFunctions.addMetadata(colorItemWithColorTemp, MetadataParameterNames.TypeNames.LIGHT, config);

        ContactItem contactItemSensor = (ContactItem) ItemFunctions.addItem(new ContactItem("OhContactItem"),
                "OH contact", groupRoot.getName(), Set.of("OpenState"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, SensorDeviceClass.CUSTOM);
        MetadataFunctions.addMetadata(contactItemSensor, MetadataParameterNames.TypeNames.SENSOR, config);

        DimmerItem dimmerItem = (DimmerItem) ItemFunctions.addItem(new DimmerItem("OhDimmerItem"), "OH dimmer",
                groupRoot.getName(), Set.of("Light", "Control"));
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, LightFeature.DIM.toString());
        MetadataFunctions.addMetadata(dimmerItem, MetadataParameterNames.TypeNames.LIGHT, config);

        NumberItem numberItemTemperatuur = (NumberItem) ItemFunctions.addItem(
                new NumberItem("Number:Temperature", "OhNumberItemTemperatuur", unitProvider),
                "OH number (temperatuur)", groupRoot.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, SensorDeviceClass.TEMPERATURE);
        config.put("native_unit", "°C");
        config.put("decimals", 1);
        MetadataFunctions.addMetadata(numberItemTemperatuur, MetadataParameterNames.TypeNames.SENSOR, config);

        NumberItem numberItemCustom = (NumberItem) ItemFunctions.addItem(new NumberItem("OhNumberItemCustom"),
                "OH number (custom)", groupRoot.getName(), pointTag);
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, SensorDeviceClass.CUSTOM);
        config.put("custom_unit", "cm");
        config.put("decimals", 2);
        MetadataFunctions.addMetadata(numberItemCustom, MetadataParameterNames.TypeNames.SENSOR, config);

        PlayerItem playerItem = (PlayerItem) ItemFunctions.addItem(new PlayerItem("OhPlayerItem"), "OH player",
                groupRoot.getName(), Set.of("Control"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(MediaplayerFeature.PLAY_PAUSE, MediaplayerFeature.NEXT,
                        MediaplayerFeature.PREVIOUS, MediaplayerFeature.REWIND, MediaplayerFeature.FAST_FORWARD))
                        .toUpperCase());
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, MediaplayerDeviceClass.STREAMING_BOX);
        MetadataFunctions.addMetadata(playerItem, MetadataParameterNames.TypeNames.MEDIAPLAYER, config);

        RollershutterItem rollershutterItem = (RollershutterItem) ItemFunctions.addItem(
                new RollershutterItem("OhRollershutterItem"), "OH rollershutter", groupRoot.getName(),
                Set.of("OpenLevel"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(
                        EnumSet.of(CoverFeature.OPEN, CoverFeature.CLOSE, CoverFeature.POSITION, CoverFeature.STOP))
                        .toUpperCase());
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, CoverDeviceClass.BLIND);
        MetadataFunctions.addMetadata(rollershutterItem, MetadataParameterNames.TypeNames.COVER, config);

        SwitchItem switchItem = (SwitchItem) ItemFunctions.addItem(new SwitchItem("OhSwitchItem"), "OH switch",
                groupRoot.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(SwitchFeature.ON_OFF, SwitchFeature.TOGGLE)).toUpperCase());
        config.put(MetadataParameterNames.ConfigKeys.DEVICE, SwitchDeviceClass.OUTLET);
        MetadataFunctions.addMetadata(switchItem, MetadataParameterNames.TypeNames.SWITCH, config);

        // IR emitter
        StringItem stringItem = (StringItem) ItemFunctions.addItem(new StringItem("OhStringItemIrEmitter"),
                "OH string (IR emmitter)", groupRoot.getName());
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES, IrEmitterFeature.SEND_IR);
        MetadataFunctions.addMetadata(stringItem, MetadataParameterNames.TypeNames.IR_EMITTER, config);

        // Select
        StringItem stringItemSelect = (StringItem) ItemFunctions.addItem(new StringItem("OhStringItemSelect"),
                "OH string (Select)", groupRoot.getName());
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.OPTIONS, "option 1, option 2, option 4, option 3");
        MetadataFunctions.addMetadata(stringItemSelect, MetadataParameterNames.TypeNames.SELECT, config);

        SwitchItem baseItem = new SwitchItem("switchBaseItem");
        GroupItem groupSwitchWithFunction = ItemFunctions.addGroupItem("OhGroupWithFunction", "OH group with function",
                EXAMPLES_ROOT_NODE, equipmentTag, baseItem,
                new ArithmeticGroupFunction.Or(OnOffType.ON, OnOffType.OFF));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.NAME, "OH group with function example");
        MetadataFunctions.addMetadata(groupSwitchWithFunction, MetadataParameterNames.TypeNames.SENSOR, config);

        SwitchItem switchSwitchWithFunctionItem1 = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhGroupWithFunctionSwitchItem1"), "OH group on/off switch 1",
                groupSwitchWithFunction.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(SwitchFeature.ON_OFF, SwitchFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(switchSwitchWithFunctionItem1, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem switchSwitchWithFunctionItem2 = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhGroupWithFunctionSwitchItem2"), "OH group on/off switch 2",
                groupSwitchWithFunction.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(SwitchFeature.ON_OFF, SwitchFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(switchSwitchWithFunctionItem2, MetadataParameterNames.Values.MEMBER, config);

        SwitchItem switchSwitchWithFunctionItem3 = (SwitchItem) ItemFunctions.addItem(
                new SwitchItem("OhGroupWithFunctionSwitchItem3"), "OH group on/off switch 3",
                groupSwitchWithFunction.getName(), Set.of("Power", "Switch"));
        config.clear();
        config.put(MetadataParameterNames.ConfigKeys.FEATURES,
                Utils.enumerationToString(EnumSet.of(SwitchFeature.ON_OFF, SwitchFeature.TOGGLE)).toUpperCase());
        MetadataFunctions.addMetadata(switchSwitchWithFunctionItem3, MetadataParameterNames.Values.MEMBER, config);

        MappingRegistry.build();
    }

    public static void deleteModelStructure() {
        // Button group
        ItemFunctions.deleteItemByName("OhButtonString1");
        ItemFunctions.deleteItemByName("OhButtonString2");
        ItemFunctions.deleteItemByName("UcButtonGroup", true);
        ItemFunctions.deleteItemByName("OhClimateCurrentTemperatureNumber");
        ItemFunctions.deleteItemByName("OhClimateOnOffSwitch");
        ItemFunctions.deleteItemByName("OhClimateTargetTemperatureNumber");
        ItemFunctions.deleteItemByName("OhClimateHvacString");
        ItemFunctions.deleteItemByName("UcClimateGroup");
        ItemFunctions.deleteItemByName("OhCoverOpenCloseSwitch");
        ItemFunctions.deleteItemByName("OhCoverPositionNumber");
        ItemFunctions.deleteItemByName("OhCoverRollershutter");
        ItemFunctions.deleteItemByName("UcCoverGroup", true);
        ItemFunctions.deleteItemByName("OhLightOnOffSwitch");
        ItemFunctions.deleteItemByName("OhLightBrightnessDimmer");
        ItemFunctions.deleteItemByName("OhLightHSBColor");
        ItemFunctions.deleteItemByName("OhLightColorTemperatureNumber");
        ItemFunctions.deleteItemByName("UcColorLightGroup", true);
        ItemFunctions.deleteItemByName("OhMediaplayerDurationNumber");
        ItemFunctions.deleteItemByName("OhMediaplayerTitleString");
        ItemFunctions.deleteItemByName("OhMediaplayerArtistString");
        ItemFunctions.deleteItemByName("OhMediaplayerAlbumString");
        ItemFunctions.deleteItemByName("OhMediaplayerImage");
        ItemFunctions.deleteItemByName("OhMediaplayerImageUrlString");
        ItemFunctions.deleteItemByName("OhMediaplayerMediaTypeString");
        ItemFunctions.deleteItemByName("OhMediaplayerPlayer");
        ItemFunctions.deleteItemByName("OhMediaplayerOnOffSwitch");
        ItemFunctions.deleteItemByName("OhMediaplayerRecordSwitch");
        ItemFunctions.deleteItemByName("OhMediaplayerPositionNumber");
        ItemFunctions.deleteItemByName("OhMediaplayerVolumeDimmer");
        ItemFunctions.deleteItemByName("OhMediaplayerMuteSwitch");
        ItemFunctions.deleteItemByName("OhMediaplayerRepeatSwitch");
        ItemFunctions.deleteItemByName("OhMediaplayerRepeatString");
        ItemFunctions.deleteItemByName("OhMediaplayerShuffleSwitch");
        ItemFunctions.deleteItemByName("OhMediaplayerShuffleString");
        ItemFunctions.deleteItemByName("OhMediaplayerChannelString");
        ItemFunctions.deleteItemByName("OhMediaplayerSourceString");
        ItemFunctions.deleteItemByName("OhMediaplayerSoundString");
        ItemFunctions.deleteItemByName("OhMediaplayerAudioString");
        ItemFunctions.deleteItemByName("OhMediaplayerOutputString");
        ItemFunctions.deleteItemByName("UcMediaplayerGroup", true);
        ItemFunctions.deleteItemByName("OhRemoteDeviceActionString");
        ItemFunctions.deleteItemByName("OhRemoteDeviceProgramString");
        ItemFunctions.deleteItemByName("OhRemoteTargetTemperatureNumber");
        ItemFunctions.deleteItemByName("UcRemoteGroupDevice", true);
        ItemFunctions.deleteItemByName("OhRemoteLightOnOffSwitch");
        ItemFunctions.deleteItemByName("OhRemoteLightBrightnessDimmer");
        ItemFunctions.deleteItemByName("OhRemoteLightSceneString");
        ItemFunctions.deleteItemByName("UcRemoteGroupLight", true);
        ItemFunctions.deleteItemByName("OhRemoteMediaPlayer");
        ItemFunctions.deleteItemByName("OhRemoteMediaOnOffSwitch");
        ItemFunctions.deleteItemByName("OhRemoteMediaStopSwitch");
        ItemFunctions.deleteItemByName("OhRemoteMediaRecordSwitch");
        ItemFunctions.deleteItemByName("OhRemoteMediaVolumeDimmer");
        ItemFunctions.deleteItemByName("OhRemoteMediaMuteSwitch");
        ItemFunctions.deleteItemByName("OhRemoteMediaRepeatSwitch");
        ItemFunctions.deleteItemByName("OhRemoteMediaShuffleSwitch");
        ItemFunctions.deleteItemByName("OhRemoteMediaSourceString");
        ItemFunctions.deleteItemByName("OhRemoteMediaSoundString");
        ItemFunctions.deleteItemByName("OhRemoteMediaStopString");
        ItemFunctions.deleteItemByName("UcRemoteGroupMediaplayer", true);
        ItemFunctions.deleteItemByName("OhSwitchSwitchItem1");
        ItemFunctions.deleteItemByName("OhSwitchSwitchItem2");
        ItemFunctions.deleteItemByName("OhSwitchSwitchItem3");
        ItemFunctions.deleteItemByName("UcSwitchGroup", true);
        ItemFunctions.deleteItemByName("OhColorItem");
        ItemFunctions.deleteItemByName("OhColorItemColorTemp");
        ItemFunctions.deleteItemByName("OhContactItem");
        ItemFunctions.deleteItemByName("OhDimmerItem");
        ItemFunctions.deleteItemByName("OhGroupWithFunctionSwitchItem1");
        ItemFunctions.deleteItemByName("OhGroupWithFunctionSwitchItem2");
        ItemFunctions.deleteItemByName("OhGroupWithFunctionSwitchItem3");
        ItemFunctions.deleteItemByName("OhGroupWithFunction", true);
        ItemFunctions.deleteItemByName("OhNumberItemTemperatuur");
        ItemFunctions.deleteItemByName("OhNumberItemCustom");
        ItemFunctions.deleteItemByName("OhPlayerItem");
        ItemFunctions.deleteItemByName("OhRollershutterItem");
        ItemFunctions.deleteItemByName("OhSwitchItem");
        ItemFunctions.deleteItemByName("OhStringItemIrEmitter");
        ItemFunctions.deleteItemByName("OhStringItemSelect");

        ItemFunctions.deleteItemByName(EXAMPLES_ROOT_NODE, true);
        MappingRegistry.build();
    }
}
