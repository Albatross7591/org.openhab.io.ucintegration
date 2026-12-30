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
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.library.types.OnOffType;
import org.openhab.core.library.types.OpenClosedType;
import org.openhab.core.library.types.PercentType;
import org.openhab.core.library.types.PlayPauseType;
import org.openhab.core.library.types.RewindFastforwardType;
import org.openhab.core.thing.ThingStatus;
import org.openhab.core.types.State;
import org.openhab.core.types.UnDefType;
import org.openhab.io.ucintegration.internal.monitoring.ItemEvents;
import org.openhab.io.ucintegration.internal.openhab.voice.VoiceFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityStates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.button.ButtonState;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateFeature;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateState;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverConfig;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverState;
import org.openhab.io.ucintegration.internal.uc.entity.iremitter.IrEmitterState;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightFeature;
import org.openhab.io.ucintegration.internal.uc.entity.light.LightState;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerFeature;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerState;
import org.openhab.io.ucintegration.internal.uc.entity.number.NumberState;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteState;
import org.openhab.io.ucintegration.internal.uc.entity.select.SelectState;
import org.openhab.io.ucintegration.internal.uc.entity.sensor.SensorState;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchState;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistantState;
import org.openhab.io.ucintegration.internal.uc.entity.webview.WebviewState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class maps openHAB item state to an UC Entity state to Entity attributes (used in {@link MappingData},
 * {@link ItemEvents} and {@link EntityCommands})
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MappingState {
    private static final Logger LOGGER = LoggerFactory.getLogger(MappingState.class);

    public static EntityStates getState(String entityId) {
        return getState(MappingRegistry.getEntity(entityId));
    }

    public static EntityStates getState(@Nullable Entity entity) {
        if (Objects.isNull(entity)) {
            LOGGER.trace("Enity state is unvailable, entity is null");
            return EntityStates.UNAVAILABLE;
        }
        return getState(new MappingData(Objects.requireNonNull(entity)));
    }

    public static EntityStates getState(MappingData mappingData) {
        if (mappingData.mappedMetadata().isGroup()) {
            return getStateGroup(mappingData);
        }
        if (mappingData.mappedMetadata().isMember()) {
            return EntityStates.UNAVAILABLE; // no states for members (only group)
        }
        if (mappingData.getThingStatus() == ThingStatus.OFFLINE) {
            return EntityStates.UNAVAILABLE;
        }
        switch (mappingData.mappedEntity().getEntity().entityType) {
            case EntityType.BUTTON:
                return getStateButton(mappingData);
            case EntityType.CLIMATE:
                return getStateClimate(mappingData);
            case EntityType.COVER:
                return getStateCover(mappingData);
            case EntityType.IR_EMITTER:
                return getStateIrEmitter(mappingData);
            case EntityType.LIGHT:
                return getStateLight(mappingData);
            case EntityType.MEDIA_PLAYER:
                return getStateMediaplayer(mappingData);
            case EntityType.NUMBER:
                return getStateNumber(mappingData);
            case EntityType.REMOTE:
                return getStateRemote(mappingData);
            case EntityType.SELECT:
                return getStateSelect(mappingData);
            case EntityType.SENSOR:
                return getStateSensor(mappingData);
            case EntityType.SWITCH:
                return getStateSwitch(mappingData);
            case EntityType.VOICE_ASSISTANT:
                return getStateVoiceAssistant(mappingData);
            case EntityType.WEBVIEW:
                return getStateWebview(mappingData);
            case EntityType.EMPTY:
                return EntityStates.UNAVAILABLE;
            default:
                return EntityStates.UNKNOWN;
        }
    }

    private static final EntityStates getStateGroup(MappingData groupMappingData) {
        switch (groupMappingData.mappedEntity().getEntity().entityType) {
            case EntityType.BUTTON:
                return getStateButton(groupMappingData);
            case EntityType.CLIMATE:
                return getStateClimateAdvanced(groupMappingData);
            case EntityType.COVER:
                return getStateCoverAdvanced(groupMappingData);
            case EntityType.IR_EMITTER:
                return getStateIrEmitter(groupMappingData);
            case EntityType.LIGHT:
                return getStateLightAdvanced(groupMappingData);
            case EntityType.MEDIA_PLAYER:
                return getStateMediaplayerAdvanced(groupMappingData);
            case EntityType.NUMBER:
                return getStateNumber(groupMappingData);
            case EntityType.REMOTE:
                return getStateRemoteAdvanced(groupMappingData);
            case EntityType.SELECT:
                return getStateSelect(groupMappingData);
            case EntityType.SENSOR:
                return getStateSensor(groupMappingData);
            case EntityType.SWITCH:
                return getStateSwitchAdvanced(groupMappingData);
            case EntityType.VOICE_ASSISTANT:
                return getStateVoiceAssistant(groupMappingData);
            case EntityType.WEBVIEW:
                return getStateWebview(groupMappingData);
            case EntityType.EMPTY:
                return EntityStates.UNAVAILABLE;
            default:
                return EntityStates.UNKNOWN;
        }
    }

    private static final EntityStates getStateButton(MappingData mappingData) {
        // only supports AVAILABLE
        return ButtonState.AVAILABLE;
    }

    private static final EntityStates getStateClimate(MappingData mappingData) {
        EntityStates entityState = mappingData.mappedEntity().getEntityState();
        final Optional<OnOffType> itemState = Optional
                .ofNullable(mappingData.mappedItem().getItem().getStateAs(OnOffType.class));

        if ((mappingData.mappedItem().isDimmerItem() || mappingData.mappedItem().isNumberItem())
                && mappingData.mappedMetadata().hasFeature(ClimateFeature.TARGET_TEMPERATURE)) {
            entityState = ClimateState.AUTO;
        } else if (mappingData.mappedItem().isSwitchItem()) {
            if (itemState.isEmpty()) {
                entityState = ClimateState.AUTO;
            } else if (itemState.get().equals(OnOffType.OFF)) {
                entityState = ClimateState.OFF;
            } else {
                entityState = ClimateState.HEAT_COOL;
            }
        } else if (mappingData.mappedItem().isStringItem()) {
            entityState = EntityStates.parse(mappingData.mappedItem().getItem().getState().toString());
        }

        return entityState;
    }

    private static final EntityStates getStateClimateAdvanced(MappingData groupMappingData) {
        // steps find state:
        // 1 off
        // 2 other state
        // 3 unknown
        EntityStates groupState = groupMappingData.mappedEntity().getEntityState();

        for (MappingData memberMappingData : groupMappingData.getMappingDataMembers()) {
            final Optional<OnOffType> itemState = Optional
                    .ofNullable(memberMappingData.mappedItem().getStateAs(OnOffType.class));
            if (memberMappingData.mappedMetadata().hasFeature(ClimateFeature.ON_OFF)
                    && memberMappingData.mappedItem().state().isOnOffTypeState() && itemState.isPresent()
                    && itemState.get().equals(OnOffType.OFF)) {
                return ClimateState.OFF;
            }
            if (groupState.equals(ClimateState.UNKNOWN)
                    && (itemState.isEmpty() || itemState.get().equals(OnOffType.OFF))) {
                groupState = EntityStates.parse(memberMappingData.mappedItem().getItem().getState().toString());
            }
        }
        return groupState;
    }

    private static final EntityStates getStateCover(MappingData mappingData) {
        /*
         * Possible states:
         * CoverState.OPENING, CoverState.OPEN,
         * CoverState.CLOSING, CoverState.CLOSED,
         * CoverState.UNKNOWN
         */
        EntityStates entityState = mappingData.mappedEntity().getEntityState();
        final CoverConfig config = new CoverConfig(mappingData);

        if (mappingData.mappedItem().getState().equals(UnDefType.UNDEF)
                || mappingData.mappedItem().getState().equals(UnDefType.NULL)) {
            return CoverState.UNKNOWN;
        }
        Float position = 0f;
        if (mappingData.mappedItem().isStringItem()) {
            final String itemState = mappingData.mappedItem().getState().toString();
            if ((itemState.equals(OpenClosedType.OPEN.toString()) && !config.invert)
                    || (itemState.equals(OpenClosedType.CLOSED.toString()) && config.invert)) {
                return CoverState.OPEN;
            } else if ((itemState.equals(OpenClosedType.OPEN.toString()) && config.invert)
                    || (itemState.equals(OpenClosedType.CLOSED.toString()) && !config.invert)) {
                return CoverState.CLOSED;
            }
        } else if (mappingData.mappedItem().isRollershutterItem()) {
            OpenClosedType openCloseState = mappingData.mappedItem().getItem().getStateAs(OpenClosedType.class);
            if (Objects.isNull(openCloseState)) {
                entityState = CoverState.UNKNOWN;
            } else if ((openCloseState.equals(OpenClosedType.OPEN) && !config.invert)
                    || (openCloseState.equals(OpenClosedType.CLOSED) && config.invert)) {
                return CoverState.OPEN;
            } else if ((openCloseState.equals(OpenClosedType.CLOSED) && !config.invert)
                    || (openCloseState.equals(OpenClosedType.OPEN) && config.invert)) {
                return CoverState.CLOSED;
            }
            position = Optional.ofNullable(mappingData.mappedItem().getItem().getStateAs(PercentType.class))
                    .orElse(PercentType.ZERO).floatValue();
        } else if (mappingData.mappedItem().isSwitchItem() || mappingData.mappedItem().isDimmerItem()) {
            if ((mappingData.mappedItem().getState().equals(OnOffType.ON) && !config.invert)
                    || (mappingData.mappedItem().getState().equals(OnOffType.OFF) && config.invert)) {
                return CoverState.OPEN;
            } else if ((mappingData.mappedItem().getState().equals(OnOffType.ON) && config.invert)
                    || (mappingData.mappedItem().getState().equals(OnOffType.OFF) && !config.invert)) {
                return CoverState.CLOSED;
            }
        }

        if (mappingData.mappedItem().isNumberItem()) {
            position = mappingData.mappedItem().state().floatValue();
        } else if (mappingData.mappedItem().isDimmerItem()) {
            final Optional<PercentType> statePerc = Optional
                    .ofNullable(mappingData.mappedItem().getItem().getStateAs(PercentType.class));
            if (statePerc.isPresent()) {
                position = statePerc.get().floatValue();
                if (entityState.equals(CoverState.UNAVAILABLE)) {
                    entityState = CoverState.UNKNOWN;
                }
            }
        }

        if (mappingData.mappedItem().isNumberItem() || entityState.equals(CoverState.UNKNOWN)) {
            if (config.openValue < config.closeValue) {
                if (position <= (config.openValue.floatValue() + config.tresholdValue.floatValue()) && !config.invert) {
                    entityState = CoverState.OPEN;
                } else if (position >= (config.closeValue.floatValue() - config.tresholdValue.floatValue())
                        && !config.invert) {
                    entityState = CoverState.CLOSED;
                } else if (position <= (config.openValue.floatValue() + config.tresholdValue.floatValue())
                        && config.invert) {
                    entityState = CoverState.CLOSED;
                } else if (position >= (config.closeValue.floatValue() - config.tresholdValue.floatValue())
                        && config.invert) {
                    entityState = CoverState.OPEN;
                } else if (position > config.openValue.floatValue() && position < config.closeValue.floatValue()) {
                    // if position is between open and close (report state as open)
                    entityState = CoverState.OPEN;
                }
            } else if (config.openValue > config.closeValue) {
                if (position >= (config.openValue.floatValue() - config.tresholdValue.floatValue()) && !config.invert) {
                    entityState = CoverState.OPEN;
                } else if (position <= (config.closeValue.floatValue() + config.tresholdValue.floatValue())
                        && !config.invert) {
                    entityState = CoverState.CLOSED;
                } else if (position >= (config.openValue.floatValue() - config.tresholdValue.floatValue())
                        && config.invert) {
                    entityState = CoverState.CLOSED;
                } else if (position <= (config.closeValue.floatValue() + config.tresholdValue.floatValue())
                        && config.invert) {
                    entityState = CoverState.OPEN;
                } else if (position < config.openValue.floatValue() && position > config.closeValue.floatValue()) {
                    // if position is between open and close (report state as open)
                    entityState = CoverState.OPEN;
                }
            }
        }
        return entityState;
    }

    private static final EntityStates getStateCoverAdvanced(MappingData groupMappingData) {
        EntityStates groupState = groupMappingData.mappedEntity().getEntityState();
        HashSet<EntityStates> entityStates = new HashSet<>();
        for (MappingData memberMappingData : groupMappingData.getMappingDataMembers()) {
            final EntityStates memberState = getStateCover(memberMappingData);
            if (!memberState.equals(CoverState.UNKNOWN)) {
                entityStates.add(memberState);
            }
        }
        // if 1 valid state found else return unknown
        if (entityStates.size() == 1) {
            groupState = entityStates.stream().findFirst().get();
        }
        return groupState;
    }

    private static final EntityStates getStateIrEmitter(MappingData mappingData) {
        // only supports ON
        return IrEmitterState.ON;
    }

    private static final EntityStates getStateLight(MappingData mappingData) {
        EntityStates entityState = mappingData.mappedEntity().getEntityState();

        if ((mappingData.mappedItem().isColorItem() || mappingData.mappedItem().isDimmerItem()
                || mappingData.mappedItem().isSwitchItem())
                && (mappingData.mappedMetadata().hasFeature(LightFeature.ON_OFF)
                        || mappingData.mappedMetadata().hasFeature(LightFeature.TOGGLE))) {
            final OnOffType onOffState = mappingData.mappedItem().getStateAs(OnOffType.class);
            if (Objects.nonNull(onOffState) && onOffState.equals(OnOffType.ON)) {
                entityState = LightState.ON;
            } else if (Objects.nonNull(onOffState) && onOffState.equals(OnOffType.OFF)) {
                entityState = LightState.OFF;
            }
        }

        return entityState;
    }

    private static final EntityStates getStateLightAdvanced(MappingData groupMappingData) {
        EntityStates groupState = groupMappingData.mappedEntity().getEntityState();

        for (MappingData memberMappingData : groupMappingData.getMappingDataMembers()) {
            final EntityStates memberState = getStateLight(memberMappingData);
            if (memberState.equals(LightState.ON)) {
                // one light on report on
                return LightState.ON;
            } else if (memberState.equals(LightState.OFF)) {
                groupState = LightState.OFF;
            }
        }
        return groupState;
    }

    private static final EntityStates getStateMediaplayer(MappingData mappingData) {
        EntityStates entityState = mappingData.mappedEntity().getEntityState();
        final State itemState = mappingData.mappedItem().getState();
        if (itemState.equals(UnDefType.NULL)) {
            return MediaplayerState.UNKNOWN;
        }

        if (mappingData.mappedItem().isPlayerItem()) {
            if (itemState.equals(PlayPauseType.PLAY)) {
                return MediaplayerState.PLAYING;
            } else if (itemState.equals(PlayPauseType.PAUSE)) {
                return MediaplayerState.PAUSED;
            } else if (itemState.equals(RewindFastforwardType.FASTFORWARD)
                    || itemState.equals(RewindFastforwardType.REWIND)) {
                return MediaplayerState.PLAYING;
            } else {
                return MediaplayerState.OFF;
            }
        }

        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.ON_OFF)
                || mappingData.mappedMetadata().hasFeature(MediaplayerFeature.TOGGLE)) {
            if (itemState.equals(OnOffType.ON)) {
                return MediaplayerState.ON;
            }
            if (itemState.equals(OnOffType.OFF)) {
                return MediaplayerState.OFF;
            }
        }
        return entityState;
    }

    private static final EntityStates getStateMediaplayerAdvanced(MappingData groupMappingData) {
        // return steps find state:
        // playing - off - paused - on - unknown
        EntityStates groupState = groupMappingData.mappedEntity().getEntityState();
        for (MappingData memberMappingData : groupMappingData
                .getMappingDataMembersByFeature(EnumSet.of(EntityFeatures.ON_OFF, EntityFeatures.PLAY_PAUSE))) {
            final EntityStates memberState = getStateMediaplayer(memberMappingData);
            if (memberState.equals(MediaplayerState.PLAYING)) {
                return memberState; // search further for playing state
            } else if (memberState.equals(MediaplayerState.OFF)) {
                groupState = memberState; // search further for playing or paused state
            } else if (memberState.equals(MediaplayerState.PAUSED)) {
                groupState = memberState; // stop search entity state
            } else if (memberState.equals(MediaplayerState.ON) && !groupState.equals(MediaplayerState.PAUSED)) {
                groupState = memberState; // search further for playing or paused state
            }
        }
        return groupState;
    }

    private static final EntityStates getStateNumber(MappingData mappingData) {
        // only supports ON
        if (Objects.isNull(mappingData.mappedItem().getState())) {
            return NumberState.UNAVAILABLE;
        }
        return NumberState.ON;
    }

    private static final EntityStates getStateRemote(MappingData mappingData) {
        if ((mappingData.mappedItem().isSwitchItem() || mappingData.mappedItem().isDimmerItem()
                || mappingData.mappedItem().isColorItem())
                && mappingData.mappedMetadata().hasFeature(EntityFeatures.ON_OFF)
                && mappingData.mappedItem().getState().equals(OnOffType.OFF)) {
            return RemoteState.OFF;
        }
        return RemoteState.ON;
    }

    private static final EntityStates getStateRemoteAdvanced(MappingData groupMappingData) {
        // return only OFF state for remotes, when a ON/OFF feature is defined with state OFF (else return state ON)
        for (MappingData memberMappingData : groupMappingData.getMappingDataMembersByFeature(EntityFeatures.ON_OFF)) {
            if ((memberMappingData.mappedItem().isSwitchItem() || memberMappingData.mappedItem().isDimmerItem()
                    || memberMappingData.mappedItem().isColorItem())
                    && memberMappingData.mappedMetadata().hasFeature(EntityFeatures.ON_OFF)
                    && memberMappingData.mappedItem().getState().equals(OnOffType.OFF)) {
                return RemoteState.OFF;
            }
        }
        return RemoteState.ON;
    }

    private static final EntityStates getStateSelect(MappingData mappingData) {
        // only supports ON
        return SelectState.ON;
    }

    private static final EntityStates getStateSensor(MappingData mappingData) {
        // only supports ON
        return SensorState.ON;
    }

    private static final EntityStates getStateSwitch(MappingData mappingData) {
        EntityStates entityState = mappingData.mappedEntity().getEntityState();
        if (mappingData.mappedItem().state().isUnDefTypeState()) {
            return SwitchState.UNKNOWN;
        }
        if (mappingData.mappedItem().isSwitchItem()) {
            if (mappingData.mappedItem().getState().equals(OnOffType.OFF)) {
                return SwitchState.OFF;
            } else if (mappingData.mappedItem().getState().equals(OnOffType.ON)) {
                return SwitchState.ON;
            }
        } else if (mappingData.mappedItem().isContactItem()) {
            if (mappingData.mappedItem().getState().equals(OpenClosedType.OPEN)) {
                return SwitchState.OFF;
            } else if (mappingData.mappedItem().getState().equals(OpenClosedType.CLOSED)) {
                return SwitchState.ON;
            }
        } else if (mappingData.mappedItem().isStringItem()) {
            if (OnOffType.from(mappingData.mappedItem().getItem().getState().toString()).equals(OnOffType.ON)) {
                return SwitchState.ON;
            } else {
                return SwitchState.OFF;
            }
        } else if (mappingData.mappedItem().isDimmerItem() || mappingData.mappedItem().isColorItem()
                || mappingData.mappedItem().isRollershutterItem()) {
            final Optional<PercentType> state = Optional
                    .ofNullable(mappingData.mappedItem().getItem().getStateAs(PercentType.class));
            if (state.isPresent() && state.get().equals(PercentType.ZERO)) {
                return SwitchState.OFF;
            } else {
                return SwitchState.ON;
            }
        } else if (mappingData.mappedItem().isPlayerItem()) {
            final Optional<PlayPauseType> state = Optional
                    .ofNullable(mappingData.mappedItem().getItem().getStateAs(PlayPauseType.class));
            if (state.isPresent() && state.get().equals(PlayPauseType.PLAY)) {
                return SwitchState.ON;
            } else {
                return SwitchState.OFF;
            }
        }
        return entityState;
    }

    private static final EntityStates getStateVoiceAssistant(MappingData mappingData) {
        // return ON if one or more STT is installed, else return UNAVAILABLE
        if (VoiceFunctions.hasSTTs()) {
            return VoiceAssistantState.ON;
        }
        return VoiceAssistantState.UNAVAILABLE;
    }

    private static final EntityStates getStateWebview(MappingData mappingData) {
        return WebviewState.ON;
    }

    private static final EntityStates getStateSwitchAdvanced(MappingData groupMappingData) {
        // return ON if one or more members have states ON
        EntityStates groupState = groupMappingData.mappedEntity().getEntityState();

        for (MappingData memberMappingData : groupMappingData.getMappingDataMembers()) {
            final EntityStates memberState = getStateSwitch(memberMappingData);
            if (memberState.equals(SwitchState.ON)) {
                return SwitchState.ON;
            } else if (groupState.equals(SwitchState.UNKNOWN) && memberState.equals(SwitchState.OFF)) {
                groupState = SwitchState.OFF;
            }
        }
        return groupState;
    }
}
