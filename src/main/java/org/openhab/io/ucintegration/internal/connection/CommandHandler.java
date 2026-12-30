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

package org.openhab.io.ucintegration.internal.connection;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.UC_MODEL_ID_DOCK_2;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.UC_MODEL_ID_DOCK_3;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.events.EventPublisher;
import org.openhab.core.items.events.ItemCommandEvent;
import org.openhab.core.items.events.ItemEventFactory;
import org.openhab.core.library.items.ColorItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.PlayerItem;
import org.openhab.core.library.items.RollershutterItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;
import org.openhab.core.library.types.DecimalType;
import org.openhab.core.library.types.HSBType;
import org.openhab.core.library.types.IncreaseDecreaseType;
import org.openhab.core.library.types.OnOffType;
import org.openhab.core.library.types.PercentType;
import org.openhab.core.library.types.PlayPauseType;
import org.openhab.core.library.types.StringType;
import org.openhab.core.types.Command;
import org.openhab.core.types.State;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.mapping.MappingColor;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.openhab.media.MediaLibraryItem;
import org.openhab.io.ucintegration.internal.openhab.media.MediaPlayAction;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataConfigKeys;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntitySimpleCommand;
import org.openhab.io.ucintegration.internal.uc.entity.EntityStates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.button.ButtonCommand;
import org.openhab.io.ucintegration.internal.uc.entity.button.ButtonConfig;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateCommandParams;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateFeature;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverCommand;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverCommandParams;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverConfig;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverFeature;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitter;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitterCommandParams;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitterUcDockPorts;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightCommandParams;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightConfig;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightFeature;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.Mediaplayer;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerCommandParams;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerCommandType;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerFeature;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberCommandParams;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberOption;
import org.openhab.io.ucintegration.internal.uc.entity.remote.Remote;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteCommandParams;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteCommandType;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteConfig;
import org.openhab.io.ucintegration.internal.uc.entity.select.Select;
import org.openhab.io.ucintegration.internal.uc.entity.select.SelectCommandParams;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommand;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class process command request (received in {@link IntegrationSocket}) from UC remotes
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class CommandHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(CommandHandler.class);
    @Reference
    private static final EventPublisher EVENT_PUBLISHER = UcIntegrationServiceContext.getEventPublisher();

    public static void sendCommand(String itemId, @Nullable Command command) {
        if (Objects.nonNull(command)) {
            ItemCommandEvent itemCommandEvent = ItemEventFactory.createCommandEvent(itemId, command);
            EVENT_PUBLISHER.post(itemCommandEvent);
        }
    }

    public static void sendCommand(String itemId, @Nullable String command) {
        if (Objects.nonNull(command)) {
            sendCommand(itemId, new StringType(command));
        }
    }

    public static void sendCommand(@Nullable EntitySimpleCommand command) {
        if (Objects.nonNull(command)) {
            sendCommand(command.getId(), new StringType(command.getCommand()));
        }
    }

    public static void sendCommand(MappingBase mappingBase, String command) {
        if (!EntityCommands.parse(command).equals(EntityCommands.NONE)) {
            sendCommand(mappingBase, EntityCommands.parse(command));
        } else if (!RemoteCommandType.parse(command).equals(RemoteCommandType.NONE)) {
            sendCommand(mappingBase, (Command) RemoteCommandType.parse(command));
        } else if (!MediaplayerCommandType.parse(command).equals(MediaplayerCommandType.NONE)) {
            sendCommand(mappingBase, (Command) MediaplayerCommandType.parse(command));
        }
    }

    public static void sendCommand(MappingBase mappingBase, EntityCommands command) {
        final Boolean invert = Boolean
                .valueOf(mappingBase.mappedMetadata().getConfigSettingOrDefault(MetadataConfigKeys.INVERT, "false"));
        if (mappingBase.mappedMetadata().isGroup()) {
            // for (EntityFeatures feature : command.getFeatures()) {
            for (MappingBase memberMappingBase : mappingBase.getMappingBaseMembersByFeature(command.getFeatures())) {
                sendCommand(memberMappingBase.getId(), command.getCommandMapping(mappingBase, invert));
            }
            // }
        } else {
            sendCommand(mappingBase.getId(), command.getCommandMapping(mappingBase, invert));
        }
    }

    public static void sendCommand(MappingBase mappingBase, Command command) {
        if (mappingBase.mappedMetadata().isGroup()) {
            for (MappingBase memberMappingBase : mappingBase.getMappingBaseMembers()) {
                sendCommand(memberMappingBase.getId(), command);
            }
        } else {
            sendCommand(mappingBase.getId(), command);
        }
    }

    private static void sendCommandToGroupMembers(MappingData mappingData, EntityCommands command) {
        for (MappingData memberMappingData : mappingData.getMappingDataMembers()) {
            if (command.hasCommandMapping(memberMappingData)) {
                sendCommand(memberMappingData, command);
            } else {
                processCommand(mappingData.mappedEntity().getEntity().entityType, command,
                        new HashMap<String, String>(), memberMappingData, mappingData);
            }
        }
    }

    private static void sendCommandToGroupMembers(EntityType entityType, EntityCommands command,
            HashMap<String, String> commandParams, MappingData mappingData) {
        for (MappingData memberMappingData : mappingData.getMappingDataMembers()) {
            processCommand(entityType, command, commandParams, memberMappingData, mappingData);
        }
    }

    public static void processEntityCommand(EntityCommand entityCommand) {
        Optional<MappingData> mapping = Optional.ofNullable(MappingRegistry.getMappingData(entityCommand.entityId));
        if (mapping.isEmpty()) {
            return;
        }
        MappingData mappingData = mapping.get();

        // handle simplecommand for mediaplayers
        if (entityCommand.entityType.equals(EntityType.MEDIA_PLAYER)
                && !entityCommand.command().equals(EntityCommands.NONE)) {
            if (mappingData.mappedEntity().getEntity().hasSimpleCommand(entityCommand.cmdId)) {
                sendCommand(mappingData.mappedEntity().getEntity().getSimpleCommandDetails(entityCommand.cmdId));
                return;
            }
        }
        final HashMap<String, String> commandParams = Objects.requireNonNullElse(entityCommand.params,
                new HashMap<String, String>());

        // handle commands for remotes
        if (entityCommand.entityType.equals(EntityType.REMOTE)) {
            if (mappingData.mappedMetadata().isGroup()) {
                for (MappingData memberMappingData : mappingData.getMappingDataMembers()) {
                    processRemoteCommand(memberMappingData, entityCommand.command(),
                            new RemoteCommandParams(commandParams), (Remote) mappingData.mappedEntity().getEntity());
                }
            } else {
                processRemoteCommand(mappingData, entityCommand.command(), new RemoteCommandParams(commandParams),
                        (Remote) mappingData.mappedEntity().getEntity());
            }
            return;
        }
        // general command matching
        if (mappingData.mappedMetadata().isGroup()) {
            if (commandParams.isEmpty()) {
                sendCommandToGroupMembers(mappingData, entityCommand.command());
            } else {
                sendCommandToGroupMembers(entityCommand.entityType, entityCommand.command(), commandParams,
                        mappingData);
            }
        } else if ((commandParams.isEmpty()) && entityCommand.command().hasCommandMapping(mappingData)) {
            sendCommand(mappingData, entityCommand.command());
        } else {
            processCommand(entityCommand.entityType, entityCommand.command(), commandParams, mappingData, null);
        }
    }

    private static void processCommand(EntityType entityType, EntityCommands command,
            HashMap<String, String> commandParams, MappingData mappingData, @Nullable MappingData parentMappingData) {
        switch (entityType) {
            case EntityType.BUTTON:
                processButtonCommand(mappingData, command);
                break;
            case EntityType.CLIMATE:
                processClimateCommand(mappingData, command, new ClimateCommandParams(commandParams));
                break;
            case EntityType.COVER:
                processCoverCommand(mappingData, command, new CoverCommandParams(commandParams));
                break;
            case EntityType.IR_EMITTER:
                processIrEmitterCommand(mappingData, command, new IrEmitterCommandParams(commandParams));
                break;
            case EntityType.LIGHT:
                processLightCommand(mappingData, command, new LightCommandParams(commandParams));
                break;
            case EntityType.MEDIA_PLAYER:
                if (Objects.nonNull(parentMappingData)) {
                    processMediaplayerCommand(mappingData, command, new MediaplayerCommandParams(commandParams),
                            parentMappingData);
                } else {
                    processMediaplayerCommand(mappingData, command, new MediaplayerCommandParams(commandParams), null);
                }
                break;
            case EntityType.NUMBER:
                processNumberCommand(mappingData, command, new NumberCommandParams(commandParams));
                break;
            case EntityType.REMOTE:
                // no action, command already processed
                break;
            case EntityType.SELECT:
                processSelectCommand(mappingData, command, new SelectCommandParams(commandParams));
                break;
            case EntityType.SENSOR:
                // no commands to sensor
                break;
            case EntityType.SWITCH:
                processSwitchCommand(mappingData, command);
                break;
            case EntityType.VOICE_ASSISTANT:
                // no commands to voice assistant
                break;
            default:
                LOGGER.warn("Unknown command {} for {}. Details: {}", command,
                        mappingData.mappedItem().getItem().getName(), commandParams);
                break;
        }
    }

    private static void processButtonCommand(MappingData mappingData, EntityCommands command) {
        if (mappingData.mappedItem().isStringItem()) {
            sendCommand(mappingData.getId(), mappingData.mappedMetadata()
                    .getConfigSettingOrDefault(ButtonConfig.COMMAND, ButtonCommand.PUSH.toString()));
        }
    }

    private static void processClimateCommand(MappingData mappingData, EntityCommands command,
            ClimateCommandParams commandParams) {
        switch (command) {
            case EntityCommands.HVAC_MODE:
                if (mappingData.mappedItem().isStringItem()
                        && (mappingData.mappedMetadata().hasFeature(ClimateFeature.COOL)
                                || mappingData.mappedMetadata().hasFeature(ClimateFeature.HEAT))) {
                    StringItem climateString = (StringItem) mappingData.mappedItem().getItem();
                    climateString.send(new StringType(commandParams.getHvacMode()));
                }
                if (mappingData.mappedItem().isNumberItem()
                        && mappingData.mappedMetadata().hasFeature(ClimateFeature.TARGET_TEMPERATURE)
                        && commandParams.hasTemperature()) {
                    NumberItem climateTemp = (NumberItem) mappingData.mappedItem().getItem();
                    climateTemp.send(new DecimalType(commandParams.getTemperature()));
                }
                break;
            case EntityCommands.TARGET_TEMPERATURE:
                if (mappingData.mappedItem().isNumberItem()
                        && mappingData.mappedMetadata().hasFeature(ClimateFeature.TARGET_TEMPERATURE)) {
                    NumberItem climateTemp = (NumberItem) mappingData.mappedItem().getItem();
                    climateTemp.send(new DecimalType(commandParams.getTemperature()));
                }
                if (mappingData.mappedItem().isDimmerItem()
                        && mappingData.mappedMetadata().hasFeature(ClimateFeature.TARGET_TEMPERATURE)) {
                    DimmerItem climateTemp = (DimmerItem) mappingData.mappedItem().getItem();
                    climateTemp.send(new PercentType(new BigDecimal(commandParams.getTemperature())));
                }
                break;
            case EntityCommands.TARGET_TEMPERATURE_RANGE:
                // FUTURE not implemented by UC
                // EntityCommands.TARGET_TEMPERATURE_RANGE; param "temperature_high", "temperature_low"
                break;
            case EntityCommands.FAN_MOD:
                // FUTURE not implemented by UC
                // EntityCommands.FAN_MOD; param enum
                break;
            default:
                break;
        }
    }

    private static void processCoverCommand(MappingData mappingData, EntityCommands command,
            CoverCommandParams commandParams) {
        final CoverConfig config = new CoverConfig(mappingData);

        if (mappingData.mappedItem().isRollershutterItem()) {
            final RollershutterItem cover = (RollershutterItem) mappingData.mappedItem().getItem();
            if (command.equals(CoverCommand.POSITION)
                    && mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)) {
                if (!config.invert) {
                    cover.send(new PercentType(commandParams.getPosition()));
                } else {
                    cover.send(new PercentType(PercentType.HUNDRED.intValue() - commandParams.getPosition()));
                }
            } else if (command.equals(CoverCommand.OPEN)
                    && (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)
                            || mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION))) {
                if (!config.invert) {
                    cover.send(PercentType.HUNDRED);
                } else {
                    cover.send(PercentType.ZERO);
                }
            } else if (command.equals(CoverCommand.CLOSE)
                    && (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)
                            || mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION))) {
                if (!config.invert) {
                    cover.send(PercentType.ZERO);
                } else {
                    cover.send(PercentType.HUNDRED);
                }
            }
        } else if (mappingData.mappedItem().isDimmerItem()) {
            final DimmerItem dimmerItem = (DimmerItem) mappingData.mappedItem().getItem();
            if (command.equals(CoverCommand.POSITION)
                    && mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)) {
                if (!config.invert) {
                    dimmerItem.send(new PercentType(commandParams.getPosition()));
                } else {
                    dimmerItem.send(new PercentType(PercentType.HUNDRED.intValue() - commandParams.getPosition()));
                }
            } else if (command.equals(CoverCommand.TILT)
                    && mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION)) {
                if (!config.invert) {
                    dimmerItem.send(new PercentType(commandParams.getTiltPosition()));
                } else {
                    dimmerItem.send(new PercentType(PercentType.HUNDRED.intValue() - commandParams.getTiltPosition()));
                }
            } else if (command.equals(CoverCommand.OPEN)
                    && (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)
                            || mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION))) {
                if (!config.invert) {
                    dimmerItem.send(PercentType.HUNDRED);
                } else {
                    dimmerItem.send(PercentType.ZERO);
                }
            } else if (command.equals(CoverCommand.CLOSE)
                    && (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)
                            || mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION))) {
                if (!config.invert) {
                    dimmerItem.send(PercentType.ZERO);
                } else {
                    dimmerItem.send(PercentType.HUNDRED);
                }
            }
        } else if (mappingData.mappedItem().isStringItem()) {
            // invert is ignored with StringItem
            final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
            if (command.equals(CoverCommand.POSITION)
                    && mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)) {
                stringItem.send(new StringType(commandParams.getPosition().toString()));
            } else if (command.equals(CoverCommand.TILT)
                    && mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION)) {
                stringItem.send(new StringType(commandParams.getTiltPosition().toString()));
            }
        } else if (mappingData.mappedItem().isNumberItem()) {
            final NumberItem numberItem = (NumberItem) mappingData.mappedItem().getItem();

            if (command.equals(CoverCommand.POSITION)
                    && mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)) {
                numberItem.send(new DecimalType(Utils.calculateAbsoluteValue(config.openValue, config.closeValue,
                        commandParams.getPosition(), config.invert)));
            } else if (command.equals(CoverCommand.TILT)
                    && mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION)) {
                numberItem.send(new DecimalType(Utils.calculateAbsoluteValue(config.openValue, config.closeValue,
                        commandParams.getTiltPosition(), config.invert)));
            } else if (command.equals(CoverCommand.OPEN)
                    && (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)
                            || mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION))) {
                if (!config.invert) {
                    numberItem.send(new DecimalType(config.openValue));
                } else {
                    numberItem.send(new DecimalType(config.closeValue));
                }
            } else if (command.equals(CoverCommand.CLOSE)
                    && (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)
                            || mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION))) {
                if (!config.invert) {
                    numberItem.send(new DecimalType(config.closeValue));
                } else {
                    numberItem.send(new DecimalType(config.openValue));
                }
            }
        }
    }

    private static void processIrEmitterCommand(MappingData mappingData, EntityCommands command,
            IrEmitterCommandParams commandParams) {
        if (mappingData.mappedItem().isStringItem()) {
            final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
            switch (command) {
                case EntityCommands.SEND_IR:
                    switch (IrEmitter.itemIsLinkedToUcDockVersion(mappingData.mappedItem().getItem())) {
                        case UC_MODEL_ID_DOCK_2:
                            // Command format: Ir code | repeat | intSide | intTop | ext1 | ext2
                            String irCommandDock2 = commandParams.getCode();
                            if (commandParams.hasRepeat()) {
                                irCommandDock2 += "|" + commandParams.getRepeat().toString();
                            } else {
                                irCommandDock2 += "|";
                            }
                            if (commandParams.hasPort()) {
                                switch (IrEmitterUcDockPorts.parse(commandParams.getPort())) {
                                    case IrEmitterUcDockPorts.ALL:
                                        irCommandDock2 += "|1|1|1|1";
                                        break;
                                    case IrEmitterUcDockPorts.SIDE:
                                        irCommandDock2 += "|1|0|0|0";
                                        break;
                                    case IrEmitterUcDockPorts.TOP:
                                        irCommandDock2 += "|0|1|0|0";
                                        break;
                                    case IrEmitterUcDockPorts.EXT1:
                                        irCommandDock2 += "|0|0|1|0";
                                        break;
                                    case IrEmitterUcDockPorts.EXT2:
                                        irCommandDock2 += "|0|0|0|1";
                                        break;
                                    case IrEmitterUcDockPorts.EXT1_2:
                                        irCommandDock2 += "|0|0|1|1";
                                        break;
                                    case IrEmitterUcDockPorts.SIDE_EXT1:
                                        irCommandDock2 += "|1|0|1|0";
                                        break;
                                    case IrEmitterUcDockPorts.SIDE_EXT2:
                                        irCommandDock2 += "|1|0|0|1";
                                        break;
                                    default:
                                        break;
                                }
                            }
                            stringItem.send(new StringType(irCommandDock2));
                            break;
                        case UC_MODEL_ID_DOCK_3:
                            // Command format: Ir code | repeat | intDock | ext1 | ext2
                            String irCommandDock3 = commandParams.getCode();
                            if (commandParams.hasRepeat()) {
                                irCommandDock3 += "|" + commandParams.getRepeat().toString();
                            } else {
                                irCommandDock3 += "|";
                            }
                            if (commandParams.hasPort()) {
                                switch (IrEmitterUcDockPorts.parse(commandParams.getPort())) {
                                    case IrEmitterUcDockPorts.ALL:
                                        irCommandDock3 += "|0|1|1|1";
                                        break;
                                    case IrEmitterUcDockPorts.DOCK:
                                        irCommandDock3 += "|0|1|0|0";
                                        break;
                                    case IrEmitterUcDockPorts.EXT1:
                                        irCommandDock3 += "|0|0|1|0";
                                        break;
                                    case IrEmitterUcDockPorts.EXT2:
                                        irCommandDock3 += "|0|0|0|1";
                                        break;
                                    case IrEmitterUcDockPorts.EXT1_2:
                                        irCommandDock3 += "|0|0|1|1";
                                        break;
                                    case IrEmitterUcDockPorts.DOCK_EXT1:
                                        irCommandDock3 += "|0|1|1|0";
                                        break;
                                    case IrEmitterUcDockPorts.DOCK_EXT2:
                                        irCommandDock3 += "|0|1|0|1";
                                        break;
                                    default:
                                        break;
                                }
                            }
                            stringItem.send(new StringType(irCommandDock3));
                            break;

                        default:
                            // implemention only uses default port (multiple ports is not implemented)
                            // implemention has no support for other formats (only PRONTO))
                            for (int i = 1; i < (commandParams.hasRepeat() ? commandParams.getRepeat() : 1); i++) {
                                stringItem.send(new StringType(commandParams.getCode()));
                            }
                            break;
                    }
                    break;
                case EntityCommands.START_LEARN:
                    // FUTURE not implemented by UC
                    break;
                default:
                    break;
            }
        }
    }

    private static void processLightCommand(MappingData mappingData, EntityCommands command,
            LightCommandParams commandParams) {
        switch (command) {
            case EntityCommands.TOGGLE:
                if (mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()
                        || mappingData.mappedItem().isSwitchItem()) {
                    final SwitchItem switchItem = (SwitchItem) mappingData.mappedItem().getItem();
                    final OnOffType itemState = switchItem.getStateAs(OnOffType.class);
                    if (mappingData.mappedItem().state().isUnDefTypeState()) {
                        switchItem.send(OnOffType.ON);
                    } else if (Objects.nonNull(itemState) && itemState.equals(OnOffType.OFF)) {
                        switchItem.send(OnOffType.ON);
                    } else {
                        switchItem.send(OnOffType.OFF);
                    }
                }
                break;
            case EntityCommands.ON:
                if ((mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()
                        || mappingData.mappedItem().isSwitchItem() || mappingData.mappedItem().isNumberItem())) {
                    MappingColor mappingColor = new MappingColor(new HSBType());
                    if (mappingData.mappedItem().isColorItem() && (commandParams.hasHue()
                            || commandParams.hasSaturation() || commandParams.hasColorTemperature())) {
                        final ColorItem colorLight = (ColorItem) mappingData.mappedItem().getItem();
                        mappingColor = new MappingColor(colorLight.getState());
                        if (commandParams.hasHue() || commandParams.hasSaturation()) {
                            mappingColor.setColor(commandParams);
                        } else if (mappingData.mappedMetadata().hasFeature(LightFeature.COLOR_TEMPERATURE)
                                && commandParams.hasColorTemperature()) {
                            mappingColor.setKelvin(commandParams.getColorTemperature());
                        } else {
                            return;
                        }
                        colorLight.send(mappingColor.getHSB());
                        return;
                    } else if (((mappingData.mappedItem().isDimmerItem()
                            && mappingData.mappedMetadata().hasFeature(LightFeature.DIM))
                            || mappingData.mappedItem().isColorItem()) && commandParams.hasBrightness()) {
                        final DimmerItem dimmerLight = (DimmerItem) mappingData.mappedItem().getItem();
                        dimmerLight.send(new PercentType(commandParams.getBrightnessPercentage()));
                        return;
                    } else if (mappingData.mappedItem().isDimmerItem()
                            && mappingData.mappedMetadata().hasFeature(LightFeature.COLOR_TEMPERATURE)
                            && commandParams.hasColorTemperature()) {
                        final DimmerItem dimmerLight = (DimmerItem) mappingData.mappedItem().getItem();
                        dimmerLight.send(commandParams.getColorTemperature());
                        return;
                    } else if (mappingData.mappedItem().isNumberItem()
                            && mappingData.mappedMetadata().hasFeature(LightFeature.COLOR_TEMPERATURE)
                            && commandParams.hasColorTemperature()) {
                        final NumberItem numberItem = (NumberItem) mappingData.mappedItem().getItem();
                        mappingColor = new MappingColor(commandParams.getColorTemperature(),
                                new LightConfig(mappingData));
                        numberItem.send(new DecimalType(mappingColor.getKelvinAbsolute()));
                    }
                }
                break;
            case EntityCommands.OFF:
                if (mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()
                        || mappingData.mappedItem().isSwitchItem()) {
                    final SwitchItem switchItem = (SwitchItem) mappingData.mappedItem().getItem();
                    switchItem.send(OnOffType.OFF);
                }
                break;
            default:
                break;
        }
    }

    private static void processMediaplayerCommand(MappingData mappingData, EntityCommands command,
            MediaplayerCommandParams commandParams, @Nullable MappingData parentMappingData) {

        Byte volumeSteps = 1;
        Mediaplayer mediaplayer = (Mediaplayer) Objects.requireNonNullElse(parentMappingData, mappingData)
                .mappedEntity().getEntity();
        if (Objects.nonNull(mediaplayer.options)) {
            volumeSteps = Float.valueOf(100f / mediaplayer.options.volumeSteps).byteValue();
        }

        switch (command) {
            case EntityCommands.PLAY_PAUSE:
                if (mappingData.mappedItem().isStringItem()
                        && mappingData.mappedMetadata().hasFeature(MediaplayerFeature.PLAY_PAUSE)) {
                    final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
                    if (mappingData.mappedEntity().getEntityState().equals(EntityStates.PLAYING)) {
                        stringItem.send(new StringType(PlayPauseType.PAUSE.toString()));
                    }
                    if (mappingData.mappedEntity().getEntityState().equals(EntityStates.PAUSED)) {
                        stringItem.send(new StringType(PlayPauseType.PLAY.toString()));
                    }
                }
                break;
            case EntityCommands.SEEK:
                if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.SEEK)) {
                    if (mappingData.mappedItem().isNumberItem()) {
                        final NumberItem numberItem = (NumberItem) mappingData.mappedItem().getItem();
                        numberItem.send(new DecimalType(commandParams.getMediaPosition()));
                    } else if (mappingData.mappedItem().isDimmerItem()) {
                        final DimmerItem dimmerItem = (DimmerItem) mappingData.mappedItem().getItem();
                        dimmerItem.send(new PercentType(commandParams.getMediaPosition()));
                    }
                }
                break;
            case EntityCommands.VOLUME:
                if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.VOLUME)) {
                    if (mappingData.mappedItem().isNumberItem()) {
                        final NumberItem numberItem = (NumberItem) mappingData.mappedItem().getItem();
                        numberItem.send(new DecimalType(commandParams.getVolume()));
                    } else if (mappingData.mappedItem().isDimmerItem()) {
                        final DimmerItem dimmerItem = (DimmerItem) mappingData.mappedItem().getItem();
                        dimmerItem.send(new PercentType(commandParams.getVolume()));
                    }
                }
                break;
            case EntityCommands.VOLUME_UP:
                if (mappingData.mappedItem().isNumberItem()
                        && mappingData.mappedMetadata().hasFeature(MediaplayerFeature.VOLUME_UP_DOWN)) {
                    final NumberItem numberItem = (NumberItem) mappingData.mappedItem().getItem();
                    numberItem.send(new DecimalType(
                            Objects.requireNonNullElse(numberItem.getStateAs(DecimalType.class), DecimalType.ZERO)
                                    .intValue() + volumeSteps));
                } else if (mappingData.mappedItem().isDimmerItem()) {
                    final DimmerItem dimmerItem = (DimmerItem) mappingData.mappedItem().getItem();
                    dimmerItem.send(new PercentType(
                            Objects.requireNonNullElse(dimmerItem.getStateAs(PercentType.class), PercentType.ZERO)
                                    .intValue() + volumeSteps));
                }
                break;
            case EntityCommands.VOLUME_DOWN:
                if (mappingData.mappedItem().isNumberItem()
                        && mappingData.mappedMetadata().hasFeature(MediaplayerFeature.VOLUME_UP_DOWN)) {
                    final NumberItem numberItem = (NumberItem) mappingData.mappedItem().getItem();
                    numberItem.send(new DecimalType(
                            Objects.requireNonNullElse(numberItem.getStateAs(DecimalType.class), DecimalType.ZERO)
                                    .intValue() - volumeSteps));
                } else if (mappingData.mappedItem().isDimmerItem()) {
                    final DimmerItem dimmerItem = (DimmerItem) mappingData.mappedItem().getItem();
                    dimmerItem.send(new PercentType(
                            Objects.requireNonNullElse(dimmerItem.getStateAs(PercentType.class), PercentType.ZERO)
                                    .intValue() - volumeSteps));
                }
                break;
            case EntityCommands.REPEAT:
                if (mappingData.mappedItem().isStringItem()
                        && mappingData.mappedMetadata().hasFeature(MediaplayerFeature.REPEAT)) {
                    final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
                    stringItem.send(new StringType(commandParams.getRepeat().toString()));
                }
                break;
            case EntityCommands.SELECT_SOURCE:
                if (mappingData.mappedItem().isStringItem()
                        && mappingData.mappedMetadata().hasFeature(MediaplayerFeature.SELECT_SOURCE)) {
                    final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
                    stringItem.send(new StringType(mappingData.mappedItem().getItemCommand(commandParams.getSource())));
                }
                break;
            case EntityCommands.SELECT_SOUND_MODE:
                if (mappingData.mappedItem().isStringItem()
                        && mappingData.mappedMetadata().hasFeature(MediaplayerFeature.SELECT_SOUND_MODE)) {
                    final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
                    stringItem.send(
                            new StringType(mappingData.mappedItem().getItemCommand(commandParams.getSoundMode())));
                }
                break;
            case EntityCommands.PLAY_MEDIA:
                if (mappingData.mappedMetadata().hasFeature(EntityFeatures.PLAY_MEDIA)
                        || mappingData.mappedMetadata().hasFeature(EntityFeatures.PLAY_MEDIA_ACTION)) {
                    MediaLibraryItem mediaLibraryItem = new MediaLibraryItem(commandParams);
                    switch (commandParams.getAction()) {
                        case MediaPlayAction.ADD_TO_QUEUE:
                            mediaplayer.addToPlaylist(mediaLibraryItem);
                            break;
                        case MediaPlayAction.PLAY_NOW:
                            mediaplayer.play(mappingData.mappedItem(), mediaLibraryItem);
                            break;
                        case MediaPlayAction.PLAY_NEXT:
                            mediaplayer.playNext(mappingData.mappedItem(), mediaLibraryItem);
                            break;
                        default:
                            break;
                    }
                }
                break;
            case EntityCommands.CLEAR_PLAYLIST:
                mediaplayer.clearPlaylist();
                // FUTURE not implemented by UC
                break;
            default:
                break;
        }
    }

    private static void processNumberCommand(MappingData mappingData, EntityCommands command,
            NumberCommandParams commandParams) {
        Float currentValue = mappingData.mappedItem().getStateAs(DecimalType.class).floatValue();
        Float step = 1f;
        if (commandParams.hasStep()) {
            step = commandParams.getStep();
        } else if (mappingData.mappedMetadata().hasConfigSetting(NumberOption.STEP)) {
            step = Float.valueOf(mappingData.mappedMetadata().getConfigSettingOrDefault(NumberOption.STEP, "1"));
        }

        switch (command) {
            case EntityCommands.SET_VALUE:
                if (commandParams.hasValue()) {
                    if (mappingData.mappedItem().isNumberItem()) {
                        sendCommand(mappingData.getId(), new DecimalType(commandParams.getValue()));
                    } else if (mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()) {
                        sendCommand(mappingData.getId(), new PercentType(commandParams.getValue().intValue()));
                    }
                }
                break;
            case EntityCommands.INCREMENT:
                if (mappingData.mappedItem().isNumberItem()) {
                    sendCommand(mappingData.getId(), new DecimalType(currentValue + step));
                } else if (mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()) {
                    final DimmerItem dimmerNumber = (DimmerItem) mappingData.mappedItem().getItem();
                    dimmerNumber.send(IncreaseDecreaseType.INCREASE);
                }
                break;
            case EntityCommands.DECREMENT:
                if (mappingData.mappedItem().isNumberItem()) {
                    sendCommand(mappingData.getId(), new DecimalType(currentValue - step));
                } else if (mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()) {
                    final DimmerItem dimmerNumber = (DimmerItem) mappingData.mappedItem().getItem();
                    dimmerNumber.send(IncreaseDecreaseType.DECREASE);
                }
                break;
            default:
                break;
        }
    }

    private static void processRemoteCommand(MappingData mappingData, EntityCommands command,
            RemoteCommandParams commandParams, @Nullable Remote remote) {
        if (Objects.isNull(remote)) {
            remote = (Remote) mappingData.mappedEntity().getEntity();
        }
        remote = Objects.requireNonNull(remote);
        switch (command) {
            case EntityCommands.ON:
            case EntityCommands.OFF:
                if (mappingData.mappedMetadata().hasFeature(EntityFeatures.ON_OFF)) {
                    sendCommand(mappingData.getId(), command.getSwitchCommand(false));
                }
                break;
            case EntityCommands.TOGGLE:
                if (mappingData.mappedMetadata().hasFeature(EntityFeatures.TOGGLE)) {
                    State state = mappingData.mappedItem().getItem().getStateAs(OnOffType.class);
                    if (Objects.isNull(state) || state.equals(OnOffType.OFF)) {
                        sendCommand(mappingData.getId(), OnOffType.ON);
                    } else {
                        sendCommand(mappingData.getId(), OnOffType.OFF);
                    }
                }
                break;
            case EntityCommands.SEND_CMD:
                if (commandParams.hasCommand()) {
                    for (int i = 0; i < (commandParams.hasRepeat() ? commandParams.getRepeat() : 1); i++) {
                        sendRemoteCommand(mappingData, remote, commandParams.getCommand());
                    }
                }
                break;
            case EntityCommands.SEND_CMD_SEQUENCE:
                if (commandParams.hasSequence()) {
                    for (int i = 1; i < (commandParams.hasRepeat() ? commandParams.getRepeat() : 1); i++) {
                        for (String sequenceCommand : commandParams.getSequence()) {
                            sendRemoteCommand(mappingData, remote, sequenceCommand);
                            if (commandParams.hasDelay()) {
                                try {
                                    Thread.sleep(commandParams.getDelay());
                                } catch (Exception ignore) {
                                }
                            }
                        }
                    }
                }
                break;
            default:
                final MappingBase itemPower = remote.getSimpleCommandMapping(command);
                if (itemPower == null) {
                    return;
                }
                sendCommand(itemPower, command);
                break;
        }
    }

    private static void sendRemoteCommand(MappingData mappingData, Remote remote, String command) {
        final RemoteCommandType remoteCommand = RemoteCommandType.parse(command);
        final EntitySimpleCommand simpleCommand = remote.getSimpleCommandDetails(command);
        final MappingBase mappingBase = remote.getSimpleCommandMapping(command);
        if (mappingBase == null) {
            return;
        }

        if (remoteCommand.hasCommandMapping(mappingBase)) {
            // general command matching
            if (EntityFeatures.hasFeatureMatches(mappingData, remoteCommand.getFeatures())) {
                sendCommand(mappingData.getId(), remoteCommand.getCommandMapping(mappingBase));
            }
        } else if (Objects.isNull(simpleCommand)) {
            // no simple commands found, try general command handling
            sendCommand(mappingBase, command);
        } else if (EntityFeatures.hasFeatureMatches(mappingData, simpleCommand.getCommand())
                && Objects.nonNull(EntityCommands.parse(simpleCommand.getCommand()).getCommandMapping(mappingData))) {
            // handle simple commands when entity feature(s) matches command feature(s)
            sendCommand(mappingData.getId(),
                    EntityCommands.parse(simpleCommand.getCommand()).getCommandMapping(mappingData));
        } else if (mappingData.mappedItem().isStringItem()) {
            if (mappingData.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)
                    && (mappingData.mappedItem().hasItemCommand(simpleCommand.getCommand()))) {
                // command is defined in OH StringItem definition

                // the StringItem command is send as text to item (the link Item / Channel definition (with mappings,
                // profiles or rules) must handle the correct transformation)
                sendCommand(mappingData.getId(), mappingData.mappedItem().getItemCommand(simpleCommand.getCommand()));
            } else if (mappingData.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)
                    && (Arrays.asList(mappingData.mappedMetadata().getConfigSettingOrDefault(RemoteConfig.COMMANDS, "")
                            .toUpperCase().split(",")).contains(simpleCommand.getCommand()))) {
                // command is defined in OH metadata

                // the StringItem command is send as text to item (the link Item / Channel definition (with mappings,
                // profiles or rules) must handle the correct transformation)
                sendCommand(mappingData.getId(), simpleCommand.getCommand());
            } else if (mappingData.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)
                    && (Arrays.asList(mappingData.mappedMetadata().getConfigSettingOrDefault(RemoteConfig.COMMANDS, "")
                            .toUpperCase().split(",")).contains(command))) {
                // command is defined in metadata

                // the StringItem command is send as text to item (the link Item / Channel definition (with mappings,
                // profiles or rules) must handle the correct transformation)
                sendCommand(mappingData.getId(), command);
            } else if (mappingData.mappedItem().hasItemCommand(simpleCommand.getCommand())) {
                // simple command is defined remote commands
                sendCommand(mappingData.getId(), simpleCommand.getCommand());
            } else if (EntityFeatures.hasFeatureMatches(mappingData, command)) {
                // entity feature(s) matches command feature(s)
                if (EntityCommands.parse(command).equals(EntityCommands.PLAY_PAUSE)) {
                    final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
                    final PlayPauseType stateItem = stringItem.getStateAs(PlayPauseType.class);
                    if (mappingData.mappedItem().state().isUnDefTypeState() || Objects.isNull(stateItem)) {
                        stringItem.send(new StringType(PlayPauseType.PLAY.toString()));
                    } else if (stateItem.equals(PlayPauseType.PLAY)) {
                        stringItem.send(new StringType(PlayPauseType.PAUSE.toString()));
                    } else {
                        stringItem.send(new StringType(PlayPauseType.PLAY.toString()));
                    }
                }
            }
        } else if (mappingData.mappedItem().isNumberItem()) {
            // handle up and down commands for number items
            final NumberItem numberItem = (NumberItem) mappingData.mappedItem().getItem();
            final DecimalType itemState = mappingData.mappedItem().getItem().getStateAs(DecimalType.class);

            if (mappingData.mappedItem().state().isUnDefTypeState()) {
                numberItem.send(DecimalType.ZERO);
            } else if (RemoteCommandType.parse(simpleCommand.getCommand()).equals(RemoteCommandType.UP)) {
                if (Objects.nonNull(itemState)) {
                    numberItem.send(new DecimalType(itemState.intValue() + 1));
                } else {
                    numberItem.send(new DecimalType(1));
                }
            } else if (RemoteCommandType.parse(simpleCommand.getCommand()).equals(RemoteCommandType.DOWN)) {
                if (Objects.nonNull(itemState)) {
                    numberItem.send(new DecimalType(itemState.intValue() - 1));
                } else {
                    numberItem.send(new DecimalType(99));
                }
            }
        }
    }

    private static void processSelectCommand(MappingData mappingData, EntityCommands entityCommand,
            SelectCommandParams commandParams) {
        final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
        final Select selectEntity = (Select) mappingData.mappedEntity().getEntity();
        final String itemState = mappingData.mappedItem().state().textValue();
        String command = "";
        switch (entityCommand) {
            case EntityCommands.SELECT_OPTION:
                command = commandParams.getOption();
                break;
            case EntityCommands.SELECT_FIRST:
                command = selectEntity.getFirstOption();
                break;
            case EntityCommands.SELECT_LAST:
                command = selectEntity.getLastOption();
                break;
            case EntityCommands.SELECT_NEXT:
                command = selectEntity.getNextOption(itemState, commandParams.getCycle());
                break;
            case EntityCommands.SELECT_PREVIOUS:
                command = selectEntity.getPreviousOption(itemState, commandParams.getCycle());
                break;
            default:
                return;
        }
        stringItem.send(new StringType(mappingData.mappedItem().getItemCommand(command)));
    }

    private static void processSwitchCommand(MappingData mappingData, EntityCommands command) {
        if (mappingData.mappedMetadata().getEntityFeatures().contains(EntityFeatures.TOGGLE)
                && command.equals(EntityCommands.TOGGLE)) {
            if (mappingData.mappedItem().isDimmerItem()) {
                final DimmerItem dimmerItem = (DimmerItem) mappingData.mappedItem().getItem();
                final PercentType dimmerState = dimmerItem.getStateAs(PercentType.class);
                if (mappingData.mappedItem().state().isUnDefTypeState()) {
                    dimmerItem.send(PercentType.HUNDRED);
                } else if (Objects.nonNull(dimmerState) && dimmerState.equals(PercentType.ZERO)) {
                    dimmerItem.send(PercentType.HUNDRED);
                } else {
                    dimmerItem.send(PercentType.ZERO);
                }
            } else if (mappingData.mappedItem().isColorItem()) {
                final DimmerItem dimmerItem = (DimmerItem) mappingData.mappedItem().getItem();
                final PercentType dimmerState = dimmerItem.getStateAs(PercentType.class);
                if (mappingData.mappedItem().state().isUnDefTypeState()) {
                    dimmerItem.send(PercentType.HUNDRED);
                } else if (Objects.nonNull(dimmerState) && dimmerState.equals(PercentType.ZERO)) {
                    dimmerItem.send(PercentType.HUNDRED);
                } else {
                    dimmerItem.send(PercentType.ZERO);
                }
            } else if (mappingData.mappedItem().isRollershutterItem()) {
                final RollershutterItem rollershutterItem = (RollershutterItem) mappingData.mappedItem().getItem();
                final PercentType rollershutterState = rollershutterItem.getStateAs(PercentType.class);
                if (mappingData.mappedItem().state().isUnDefTypeState()) {
                    rollershutterItem.send(PercentType.HUNDRED);
                } else if (Objects.nonNull(rollershutterState) && rollershutterState.equals(PercentType.ZERO)) {
                    rollershutterItem.send(PercentType.HUNDRED);
                } else {
                    rollershutterItem.send(PercentType.ZERO);
                }
            } else if (mappingData.mappedItem().isPlayerItem()) {
                final PlayerItem playerItem = (PlayerItem) mappingData.mappedItem().getItem();
                final PlayPauseType stateItem = playerItem.getStateAs(PlayPauseType.class);
                if (mappingData.mappedItem().state().isUnDefTypeState()) {
                    playerItem.send(PlayPauseType.PLAY);
                } else if (Objects.nonNull(stateItem) && stateItem.equals(PlayPauseType.PLAY)) {
                    playerItem.send(PlayPauseType.PAUSE);
                } else {
                    playerItem.send(PlayPauseType.PLAY);
                }
            } else if (mappingData.mappedItem().isStringItem()) {
                // in GUI only an option as member of group
                final StringItem stringItem = (StringItem) mappingData.mappedItem().getItem();
                if (mappingData.mappedItem().state().isUnDefTypeState()) {
                    stringItem.send(new StringType(OnOffType.ON.toString()));
                } else if (OnOffType.from(mappingData.mappedItem().getItem().getState().toString())
                        .equals(OnOffType.OFF)) {
                    stringItem.send(new StringType(OnOffType.ON.toString()));
                } else {
                    stringItem.send(new StringType(OnOffType.OFF.toString()));
                }
            }
        }
    }
}
