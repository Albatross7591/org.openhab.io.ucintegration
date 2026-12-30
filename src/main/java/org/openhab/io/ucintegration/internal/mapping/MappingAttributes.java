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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.HTTP_PROTOCOL;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_IMAGE_PATH;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.measure.Unit;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.library.types.DateTimeType;
import org.openhab.core.library.types.DecimalType;
import org.openhab.core.library.types.PercentType;
import org.openhab.core.library.types.QuantityType;
import org.openhab.core.thing.ThingStatus;
import org.openhab.core.types.State;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.monitoring.ItemEvents;
import org.openhab.io.ucintegration.internal.openhab.item.ItemState;
import org.openhab.io.ucintegration.internal.openhab.item.ItemTags;
import org.openhab.io.ucintegration.internal.openhab.media.MediaPlayAction;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataConfigKeys;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;
import org.openhab.io.ucintegration.internal.uc.entity.EntityStates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateFeature;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateState;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverConfig;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverFeature;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverState;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitterAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitterState;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightFeature;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerFeature;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerMute;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerState;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberOption;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberState;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteState;
import org.openhab.io.ucintegration.internal.uc.entity.select.Select;
import org.openhab.io.ucintegration.internal.uc.entity.select.SelectAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.select.SelectState;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorState;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchState;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * This class maps Item states to Entity attributes (used in {@link ItemEvents})
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MappingAttributes {
    public static final HashMap<EntityAttributes, Object> getEntityAttributes(String entityId) {
        return getEntityAttributes(MappingRegistry.getEntity(entityId));
    }

    public static final HashMap<EntityAttributes, Object> getEntityAttributes(@Nullable Entity entity) {
        if (Objects.isNull(entity)) {
            return new HashMap<EntityAttributes, Object>(Map.of(EntityAttributes.STATE, EntityStates.UNAVAILABLE));
        }

        final MappingData mappingData = new MappingData(Objects.requireNonNull(entity));

        if (mappingData.mappedMetadata().isMember()) {
            // entity can not be a member !
            return new HashMap<EntityAttributes, Object>();
        }
        if (mappingData.getThingStatus() == ThingStatus.OFFLINE) {
            return new HashMap<EntityAttributes, Object>(Map.of(EntityAttributes.STATE, EntityStates.UNAVAILABLE));
        }
        if (mappingData.mappedMetadata().isGroup()) {
            return getAttributesGroup(mappingData);
        }
        return getAttributesEntity(mappingData);
    }

    public static final HashMap<EntityAttributes, Object> getAttributes(MappingData mappingData) {
        if (mappingData.mappedMetadata().isGroup()) {
            return getAttributesGroup(mappingData);
        }
        if (mappingData.mappedMetadata().isMember()) {
            // entity can not be a member
            return new HashMap<EntityAttributes, Object>();
        }
        if (mappingData.getThingStatus() == ThingStatus.OFFLINE) {
            return new HashMap<EntityAttributes, Object>(Map.of(EntityAttributes.STATE, EntityStates.UNAVAILABLE));
        }
        return getAttributesEntity(mappingData);
    }

    private static final HashMap<EntityAttributes, Object> getAttributesGroup(MappingData groupMappingData) {
        switch (groupMappingData.mappedEntity().getEntity().entityType) {
            case EntityType.BUTTON:
                return getAttributesButton(groupMappingData);
            case EntityType.CLIMATE:
                return getAttributesClimateAdvanced(groupMappingData);
            case EntityType.COVER:
                return getAttributesCoverAdvanced(groupMappingData);
            case EntityType.IR_EMITTER:
                return getAttributesIrEmitter(groupMappingData);
            case EntityType.LIGHT:
                return getAttributesLightAdvanced(groupMappingData);
            case EntityType.MEDIA_PLAYER:
                return getAttributesMediaplayerAdvanced(groupMappingData);
            case EntityType.NUMBER:
                return getAttributesNumber(groupMappingData);
            case EntityType.REMOTE:
                return getAttributesRemote(groupMappingData);
            case EntityType.SELECT:
                return getAttributesSelect(groupMappingData);
            case EntityType.SENSOR:
                return getAttributesSensor(groupMappingData);
            case EntityType.SWITCH:
                return getAttributesSwitchAdvanced(groupMappingData);
            case EntityType.VOICE_ASSISTANT:
                return getAttributesVoiceAssistant(groupMappingData);
            case EntityType.WEBVIEW:
                return getAttributesWebview(groupMappingData);
            case EntityType.EMPTY:
                return new HashMap<EntityAttributes, Object>();
            default:
                return new HashMap<EntityAttributes, Object>(Map.of(EntityAttributes.STATE, EntityStates.UNKNOWN));
        }
    }

    public static final HashMap<EntityAttributes, Object> getMemberAttributes(MappingData memberMappingData,
            EntityType parentEntityType) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        switch (parentEntityType) {
            case EntityType.BUTTON:
                attributes = getAttributesButton(memberMappingData);
                break;
            case EntityType.CLIMATE:
                attributes = getAttributesClimate(memberMappingData);
                break;
            case EntityType.COVER:
                attributes = getAttributesCover(memberMappingData);
                break;
            case EntityType.IR_EMITTER:
                attributes = getAttributesIrEmitter(memberMappingData);
                break;
            case EntityType.LIGHT:
                attributes = getAttributesLight(memberMappingData);
                break;
            case EntityType.MEDIA_PLAYER:
                attributes = getAttributesMediaplayer(memberMappingData);
                break;
            case EntityType.REMOTE:
                attributes = getAttributesRemote(memberMappingData);
                break;
            case EntityType.NUMBER:
                attributes = getAttributesNumber(memberMappingData);
                break;
            case EntityType.SELECT:
                attributes = getAttributesSelect(memberMappingData);
                break;
            case EntityType.SENSOR:
                attributes = getAttributesSensor(memberMappingData);
                break;
            case EntityType.SWITCH:
                attributes = getAttributesSwitch(memberMappingData);
                break;
            case EntityType.VOICE_ASSISTANT:
                attributes = getAttributesVoiceAssistant(memberMappingData);
                break;
            case EntityType.WEBVIEW:
                attributes = getAttributesWebview(memberMappingData);
                break;
            case EntityType.EMPTY:
                return new HashMap<EntityAttributes, Object>();
            default:
                return new HashMap<EntityAttributes, Object>();

        }
        // members don't hava a state for UC remotes
        attributes.remove(EntityAttributes.STATE);
        return attributes;
    }

    public static final HashMap<EntityAttributes, Object> getAttributesEntity(MappingData mappingData) {
        switch (mappingData.mappedEntity().getEntity().entityType) {
            case EntityType.BUTTON:
                return getAttributesButton(mappingData);
            case EntityType.CLIMATE:
                return getAttributesClimate(mappingData);
            case EntityType.COVER:
                return getAttributesCover(mappingData);
            case EntityType.IR_EMITTER:
                return getAttributesIrEmitter(mappingData);
            case EntityType.LIGHT:
                return getAttributesLight(mappingData);
            case EntityType.MEDIA_PLAYER:
                return getAttributesMediaplayer(mappingData);
            case EntityType.NUMBER:
                return getAttributesNumber(mappingData);
            case EntityType.REMOTE:
                return getAttributesRemote(mappingData);
            case EntityType.SELECT:
                return getAttributesSelect(mappingData);
            case EntityType.SENSOR:
                return getAttributesSensor(mappingData);
            case EntityType.SWITCH:
                return getAttributesSwitch(mappingData);
            case EntityType.VOICE_ASSISTANT:
                return getAttributesVoiceAssistant(mappingData);
            case EntityType.WEBVIEW:
                return getAttributesWebview(mappingData);
            case EntityType.EMPTY:
                return new HashMap<EntityAttributes, Object>();
            default:
                return new HashMap<EntityAttributes, Object>(Map.of(EntityAttributes.STATE, EntityStates.UNKNOWN));
        }
    }

    private static final HashMap<EntityAttributes, Object> getAttributesButton(MappingData mappingData) {
        return new HashMap<EntityAttributes, Object>(
                Map.of(EntityAttributes.STATE, mappingData.mappedEntity().getState()));
    }

    private static final HashMap<EntityAttributes, Object> getAttributesClimate(MappingData mappingData) {
        if (mappingData.mappedItem().state().isUnDefTypeState()) {
            return new HashMap<EntityAttributes, Object>(Map.of(ClimateAttribute.STATE, EntityStates.UNKNOWN));
        }

        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(ClimateAttribute.STATE, mappingData.mappedEntity().getState());

        Float itemValue = 0f;
        final DecimalType state = mappingData.mappedItem().getStateAs(DecimalType.class);
        if (Objects.nonNull(state)) {
            itemValue = state.floatValue();
        }
        if (mappingData.mappedMetadata().hasFeature(ClimateFeature.CURRENT_TEMPERATURE)) {
            attributes.putIfAbsent(ClimateAttribute.CURRENT_TEMPERATURE, itemValue);
        }
        if (mappingData.mappedMetadata().hasFeature(ClimateFeature.TARGET_TEMPERATURE)) {
            if (mappingData.mappedItem().isDimmerItem()) {
                // Planned feature TARGET_TEMPERATURE_RANGE -> use min and max value for calculation?
                attributes.putIfAbsent(ClimateAttribute.TARGET_TEMPERATURE,
                        (itemValue * PercentType.HUNDRED.floatValue()));
            } else {
                attributes.putIfAbsent(ClimateAttribute.TARGET_TEMPERATURE, itemValue);
            }
        }
        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesClimateAdvanced(MappingData groupMappingData) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(ClimateAttribute.STATE, groupMappingData.mappedEntity().getState());

        for (MappingData memberMappingData : groupMappingData.getMappingDataMembers()) {
            if (memberMappingData.mappedItem().state().isUnDefTypeState()) {
                continue;
            }
            Float itemValue = Optional.ofNullable(memberMappingData.mappedItem().getStateAs(DecimalType.class))
                    .orElseGet(() -> DecimalType.ZERO).floatValue();

            if (memberMappingData.mappedMetadata().hasFeature(ClimateFeature.CURRENT_TEMPERATURE)) {
                attributes.putIfAbsent(ClimateAttribute.CURRENT_TEMPERATURE, itemValue);
            }
            if (memberMappingData.mappedMetadata().hasFeature(ClimateFeature.TARGET_TEMPERATURE)) {
                if (memberMappingData.mappedItem().isDimmerItem()) {
                    // Planned feature TARGET_TEMPERATURE_RANGE -> use min and max value for calculation?
                    attributes.putIfAbsent(ClimateAttribute.TARGET_TEMPERATURE,
                            (itemValue * PercentType.HUNDRED.floatValue()));
                } else {
                    attributes.putIfAbsent(ClimateAttribute.TARGET_TEMPERATURE, itemValue);
                }
            }
            if (memberMappingData.mappedMetadata().hasFeature(ClimateFeature.FAN)) {
                // Planned feature
                // attributes.putIfAbsent(ClimateAttribute.FAN_MOD, ClimateState.OFF);
            }
            // Planned feature
            // attributes.put(ClimateAttribute.TARGET_TEMPERATURE_HIGH, state);
            // attributes.put(ClimateAttribute.TARGET_TEMPERATURE_LOW, state);
        }
        return new HashMap<EntityAttributes, Object>(Map.of(ClimateAttribute.STATE, ClimateState.UNKNOWN));
    }

    private static final HashMap<EntityAttributes, Object> getAttributesCover(MappingData mappingData) {
        if (mappingData.mappedItem().state().isUnDefTypeState()) {
            return new HashMap<EntityAttributes, Object>(Map.of(CoverAttribute.STATE, CoverState.UNKNOWN));
        }
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(CoverAttribute.STATE, mappingData.mappedEntity().getState());
        final CoverConfig config = new CoverConfig(mappingData);

        Integer position = 0;
        if (mappingData.mappedItem().isStringItem()) {
            position = Integer.valueOf(mappingData.mappedItem().getState().toString());
        } else if (mappingData.mappedItem().isRollershutterItem() || mappingData.mappedItem().isDimmerItem()) {
            if (!config.invert) {
                position = Optional.ofNullable(mappingData.mappedItem().getStateAs(PercentType.class))
                        .orElseGet(() -> PercentType.ZERO).intValue();
            } else {
                position = 100 - Optional.ofNullable(mappingData.mappedItem().getStateAs(PercentType.class))
                        .orElseGet(() -> PercentType.ZERO).intValue();
            }
        } else if (mappingData.mappedItem().isNumberItem()) {
            position = Utils.calculatePercentageValue(config.openValue, config.closeValue,
                    Optional.ofNullable(mappingData.mappedItem().getStateAs(DecimalType.class))
                            .orElseGet(() -> DecimalType.ZERO),
                    config.invert);
        }
        if (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)) {
            attributes.putIfAbsent(CoverAttribute.POSITION, position);
        }
        if (mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION)) {
            attributes.putIfAbsent(CoverAttribute.TILT_POSITION, position);
        }

        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesCoverAdvanced(MappingData groupMappingData) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(CoverAttribute.STATE, groupMappingData.mappedEntity().getState());

        for (MappingData memberMappingData : groupMappingData.getMappingDataMembers()) {
            if (memberMappingData.mappedItem().state().isUnDefTypeState()) {
                continue;
            }
            // easy solution: pick first cover for data
            if (memberMappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)) {
                if (memberMappingData.mappedItem().isNumberItem() && Optional
                        .ofNullable(memberMappingData.mappedItem().getStateAs(DecimalType.class)).isPresent()) {
                    attributes.putIfAbsent(CoverAttribute.POSITION,
                            Optional.ofNullable(memberMappingData.mappedItem().getStateAs(DecimalType.class))
                                    .orElseGet(() -> DecimalType.ZERO).intValue());
                } else if (memberMappingData.mappedItem().isDimmerItem()) {
                    attributes.putIfAbsent(CoverAttribute.POSITION,
                            Optional.ofNullable(memberMappingData.mappedItem().getStateAs(PercentType.class))
                                    .orElseGet(() -> PercentType.ZERO).intValue());
                }
            }
            if (memberMappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION)) {
                if (memberMappingData.mappedItem().isNumberItem()) {
                    attributes.putIfAbsent(CoverAttribute.TILT_POSITION,
                            Optional.ofNullable(memberMappingData.mappedItem().getStateAs(DecimalType.class))
                                    .orElseGet(() -> DecimalType.ZERO).intValue());
                } else if (memberMappingData.mappedItem().isDimmerItem()) {
                    attributes.putIfAbsent(CoverAttribute.TILT_POSITION,
                            Optional.ofNullable(memberMappingData.mappedItem().getStateAs(PercentType.class))
                                    .orElseGet(() -> PercentType.ZERO).intValue());
                }
            }
        }
        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesIrEmitter(MappingData mappingData) {
        if (mappingData.mappedItem().state().isUnDefTypeState()) {
            return new HashMap<EntityAttributes, Object>(Map.of(IrEmitterAttribute.STATE, IrEmitterState.ON));
        }
        return new HashMap<EntityAttributes, Object>(
                Map.of(IrEmitterAttribute.STATE, mappingData.mappedEntity().getState()));
    }

    private static final HashMap<EntityAttributes, Object> getAttributesLight(MappingData mappingData) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(LightAttribute.STATE, mappingData.mappedEntity().getState());

        if (mappingData.mappedItem().isColorItem()) {
            if (mappingData.mappedItem().state().isHSBTypeTypeState()) {
                final MappingColor color = new MappingColor(mappingData.mappedItem().getState());
                attributes.put(LightAttribute.HUE, color.getHueValue());
                attributes.put(LightAttribute.SATURATION, (color.getSaturationValue()));
                attributes.put(LightAttribute.BRIGHTNESS, (color.getBrightnessValue()));
                if (mappingData.mappedMetadata().hasFeature(LightFeature.COLOR_TEMPERATURE)) {
                    attributes.put(LightAttribute.COLOR_TEMPERATURE, color.getKelvinPercentage().byteValue());
                }
            } else {
                attributes.put(LightAttribute.HUE, 0);
                attributes.put(LightAttribute.SATURATION, 0);
                attributes.put(LightAttribute.BRIGHTNESS, 0);
            }
        } else if (mappingData.mappedItem().isDimmerItem()
                && mappingData.mappedMetadata().hasFeature(LightFeature.DIM)) {
            attributes.put(LightAttribute.BRIGHTNESS,
                    (Optional.ofNullable(mappingData.mappedItem().getStateAs(PercentType.class))
                            .orElseGet(() -> PercentType.ZERO).floatValue() * 2.55));
        } else if (mappingData.mappedItem().hasTag(ItemTags.COLOR_TEMPERATURE)
                || mappingData.mappedMetadata().hasFeature(LightFeature.COLOR_TEMPERATURE)) {
            if (mappingData.mappedItem().isDimmerItem()) {
                attributes.put(LightAttribute.COLOR_TEMPERATURE,
                        new MappingColor(Optional.ofNullable(mappingData.mappedItem().getStateAs(PercentType.class))
                                .orElseGet(() -> PercentType.ZERO)).getKelvinPercentage().byteValue());
            } else if (mappingData.mappedItem().isNumberItem()) {
                attributes.put(LightAttribute.COLOR_TEMPERATURE,
                        new MappingColor(Optional.ofNullable(mappingData.mappedItem().getStateAs(DecimalType.class))
                                .orElseGet(() -> DecimalType.ZERO).doubleValue()).getKelvinPercentage().byteValue());
            }
        } else {
            attributes.put(LightAttribute.COLOR_TEMPERATURE, 0);
        }

        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesLightAdvanced(MappingData groupMappingData) {
        // easy solution: pick first for data (in this order):
        // 1 coloritem found: add HSB (and colortemperature if applicable)
        // 2 only dimmeritem found: add brightness
        // 3 don't add attributes
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(LightAttribute.STATE, groupMappingData.mappedEntity().getState());

        MappingColor color = null;
        Integer brightness = null;
        Boolean addColorTemperature = false;
        Byte colorTemperature = null;

        for (MappingData memberMappingData : groupMappingData.getMappingDataMembers()) {
            if (memberMappingData.mappedItem().state().isUnDefTypeState()) {
                continue;
            }
            // easy solution: pick first cover for data
            if (memberMappingData.mappedItem().isColorItem() && Objects.isNull(color)
                    && memberMappingData.mappedItem().state().isHSBTypeTypeState()) {
                color = new MappingColor(memberMappingData.mappedItem().getState());
            } else if (memberMappingData.mappedItem().isDimmerItem()
                    && memberMappingData.mappedMetadata().hasFeature(LightFeature.DIM) && Objects.isNull(brightness)) {
                final Optional<PercentType> dim = Optional
                        .ofNullable(memberMappingData.mappedItem().getStateAs(PercentType.class));
                if (dim.isPresent()) {
                    brightness = Double.valueOf(dim.get().doubleValue() * 2.55).intValue();
                }
            }
            if (memberMappingData.mappedMetadata().hasFeature(LightFeature.COLOR_TEMPERATURE)
                    && Objects.isNull(colorTemperature)) {
                addColorTemperature = true;

                if (memberMappingData.mappedItem().isDimmerItem()) {
                    Optional<PercentType> state = Optional
                            .ofNullable(memberMappingData.mappedItem().getStateAs(PercentType.class));
                    if (state.isPresent()) {
                        colorTemperature = new MappingColor(state.get()).getKelvinPercentage().byteValue();
                    }
                } else if (memberMappingData.mappedItem().isNumberItem()) {
                    Optional<DecimalType> state = Optional
                            .ofNullable(memberMappingData.mappedItem().getStateAs(DecimalType.class));
                    if (state.isPresent()) {
                        colorTemperature = new MappingColor(state.get().doubleValue()).getKelvinPercentage()
                                .byteValue();
                    }
                }
            }
        }

        if (Objects.nonNull(color)) {
            attributes.put(LightAttribute.HUE, color.getHueValue());
            attributes.put(LightAttribute.SATURATION, color.getSaturationValue());
            attributes.put(LightAttribute.BRIGHTNESS, color.getBrightnessValue());
        } else if (Objects.nonNull(brightness)) {
            attributes.put(LightAttribute.BRIGHTNESS, brightness);
        }
        if (addColorTemperature) {
            if (Objects.nonNull(colorTemperature)) {
                attributes.put(LightAttribute.COLOR_TEMPERATURE, colorTemperature);
            } else if (Objects.nonNull(color)) {
                attributes.put(LightAttribute.COLOR_TEMPERATURE, color.getKelvinPercentage().byteValue());
            } else {
                attributes.put(LightAttribute.COLOR_TEMPERATURE, 0);
            }
        }
        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesMediaplayer(MappingData mappingData) {
        if (mappingData.mappedItem().state().isUnDefTypeState()) {
            return new HashMap<EntityAttributes, Object>(Map.of(MediaplayerAttribute.STATE, MediaplayerState.UNKNOWN));
        }

        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(MediaplayerAttribute.STATE, mappingData.mappedEntity().getState());

        final State itemState = mappingData.mappedItem().getState();
        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.VOLUME)
                || mappingData.mappedMetadata().hasFeature(MediaplayerFeature.VOLUME_UP_DOWN)) {
            if (mappingData.mappedItem().isNumberItem()) {
                attributes.put(MediaplayerAttribute.VOLUME,
                        Optional.ofNullable(itemState.as(DecimalType.class)).orElse(new DecimalType(0)).intValue());
            } else if (mappingData.mappedItem().isDimmerItem()) {
                attributes.put(MediaplayerAttribute.VOLUME,
                        Optional.ofNullable(itemState.as(PercentType.class)).orElse(new PercentType(0)).intValue());
            } else {
                attributes.put(MediaplayerAttribute.VOLUME, 0);
            }
        }
        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MUTE)
                || mappingData.mappedMetadata().hasFeature(MediaplayerFeature.UNMUTE)
                || mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MUTE_TOGGLE)) {
            attributes.put(MediaplayerAttribute.MUTED, MediaplayerMute.parse(itemState.toString()).value());
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.REPEAT)) {
            attributes.put(MediaplayerAttribute.REPEAT, itemState.toString());
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.SHUFFLE)) {
            attributes.put(MediaplayerAttribute.SHUFFLE, itemState.toString());
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_POSITION)
                || mappingData.mappedMetadata().hasFeature(MediaplayerFeature.SEEK)) {
            if (mappingData.mappedItem().isDateTimeItem()) {
                attributes.put(MediaplayerAttribute.MEDIA_POSITION, DateTimeType.class.cast(itemState)
                        .getZonedDateTime(ZoneId.systemDefault()).toLocalTime().toSecondOfDay());
            }
            if (mappingData.mappedItem().isStringItem()) {
                attributes.put(MediaplayerAttribute.MEDIA_POSITION,
                        Utils.timeStringToDuration(itemState.toFullString()).toSeconds());
            }
            if (mappingData.mappedItem().isNumberItem()) {
                final Optional<DecimalType> itemValue = Optional.ofNullable(itemState.as(DecimalType.class));
                if (itemValue.isPresent()) {
                    if (itemValue.get().intValue() > 1000) {
                        attributes.put(MediaplayerAttribute.MEDIA_POSITION,
                                Float.valueOf(itemValue.get().intValue() / 1000).intValue());
                    } else {
                        attributes.put(MediaplayerAttribute.MEDIA_POSITION, itemValue.get().intValue());
                    }
                }
            } else {
                attributes.put(MediaplayerAttribute.MEDIA_POSITION, 0);
            }
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_DURATION)) {
            if (mappingData.mappedItem().isDateTimeItem()) {
                attributes.put(MediaplayerAttribute.MEDIA_DURATION, DateTimeType.class.cast(itemState)
                        .getZonedDateTime(ZoneId.systemDefault()).toLocalTime().toSecondOfDay());
            }
            if (mappingData.mappedItem().isStringItem()) {
                attributes.put(MediaplayerAttribute.MEDIA_DURATION,
                        Utils.timeStringToDuration(itemState.toFullString()).toSeconds());
            }
            if (mappingData.mappedItem().isNumberItem()) {
                Optional<DecimalType> itemValue = Optional.ofNullable(itemState.as(DecimalType.class));
                if (itemValue.isPresent()) {
                    if (itemValue.get().intValue() > 1000) {
                        attributes.put(MediaplayerAttribute.MEDIA_DURATION,
                                Duration.ofMillis(itemValue.get().longValue()).toSeconds());
                    } else {
                        attributes.put(MediaplayerAttribute.MEDIA_DURATION, itemValue.get().intValue());
                    }
                } else {
                    attributes.put(MediaplayerAttribute.MEDIA_DURATION, 0);
                }
            }
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_ALBUM)) {
            attributes.put(MediaplayerAttribute.MEDIA_ALBUM, itemState.toString());
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_ARTIST)) {
            attributes.put(MediaplayerAttribute.MEDIA_ARTIST, itemState.toString());
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_TITLE)) {
            attributes.put(MediaplayerAttribute.MEDIA_TITLE, itemState.toString());
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_IMAGE_URL)) {
            if (mappingData.mappedItem().isImageItem()) {
                final String url = String.format("%s://%s/%s/%s/%s.jpg", HTTP_PROTOCOL,
                        UcIntegrationServiceContext.getOpenhabAddress(), INTEGRATION_IMAGE_PATH, mappingData.getId(),
                        LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSSSSS")));
                attributes.put(MediaplayerAttribute.MEDIA_IMAGE_URL, url);
            }
            if (mappingData.mappedItem().isStringItem()) {
                attributes.put(MediaplayerAttribute.MEDIA_IMAGE_URL, itemState.toString());
            }
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_TYPE)) {
            attributes.put(MediaplayerAttribute.MEDIA_TYPE, mappingData.mappedItem().getItemCommands());
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.SELECT_SOURCE)) {
            attributes.put(MediaplayerAttribute.SOURCE, itemState.toString());
            attributes.put(MediaplayerAttribute.SOURCE_LIST, mappingData.mappedItem().getItemCommands());
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.SELECT_SOUND_MODE)) {
            attributes.put(MediaplayerAttribute.SOUND_MODE, itemState.toString());
            attributes.put(MediaplayerAttribute.SOUND_MODE_LIST, mappingData.mappedItem().getItemCommands());
        }

        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesMediaplayerAdvanced(
            MappingData groupMappingData) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(MediaplayerAttribute.STATE, groupMappingData.mappedEntity().getState());

        List<String> mediaClasses = new ArrayList<>();
        Boolean hasActions = false;

        HashMap<EntityAttributes, Object> attributesMember = new HashMap<>();
        for (MappingData memberMappingData : groupMappingData.getMappingDataMembers()) {
            attributesMember = getAttributesMediaplayer(memberMappingData);
            // only add not known attributes
            attributes.putAll(attributesMember.entrySet().stream().filter(e -> !attributes.containsKey(e.getKey()))
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
            if (memberMappingData.mappedMetadata().hasFeature(MediaplayerFeature.PLAY_MEDIA)
                    || memberMappingData.mappedMetadata().hasFeature(MediaplayerFeature.BROWSE_MEDIA)
                    || memberMappingData.mappedMetadata().hasFeature(MediaplayerFeature.SEARCH_MEDIA)) {
                hasActions = true;
                if (memberMappingData.mappedMetadata().hasConfigSetting(MetadataConfigKeys.MEDIA_CLASS)) {
                    mediaClasses.add(memberMappingData.mappedMetadata()
                            .getConfigSettingOrDefault(MetadataConfigKeys.MEDIA_CLASS, ""));
                }
            }
        }
        if (hasActions) {
            // TODO temporary solution to support all actions when BROWSE_MEDIA, SEARCH_MEDIA or PLAY_MEDIA is enabled
            String[] actions = new String[] { MediaPlayAction.ADD_TO_QUEUE.toString(),
                    MediaPlayAction.PLAY_NEXT.toString(), MediaPlayAction.PLAY_NOW.toString() };
            attributes.put(MediaplayerAttribute.PLAY_MEDIA_ACTION, actions);
        }

        if (!mediaClasses.isEmpty()) {
            attributes.put(MediaplayerAttribute.SEARCH_MEDIA_CLASSES, mediaClasses);
        }
        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesNumber(MappingData mappingData) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        if (mappingData.mappedItem().state().isUnDefTypeState()) {
            attributes.put(NumberAttribute.STATE, NumberState.UNAVAILABLE);
            attributes.put(NumberAttribute.VALUE, null);
        } else if (mappingData.mappedMetadata().getConfigSettingOrDefault(NumberOption.DECIMALS, 0) == 0) {
            attributes.put(NumberAttribute.STATE, NumberState.ON);
            if (mappingData.mappedItem().isNumberItem()) {
                attributes.put(NumberAttribute.VALUE,
                        mappingData.mappedItem().getStateAs(DecimalType.class).intValue());
            } else if (mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()) {
                attributes.put(NumberAttribute.VALUE,
                        mappingData.mappedItem().getStateAs(PercentType.class).intValue());
            }
        } else {
            attributes.put(NumberAttribute.STATE, NumberState.ON);
            if (mappingData.mappedItem().isNumberItem()) {
                attributes.put(NumberAttribute.VALUE,
                        mappingData.mappedItem().getStateAs(DecimalType.class).floatValue());
            } else if (mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()) {
                attributes.put(NumberAttribute.VALUE,
                        mappingData.mappedItem().getStateAs(PercentType.class).intValue());
            }
        }
        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesRemote(MappingData mappingData) {
        if (mappingData.mappedItem().state().isUnDefTypeState()) {
            return new HashMap<EntityAttributes, Object>(Map.of(RemoteAttribute.STATE, RemoteState.UNKNOWN));
        }

        return new HashMap<EntityAttributes, Object>(
                Map.of(RemoteAttribute.STATE, mappingData.mappedEntity().getState()));
    }

    private static final HashMap<EntityAttributes, Object> getAttributesSelect(MappingData mappingData) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(SelectAttribute.STATE, SelectState.ON);
        attributes.put(SelectAttribute.CURRENT_OPTION, mappingData.mappedItem().state().textValue());
        attributes.put(SelectAttribute.OPTIONS, ((Select) mappingData.mappedEntity().getEntity()).getOptionsSelected());
        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesSensor(MappingData mappingData) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        // only state supported is ON
        attributes.put(SensorAttribute.STATE, SensorState.ON);
        final ItemState itemState = mappingData.mappedItem().state();
        final String unit = MetadataFunctions.getMetadataUnit(mappingData.getId());

        final State state = mappingData.mappedItem().getState();

        if (itemState.isQuantityTypeState()) {
            attributes.put(SensorAttribute.VALUE,
                    Optional.ofNullable(state.as(QuantityType.class)).orElseGet(() -> QuantityType.ZERO).floatValue());
            Optional<Unit<?>> stateUnit = Optional.ofNullable(itemState.getUnit());
            if (!unit.isEmpty()) {
                attributes.put(SensorAttribute.UNIT, unit);
            } else if (stateUnit.isPresent() && !stateUnit.get().getSymbol().isEmpty()) {
                attributes.put(SensorAttribute.UNIT, stateUnit.get().getSymbol());
            }
        } else if (mappingData.mappedItem().state().isDecimalTypeState()) {
            // attributes.put(SensorAttribute.VALUE,
            // Optional.ofNullable(state.as(DecimalType.class)).orElseGet(() -> DecimalType.ZERO).floatValue());
            attributes.put(SensorAttribute.VALUE, mappingData.mappedItem().state().textValue());
            if (!unit.isEmpty()) {
                attributes.put(SensorAttribute.UNIT, unit);
            }
        } else {
            attributes.put(SensorAttribute.VALUE, mappingData.mappedItem().state().textValue());
        }
        return attributes;
    }

    private static final HashMap<EntityAttributes, Object> getAttributesSwitch(MappingData mappingData) {
        if (mappingData.mappedItem().state().isUnDefTypeState()) {
            return new HashMap<EntityAttributes, Object>(Map.of(SwitchAttribute.STATE, SwitchState.UNKNOWN));
        }

        return new HashMap<EntityAttributes, Object>(
                Map.of(SwitchAttribute.STATE, mappingData.mappedEntity().getState()));
    }

    private static final HashMap<EntityAttributes, Object> getAttributesSwitchAdvanced(MappingData mappingData) {
        return new HashMap<EntityAttributes, Object>(
                Map.of(SwitchAttribute.STATE, mappingData.mappedEntity().getState()));
    }

    private static final HashMap<EntityAttributes, Object> getAttributesVoiceAssistant(MappingData mappingData) {
        return new HashMap<EntityAttributes, Object>(Map.of(SwitchAttribute.STATE, MappingState.getState(mappingData)));
    }

    private static final HashMap<EntityAttributes, Object> getAttributesWebview(MappingData mappingData) {
        return new HashMap<EntityAttributes, Object>(
                Map.of(EntityAttributes.STATE, mappingData.mappedEntity().getState()));
    }
}
