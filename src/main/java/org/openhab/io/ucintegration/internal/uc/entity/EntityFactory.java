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
package org.openhab.io.ucintegration.internal.uc.entity;

import static org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteMappings.MAP_FEATURE_COMMANDS;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Metadata;
import org.openhab.core.library.items.ColorItem;
import org.openhab.core.library.items.ContactItem;
import org.openhab.core.library.items.DateTimeItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.ImageItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.PlayerItem;
import org.openhab.core.library.items.RollershutterItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;
import org.openhab.core.types.Command;
import org.openhab.core.types.StateDescription;
import org.openhab.io.ucintegration.internal.config.ConfigStore;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataConfigKeys;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataParameterNames;
import org.openhab.io.ucintegration.internal.uc.entity.button.Button;
import org.openhab.io.ucintegration.internal.uc.entity.climate.Climate;
import org.openhab.io.ucintegration.internal.uc.entity.climate.Climate.ClimateOptions;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateOption;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateTemperatureUnit;
import org.openhab.io.ucintegration.internal.uc.entity.cover.Cover;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitter;
import org.openhab.io.ucintegration.internal.uc.entity.light.Light;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightFeature;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightOption;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightOptions;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.Mediaplayer;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerConfig;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerFeature;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerOption;
import org.openhab.io.ucintegration.internal.uc.entity.number.Number;
import org.openhab.io.ucintegration.internal.uc.entity.remote.Remote;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteCommandPrefix;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteCommandType;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteConfig;
import org.openhab.io.ucintegration.internal.uc.entity.select.Select;
import org.openhab.io.ucintegration.internal.uc.entity.select.SelectConfig;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.Sensor;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorMappings;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorOptions;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.Switch;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchDeviceClass;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistant;
import org.openhab.io.ucintegration.internal.uc.entity.webview.Webview;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * this class builds the UC entity based on the metadata stored with OH items
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public final class EntityFactory {

    private static final Logger LOGGER = LoggerFactory.getLogger(EntityFactory.class);

    public static @Nullable Entity createNewEntity(MappingBase mappingBase, Metadata metadata) {
        @Nullable
        Entity result = null;
        if (mappingBase.itemIsNotFound() || !mappingBase.mappedMetadata().isEntityTypeEmpty()) {
            return result;
        }
        return result;
    }

    public static @Nullable Entity createEntity(MappingBase mappingBase) {
        @Nullable
        Entity result = null;
        if (mappingBase.itemIsNotFound() || Objects.isNull(mappingBase.mappedMetadata())) {
            return result;
        }

        if (mappingBase.mappedMetadata().isGroup()) {
            return EntityFactory.createEntityGroup(mappingBase);
        }
        // only process items below (others will be ignored: return null)
        if (mappingBase.mappedMetadata().isButtonEntity()) {
            result = createEntityButton(mappingBase);
        } else if (mappingBase.mappedMetadata().isClimateEntity()) {
            result = createEntityClimate(mappingBase);
        } else if (mappingBase.mappedMetadata().isCoverEntity()) {
            result = createEntityCover(mappingBase);
        } else if (mappingBase.mappedMetadata().isIrEmitterEntity()) {
            result = createEntityIrEmitter(mappingBase);
        } else if (mappingBase.mappedMetadata().isLightEntity()) {
            result = createEntityLight(mappingBase);
        } else if (mappingBase.mappedMetadata().isMediaplayerEntity()) {
            result = createEntityMediaplayer(mappingBase);
        } else if (mappingBase.mappedMetadata().isNumberEntity()) {
            result = createEntityNumber(mappingBase);
        } else if (mappingBase.mappedMetadata().isRemoteEntity()) {
            result = createEntityRemote(mappingBase);
        } else if (mappingBase.mappedMetadata().isSelectEntity()) {
            result = createEntitySelect(mappingBase);
        } else if (mappingBase.mappedMetadata().isSensorEntity()) {
            result = createEntitySensor(mappingBase);
        } else if (mappingBase.mappedMetadata().isSwitchEntity()) {
            result = createEntitySwitch(mappingBase);
        } else if (mappingBase.mappedMetadata().isVoiceAssistantEntity()) {
            result = createEntityVoiceAssistant(mappingBase);
        } else if (mappingBase.mappedMetadata().isWebviewEntity()) {
            result = createEntityWebview(mappingBase);
        }

        // name provide in Metadata?
        if (Objects.nonNull(result) && mappingBase.mappedMetadata().hasEntityName()) {
            result.name = Utils.setLanguageText(mappingBase.mappedMetadata().getEntityName());
        }
        return result;
    }

    private static final @Nullable Entity createEntityGroup(MappingBase metadataGroupItem) {
        @Nullable
        Entity result = null;
        // only process items with Metadata value 'group'
        if (!metadataGroupItem.mappedMetadata().isGroup()) {
            return null;
        } else if (!metadataGroupItem.mappedMetadata().hasEntityType()) {
            // missing entity type: change metadata value to Error
            MetadataFunctions.updateMetadata(metadataGroupItem.mappedItem().getItem(),
                    MetadataParameterNames.Values.ERROR);
            LOGGER.error("Item {} is missing entity type in the metadata {}", metadataGroupItem.getId(),
                    ConfigStore.getNamespace());
            return null;
        }

        if (metadataGroupItem.mappedMetadata().isButtonEntity()) {
            result = createEntityButtonGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isClimateEntity()) {
            result = createEntityClimateGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isCoverEntity()) {
            result = createEntityCoverGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isIrEmitterEntity()) {
            result = createEntityIrEmitterGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isLightEntity()) {
            result = createEntityLightGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isMediaplayerEntity()) {
            result = createEntityMediaplayerGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isNumberEntity()) {
            result = createEntityNumberGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isRemoteEntity()) {
            result = createEntityRemoteGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isSelectEntity()) {
            result = createEntitySelectGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isSensorEntity()) {
            result = createEntitySensorGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isSwitchEntity()) {
            result = createEntitySwitchGroup(metadataGroupItem);
        } else if (metadataGroupItem.mappedMetadata().isSwitchEntity()) {
            result = createEntityVoiceAssistantGroup(metadataGroupItem);
        }

        // name provide in Metadata?
        if (Objects.nonNull(result) && metadataGroupItem.mappedMetadata().hasEntityName()) {
            result.name = Utils.setLanguageText(metadataGroupItem.mappedMetadata().getEntityName());
        }
        return result;
    }

    private static @Nullable Button createEntityButton(MappingBase mappingBase) {
        if (mappingBase.mappedItem().hasGroupFunction()) {
            return new Button((GroupItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isSwitchItem()) {
            return new Button((SwitchItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isStringItem()) {
            return new Button((StringItem) mappingBase.mappedItem().getItem());
        }

        LOGGER.warn("Item {} ({}) with item type {} cannot be created as Entity button", mappingBase.getId(),
                mappingBase.getItemLabel(), mappingBase.mappedItem().getItem().getClass().getSimpleName());
        return null;
    }

    private static @Nullable Button createEntityButtonGroup(MappingBase groupMappingBase) {
        return new Button((GroupItem) groupMappingBase.mappedItem().getItem());
    }

    private static @Nullable Climate createEntityClimate(MappingBase mappingBase) {
        if (mappingBase.mappedItem().hasGroupFunction() || mappingBase.mappedItem().isGroupItem()) {
            return new Climate((GroupItem) mappingBase.mappedItem().getItem(),
                    mappingBase.mappedMetadata().getEntityFeatures());
        } else if (mappingBase.mappedItem().isColorItem()) {
            return new Climate((ColorItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isDimmerItem()) {
            return new Climate((DimmerItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isNumberItem()) {
            return new Climate((NumberItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isSwitchItem()) {
            return new Climate((SwitchItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isStringItem()) {
            return new Climate((StringItem) mappingBase.mappedItem().getItem());
        }
        // TODO add fan mode (with list from StateDescriptions)
        LOGGER.warn("Item {} ({}) with item type {} cannot be created as Entity climate", mappingBase.getId(),
                mappingBase.getItemLabel(), mappingBase.mappedItem().getItem().getClass().getSimpleName());
        return null;
    }

    private static @Nullable Climate createEntityClimateGroup(MappingBase groupMappingBase) {
        Climate climateEntity = new Climate((GroupItem) groupMappingBase.mappedItem().getItem());
        ClimateOptions climateOptions = climateEntity.new ClimateOptions();

        Boolean optionsAdded = false;
        for (MappingBase memberMappingBase : groupMappingBase.getMappingBaseMembers()) {
            climateEntity.features.addAll(memberMappingBase.mappedMetadata().getEntityFeatures());

            Map<String, Object> entityConfig = memberMappingBase.mappedMetadata().getEntityConfiguration();
            final Optional<StateDescription> itemStateDescription = Optional
                    .ofNullable(memberMappingBase.mappedItem().getItemStateDescription());

            final Optional<Object> configTemperatureUnit = Optional
                    .ofNullable(entityConfig.get(ClimateOption.TEMPERATURE_UNIT));
            if (configTemperatureUnit.isPresent()) {
                climateOptions.temperatureUnit = ClimateTemperatureUnit.parse(configTemperatureUnit.get());
                optionsAdded = true;
            }

            final Optional<Object> configTargetTemperatureStep = Optional
                    .ofNullable(entityConfig.get(ClimateOption.TARGET_TEMPERATURE_STEP));
            final Optional<BigDecimal> stateStep = itemStateDescription.isPresent()
                    ? Optional.ofNullable(itemStateDescription.get().getStep())
                    : Optional.empty();
            if (configTargetTemperatureStep.isPresent()) {
                climateOptions.targetTemperatureStep = Float.valueOf(configTargetTemperatureStep.get().toString());
                optionsAdded = true;
            } else if (stateStep.isPresent()) {
                climateOptions.targetTemperatureStep = stateStep.get().floatValue();
                optionsAdded = true;
            }

            final Optional<Object> configMinTemperature = Optional
                    .ofNullable(entityConfig.get(ClimateOption.MIN_TEMPERATURE));
            final Optional<BigDecimal> stateMinTemperature = itemStateDescription.isPresent()
                    ? Optional.ofNullable(itemStateDescription.get().getMinimum())
                    : Optional.empty();
            if (configMinTemperature.isPresent() && stateMinTemperature.isEmpty()) {
                climateOptions.minTemperature = Double.valueOf(configMinTemperature.get().toString()).intValue();
                optionsAdded = true;
            } else if (configMinTemperature.isPresent() && stateMinTemperature.isPresent()) {
                climateOptions.minTemperature = Math.max(
                        Double.valueOf(configMinTemperature.get().toString()).intValue(),
                        stateMinTemperature.get().intValueExact());
                optionsAdded = true;
            } else if (stateMinTemperature.isPresent()) {
                climateOptions.minTemperature = stateMinTemperature.get().intValueExact();
                optionsAdded = true;
            }

            final Optional<Object> configMaxTemperature = Optional
                    .ofNullable(entityConfig.get(ClimateOption.MAX_TEMPERATURE));
            final Optional<BigDecimal> stateMaxTemperature = itemStateDescription.isPresent()
                    ? Optional.ofNullable(itemStateDescription.get().getMaximum())
                    : Optional.empty();
            if (configMaxTemperature.isPresent() && stateMaxTemperature.isEmpty()) {
                climateOptions.maxTemperature = Double.valueOf(configMaxTemperature.get().toString()).intValue();
                optionsAdded = true;
            } else if (configMaxTemperature.isPresent() & stateMaxTemperature.isPresent()) {
                climateOptions.maxTemperature = Math.max(
                        Double.valueOf(configMaxTemperature.get().toString()).intValue(),
                        stateMaxTemperature.get().intValueExact());
                optionsAdded = true;
            } else if (stateMaxTemperature.isPresent()) {
                climateOptions.maxTemperature = stateMaxTemperature.get().intValueExact();
                optionsAdded = true;
            }
        }

        if (optionsAdded) {
            climateEntity.options = climateOptions;
        }
        // TODO add fan mode (with list from StateDescriptions)

        return climateEntity;
    }

    private static @Nullable Cover createEntityCover(MappingBase mappingBase) {
        if (mappingBase.mappedItem().hasGroupFunction()) {
            return new Cover((GroupItem) mappingBase.mappedItem().getItem(),
                    CoverDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isGroupItem()) {
            return new Cover((GroupItem) mappingBase.mappedItem().getItem(),
                    CoverDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isRollershutterItem()) {
            return new Cover((RollershutterItem) mappingBase.mappedItem().getItem(),
                    CoverDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isDimmerItem()) {
            return new Cover((DimmerItem) mappingBase.mappedItem().getItem(),
                    CoverDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isSwitchItem()) {
            return new Cover((SwitchItem) mappingBase.mappedItem().getItem(),
                    CoverDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isStringItem()) {
            return new Cover((StringItem) mappingBase.mappedItem().getItem(),
                    CoverDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isNumberItem()) {
            return new Cover((NumberItem) mappingBase.mappedItem().getItem(),
                    CoverDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }

        LOGGER.warn("Item {} ({}) with item type {} cannot be created as Entity cover", mappingBase.getId(),
                mappingBase.getItemLabel(), mappingBase.mappedItem().getItem().getClass().getSimpleName());
        return null;
    }

    private static @Nullable Cover createEntityCoverGroup(MappingBase groupMappingBase) {
        Cover coverEntity = new Cover((GroupItem) groupMappingBase.mappedItem().getItem(),
                CoverDeviceClass.parse(groupMappingBase.mappedMetadata().getDeviceClass()));

        for (MappingBase memberMappingBase : groupMappingBase.getMappingBaseMembers()) {
            coverEntity.features
                    .addAll(Objects.requireNonNullElse(createEntityCover(memberMappingBase), new Cover()).features);
        }
        return coverEntity;
    }

    private static @Nullable IrEmitter createEntityIrEmitter(MappingBase mappingBase) {
        return new IrEmitter(mappingBase.mappedItem().getItem());
    }

    private static @Nullable IrEmitter createEntityIrEmitterGroup(MappingBase groupMappingBase) {
        return new IrEmitter(groupMappingBase.mappedItem().getItem());
    }

    private static @Nullable Light createEntityLight(MappingBase mappingBase) {
        Map<String, Object> entityConfig = mappingBase.mappedMetadata().getEntityConfiguration();
        Light lightEntity = null;

        if (mappingBase.mappedItem().hasGroupFunction() || mappingBase.mappedItem().isGroupItem()) {
            lightEntity = new Light((GroupItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isColorItem()) {
            lightEntity = new Light((ColorItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isDimmerItem()) {
            lightEntity = new Light((DimmerItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isSwitchItem()) {
            lightEntity = new Light((SwitchItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isNumberItem()) {
            lightEntity = new Light((NumberItem) mappingBase.mappedItem().getItem());
        } else if (mappingBase.mappedItem().isStringItem()) {
            lightEntity = new Light((StringItem) mappingBase.mappedItem().getItem());
        }
        if (Objects.isNull(lightEntity)) {
            LOGGER.warn("Item {} ({}) with item type {} cannot be created as Entity light", mappingBase.getId(),
                    mappingBase.getItemLabel(), mappingBase.mappedItem().getItem().getClass().getSimpleName());
        } else if (lightEntity.features.contains(LightFeature.COLOR_TEMPERATURE)) {
            final Optional<StateDescription> itemStateDescription = Optional
                    .ofNullable(mappingBase.mappedItem().getItemStateDescription());
            final Optional<BigDecimal> stateStep = itemStateDescription.isPresent()
                    ? Optional.ofNullable(itemStateDescription.get().getStep())
                    : Optional.empty();
            final Optional<Object> configSteps = Optional
                    .ofNullable(entityConfig.get(LightOption.COLOR_TEMPERATURE_STEPS));
            LightOptions lightOptions = new LightOptions();
            if (configSteps.isPresent() && stateStep.isEmpty()) {
                lightOptions.colorTemperatureSteps = Double.valueOf(configSteps.get().toString()).byteValue();
            } else if (stateStep.isPresent()) {
                lightOptions.colorTemperatureSteps = stateStep.get().byteValueExact();
            }
            if (configSteps.isPresent() || stateStep.isPresent()) {
                lightEntity.options = lightOptions;
            }
        }

        return lightEntity;
    }

    private static @Nullable Light createEntityLightGroup(MappingBase groupMappingBase) {
        Light lightEntity = new Light((GroupItem) groupMappingBase.mappedItem().getItem());

        for (MappingBase memberMappingBase : groupMappingBase.getMappingBaseMembers()) {
            Light lightMember = Objects.requireNonNullElse(createEntityLight(memberMappingBase), new Light());
            lightEntity.features.addAll(lightMember.features);
        }
        return lightEntity;
    }

    private static @Nullable Mediaplayer createEntityMediaplayer(MappingBase mappingBase) {
        if (mappingBase.mappedItem().hasGroupFunction()) {
            // GroupItem with groupfunction not supported for Mediaplayer Entity
            return null;
        }
        if (mappingBase.mappedItem().isGroupItem()) {
            return new Mediaplayer((GroupItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isContactItem()) {
            return new Mediaplayer((ContactItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isDateTimeItem()) {
            return new Mediaplayer((DateTimeItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isDimmerItem()) {
            return new Mediaplayer((DimmerItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isImageItem()) {
            return new Mediaplayer((ImageItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isNumberItem()) {
            return new Mediaplayer((NumberItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isPlayerItem()) {
            return new Mediaplayer((PlayerItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isStringItem()) {
            return new Mediaplayer((StringItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isSwitchItem()) {
            return new Mediaplayer((SwitchItem) mappingBase.mappedItem().getItem(),
                    MediaplayerDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }

        LOGGER.warn("Item {} ({}) with item type {} cannot be created as Entity mediaplayer", mappingBase.getId(),
                mappingBase.getItemLabel(), mappingBase.mappedItem().getItem().getClass().getSimpleName());
        return null;
    }

    private static @Nullable Mediaplayer createEntityMediaplayerGroup(MappingBase groupMappingBase) {
        Mediaplayer mediaplayerEntity = new Mediaplayer((GroupItem) groupMappingBase.mappedItem().getItem(),
                MediaplayerDeviceClass.parse(groupMappingBase.mappedMetadata().getDeviceClass()));

        for (MappingBase memberMappingBase : groupMappingBase.getMappingBaseMembers()) {
            Map<String, Object> entityConfig = memberMappingBase.mappedMetadata().getEntityConfiguration();
            final String prefix = memberMappingBase.mappedMetadata()
                    .getConfigSettingOrDefault(MediaplayerConfig.COMMAND_PREFIX, "");
            final String commandList = memberMappingBase.mappedMetadata()
                    .getConfigSettingOrDefault(MediaplayerConfig.COMMANDS, "");
            Mediaplayer mediaplayerMember = Objects.requireNonNullElse(createEntityMediaplayer(memberMappingBase),
                    new Mediaplayer());
            mediaplayerEntity.features.addAll(mediaplayerMember.features);
            if (mediaplayerMember.features.contains(EntityFeatures.SEND_CMD)) {
                if (commandList.length() > 0) {
                    for (String command : commandList.split(",")) {
                        mediaplayerEntity.addSimpleCommand(buildCommand(prefix, command.trim()), command.trim(),
                                memberMappingBase);
                    }
                }
            }
            final Optional<StateDescription> itemStateDescription = Optional
                    .ofNullable(memberMappingBase.mappedItem().getItemStateDescription());
            final Optional<BigDecimal> stateStep = itemStateDescription.isPresent()
                    ? Optional.ofNullable(itemStateDescription.get().getStep())
                    : Optional.empty();
            final Optional<Object> configVolumeSteps = Optional
                    .ofNullable(entityConfig.get(MediaplayerOption.VOLUME_STEPS));

            if (configVolumeSteps.isPresent()) {
                mediaplayerEntity.setVolumeSteps(Byte.valueOf(configVolumeSteps.get().toString()));
            } else if (stateStep.isPresent()) {
                mediaplayerEntity.setVolumeSteps(Float.valueOf(100f / stateStep.get().byteValue()).byteValue());
            }
        }
        // remote SEND_CMD (used in interface for settings, but not known as a feature for Mediaplayer )
        mediaplayerEntity.features.remove(EntityFeatures.SEND_CMD);
        return mediaplayerEntity;
    }

    private static @Nullable Number createEntityNumber(MappingBase mappingBase) {
        if (mappingBase.mappedItem().isDimmerItem() || mappingBase.mappedItem().isNumberItem()) {
            return new Number(mappingBase);
        }
        return null;
    }

    private static @Nullable Number createEntityNumberGroup(MappingBase groupMappingBase) {
        // not supported (yet)
        return null;
    }

    private static @Nullable Remote createEntityRemote(MappingBase mappingBase) {
        Remote remoteEntity = null;

        if (mappingBase.mappedItem().hasGroupFunction()) {
            // GroupItem with groupfunction not supported for Remote Entity
            return null;
        }
        final String prefix = mappingBase.mappedMetadata().getConfigSettingOrDefault(RemoteConfig.COMMAND_PREFIX, "");
        final String commandList = mappingBase.mappedMetadata().getConfigSettingOrDefault(RemoteConfig.COMMANDS, "");
        if (mappingBase.mappedItem().isGroupItem()) {
            remoteEntity = new Remote((GroupItem) mappingBase.mappedItem().getItem());
            if (mappingBase.mappedItem().hasItemCommands()) {
                for (String command : mappingBase.mappedItem().getItemCommands()) {
                    remoteEntity.addSimpleCommand(buildCommand(prefix, command), command, mappingBase);
                }
            } else if (commandList.length() > 0) {
                for (String command : commandList.split(",")) {
                    remoteEntity.addSimpleCommand(buildCommand(prefix, command.trim()), command.trim(), mappingBase);
                }
            }
        }
        if (mappingBase.mappedItem().isStringItem()) {
            remoteEntity = new Remote((StringItem) mappingBase.mappedItem().getItem());
            if (mappingBase.mappedItem().hasItemCommands()) {
                for (String command : mappingBase.mappedItem().getItemCommands()) {
                    remoteEntity.addSimpleCommand(buildCommand(prefix, command), command, mappingBase);
                }
            } else if (commandList.length() > 0) {
                for (String command : commandList.split(",")) {
                    remoteEntity.addSimpleCommand(buildCommand(prefix, command.trim()), command.trim(), mappingBase);
                }
            }
        }
        if (mappingBase.mappedItem().isNumberItem()) {
            remoteEntity = new Remote((NumberItem) mappingBase.mappedItem().getItem());
            remoteEntity.addSimpleCommand(buildCommand(prefix, RemoteCommandType.UP), RemoteCommandType.UP,
                    mappingBase);
            remoteEntity.addSimpleCommand(buildCommand(prefix, RemoteCommandType.DOWN), RemoteCommandType.DOWN,
                    mappingBase);
        }
        if (mappingBase.mappedItem().isSwitchItem()) {
            remoteEntity = new Remote((SwitchItem) mappingBase.mappedItem().getItem());
        }

        if (Objects.isNull(remoteEntity)) {
            LOGGER.warn("Item {} ({}) with item type {} cannot be created as Entity remote", mappingBase.getId(),
                    mappingBase.getItemLabel(), mappingBase.mappedItem().getItem().getClass().getSimpleName());
        }
        return remoteEntity;
    }

    private static @Nullable Remote createEntityRemoteGroup(MappingBase groupMappingBase) {
        Remote remoteEntity = new Remote((GroupItem) groupMappingBase.mappedItem().getItem());

        for (MappingBase memberMappingBase : groupMappingBase.getMappingBaseMembers()) {
            final String prefix = memberMappingBase.mappedMetadata()
                    .getConfigSettingOrDefault(RemoteConfig.COMMAND_PREFIX, "");
            final String commandList = memberMappingBase.mappedMetadata()
                    .getConfigSettingOrDefault(RemoteConfig.COMMANDS, "");

            if (memberMappingBase.mappedMetadata().hasFeature(EntityFeatures.ON_OFF)) {
                remoteEntity.features.add(EntityFeatures.ON_OFF);
            }
            if (memberMappingBase.mappedMetadata().hasFeature(EntityFeatures.TOGGLE)) {
                remoteEntity.features.add(EntityFeatures.TOGGLE);
            }

            for (EntityFeatures entityFeature : memberMappingBase.mappedMetadata().getEntityFeatures()) {
                final Optional<Set<String>> mapping = Optional.ofNullable(MAP_FEATURE_COMMANDS.get(entityFeature));
                if (mapping.isPresent()) {
                    for (String command : mapping.get()) {
                        remoteEntity.addSimpleCommand(buildCommand(prefix, command), command, memberMappingBase);
                    }
                }
            }

            if (memberMappingBase.mappedMetadata().hasFeature(MediaplayerFeature.SELECT_SOURCE)) {
                for (String command : memberMappingBase.mappedItem().getItemCommands()) {
                    remoteEntity.addSimpleCommand(buildCommand(RemoteCommandPrefix.INPUT, command), command,
                            memberMappingBase);
                }
            }
            if (memberMappingBase.mappedMetadata().hasFeature(MediaplayerFeature.SELECT_SOUND_MODE)) {
                for (String command : memberMappingBase.mappedItem().getItemCommands()) {
                    remoteEntity.addSimpleCommand(buildCommand(RemoteCommandPrefix.MODE, command), command,
                            memberMappingBase);
                }
            }

            if (memberMappingBase.mappedItem().isStringItem()
                    && memberMappingBase.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)) {
                if (memberMappingBase.mappedItem().hasItemCommands()) {
                    for (String command : memberMappingBase.mappedItem().getItemCommands()) {
                        remoteEntity.addSimpleCommand(buildCommand(prefix, command), command, memberMappingBase);
                    }
                } else if (commandList.length() > 0) {
                    for (String command : commandList.split(",")) {
                        remoteEntity.addSimpleCommand(buildCommand(prefix, command.trim()), command.trim(),
                                memberMappingBase);
                    }
                }
            }

            if (memberMappingBase.mappedItem().isNumberItem()
                    && memberMappingBase.mappedMetadata().hasFeature(EntityFeatures.SEND_CMD)) {
                remoteEntity.addSimpleCommand(buildCommand(prefix, RemoteCommandType.UP), RemoteCommandType.UP,
                        memberMappingBase);
                remoteEntity.addSimpleCommand(buildCommand(prefix, RemoteCommandType.DOWN), RemoteCommandType.DOWN,
                        memberMappingBase);
            }
        }

        return remoteEntity;
    }

    private static @Nullable Select createEntitySelect(MappingBase mappingBase) {
        final List<String> optionList = Utils
                .stringToList(mappingBase.mappedMetadata().getConfigSettingOrDefault(SelectConfig.OPTIONS, ""), ",");
        final List<String> selectedOptions = Utils.stringToList(
                mappingBase.mappedMetadata().getConfigSettingOrDefault(MetadataConfigKeys.SELECTED_OPTIONS, ""), ",");

        if (mappingBase.mappedItem().isStringItem()) {
            if (!mappingBase.mappedItem().getItemCommands().isEmpty()) {
                return new Select((StringItem) mappingBase.mappedItem().getItem(),
                        mappingBase.mappedItem().getItemCommands(), selectedOptions);
            } else if (!optionList.isEmpty()) {
                return new Select((StringItem) mappingBase.mappedItem().getItem(), optionList);
            } else {
                return new Select((StringItem) mappingBase.mappedItem().getItem());
            }
        }
        return null;
    }

    private static @Nullable Select createEntitySelectGroup(MappingBase groupMappingBase) {
        Set<String> options = new HashSet<>();
        Set<String> selectedOptions = new HashSet<>();

        for (MappingBase member : groupMappingBase.getMappingBaseMembers()) {
            final List<String> optionList = Utils
                    .stringToList(member.mappedMetadata().getConfigSettingOrDefault(SelectConfig.OPTIONS, ""), ",");

            if (member.mappedItem().isStringItem()) {
                options.addAll(member.mappedItem().getItemCommands());
            } else if (!optionList.isEmpty()) {
                options.addAll(optionList);
            }
            selectedOptions.addAll(Utils.stringToList(
                    member.mappedMetadata().getConfigSettingOrDefault(MetadataConfigKeys.SELECTED_OPTIONS, ""), ","));
        }

        return new Select((GroupItem) groupMappingBase.mappedItem().getItem(), new ArrayList<>(options),
                new ArrayList<>(selectedOptions));
    }

    private static @Nullable Sensor createEntitySensor(MappingBase mappingBase) {

        Sensor sensor = null;
        if (mappingBase.mappedItem().hasGroupFunction()) {
            // for now no specific actions for Items with groupfunctions as EntitySensors (e.g Min temperature for
            // multiple temperatures)
        }

        if (mappingBase.mappedItem().isContactItem() || mappingBase.mappedItem().isDateTimeItem()
                || mappingBase.mappedItem().isNumberItem() || mappingBase.mappedItem().isStringItem()
                || mappingBase.mappedItem().isSwitchItem() || mappingBase.mappedItem().isGroupItem()) {
            if (mappingBase.mappedMetadata().hasConfigSettings()) {
                return new Sensor(mappingBase.mappedItem().getItem(),
                        SensorDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()),
                        mappingBase.mappedMetadata().getEntityConfiguration());
            }
            if (mappingBase.mappedMetadata().hasDeviceClass()) {
                return new Sensor(mappingBase.mappedItem().getItem(),
                        SensorDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
            }
            final Optional<StateDescription> itemStateDescription = Optional
                    .ofNullable(mappingBase.mappedItem().getItemStateDescription());
            if (itemStateDescription.isPresent()) {
                sensor = new Sensor(mappingBase.mappedItem().getItem(),
                        SensorMappings.mapDimensionToDeviceClass(mappingBase.mappedItem().getItem()));

                SensorOptions sensorOptions = new SensorOptions();
                Optional<BigDecimal> stateMin = Optional.ofNullable(itemStateDescription.get().getMinimum());
                if (stateMin.isPresent()) {
                    sensorOptions.minValue = stateMin.get().intValueExact();
                }

                Optional<BigDecimal> stateMax = Optional.ofNullable(itemStateDescription.get().getMaximum());
                if (stateMax.isPresent()) {
                    sensorOptions.maxValue = stateMax.get().intValueExact();
                }

                String unit = MetadataFunctions.getMetadataUnit(mappingBase.getId());
                if (!unit.isEmpty()) {
                    sensorOptions.customUnit = Utils.setLanguageText(unit);
                }

                if (stateMin.isPresent() || stateMax.isPresent() || !unit.isEmpty()) {
                    sensor.options = sensorOptions;
                }

            } else {
                return new Sensor(mappingBase.mappedItem().getItem(),
                        SensorDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
            }
        }
        if (Objects.isNull(sensor)) {
            LOGGER.warn("Item {} ({}) with item type {} cannot be created as Entity sensor", mappingBase.getId(),
                    mappingBase.getItemLabel(), mappingBase.mappedItem().getItem().getClass().getSimpleName());
        }
        return sensor;
    }

    private static @Nullable Sensor createEntitySensorGroup(MappingBase groupMappingBase) {
        // what is the function of Sensor group ????
        if (groupMappingBase.mappedMetadata().hasConfigSettings()) {
            return new Sensor(groupMappingBase.mappedItem().getItem(),
                    SensorDeviceClass.parse(groupMappingBase.mappedMetadata().getDeviceClass()),
                    groupMappingBase.mappedMetadata().getEntityConfiguration());
        } else {
            return new Sensor(groupMappingBase.mappedItem().getItem(),
                    SensorDeviceClass.parse(groupMappingBase.mappedMetadata().getDeviceClass()));
        }
    }

    private static @Nullable Switch createEntitySwitch(MappingBase mappingBase) {
        if (mappingBase.mappedItem().hasGroupFunction() || mappingBase.mappedItem().isGroupItem()) {
            return new Switch((GroupItem) mappingBase.mappedItem().getItem(),
                    SwitchDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isContactItem()) {
            return new Switch((ContactItem) mappingBase.mappedItem().getItem(),
                    SwitchDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isSwitchItem()) {
            return new Switch((SwitchItem) mappingBase.mappedItem().getItem(),
                    SwitchDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isDimmerItem()) {
            return new Switch((DimmerItem) mappingBase.mappedItem().getItem(),
                    SwitchDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isPlayerItem()) {
            return new Switch((PlayerItem) mappingBase.mappedItem().getItem(),
                    SwitchDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        if (mappingBase.mappedItem().isRollershutterItem()) {
            return new Switch((RollershutterItem) mappingBase.mappedItem().getItem(),
                    SwitchDeviceClass.parse(mappingBase.mappedMetadata().getDeviceClass()));
        }
        LOGGER.warn("Item {} ({}) with item type {} cannot be created as Entity switch", mappingBase.getId(),
                mappingBase.getItemLabel(), mappingBase.mappedItem().getItem().getClass().getSimpleName());
        return null;
    }

    private static @Nullable Switch createEntitySwitchGroup(MappingBase groupMappingBase) {
        return new Switch((GroupItem) groupMappingBase.mappedItem().getItem(),
                SwitchDeviceClass.parse(groupMappingBase.mappedMetadata().getDeviceClass()));
    }

    private static @Nullable VoiceAssistant createEntityVoiceAssistant(MappingBase mappingBase) {
        return new VoiceAssistant();
    }

    private static @Nullable VoiceAssistant createEntityVoiceAssistantGroup(MappingBase groupMappingBase) {
        return new VoiceAssistant();
    }

    private static @Nullable Webview createEntityWebview(MappingBase mappingBase) {
        if (mappingBase.mappedItem().isStringItem()) {
            return new Webview(mappingBase);
        }
        return null;
    }

    private static final String buildCommand(String prefix, Command command) {
        return buildCommand(prefix, command.toString());
    }

    private static final String buildCommand(String prefix, String command) {
        if (prefix.isEmpty()) {
            return buildCommand(command);
        }
        if (prefix.substring(prefix.length() - 1).equals("_")) {
            return buildCommand(prefix + command);
        }
        return buildCommand(prefix + "_" + command);
    }

    private static final String buildCommand(String command) {
        // Simplified command naming (no reference to entity or attribute)
        // return StringUtils.left(entityName + "_" + command, 20).toUpperCase();
        if (command.length() < 21) {
            return command.toUpperCase().replaceAll("[^A-Z0-9\\/_.:+#*°@%()?-]", "_");
        }
        return command.substring(0, 19).toUpperCase().replaceAll("[^A-Z0-9\\/_.:+#*°@%()?-]", "_");
    }
}
