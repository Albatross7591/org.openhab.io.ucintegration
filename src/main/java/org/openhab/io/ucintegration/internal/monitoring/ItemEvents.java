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

package org.openhab.io.ucintegration.internal.monitoring;

import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.events.Event;
import org.openhab.core.items.Metadata;
import org.openhab.core.items.events.GroupItemStateChangedEvent;
import org.openhab.core.items.events.ItemCommandEvent;
import org.openhab.core.items.events.ItemRemovedEvent;
import org.openhab.core.items.events.ItemStateChangedEvent;
import org.openhab.core.items.events.ItemUpdatedEvent;
import org.openhab.core.library.types.DateTimeType;
import org.openhab.core.library.types.DecimalType;
import org.openhab.core.library.types.PercentType;
import org.openhab.io.ucintegration.internal.mapping.MappingAttributes;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.mapping.MappingState;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.entity.EntityStates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateCommand;
import org.openhab.io.ucintegration.internal.uc.entity.climate.ClimateState;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverCommand;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverConfig;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverFeature;
import org.openhab.io.ucintegration.internal.uc.entity.cover.CoverState;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerCommand;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerFeature;
import org.openhab.io.ucintegration.internal.uc.entity.mediaplayer.MediaplayerState;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteCommand;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteState;
import org.openhab.io.ucintegration.internal.uc.entity.select.SelectAttribute;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchCommand;
import org.openhab.io.ucintegration.internal.uc.entity.sw1tch.SwitchState;
import org.openhab.io.ucintegration.internal.uc.message.event.EntityStateChangeEvent;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class handles openHAB item events (received in {@link OpenhabEventSubscriber})
 * 
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ItemEvents {
    private static final Logger LOGGER = LoggerFactory.getLogger(ItemEvents.class);
    private static final DateTimeFormatter DTM_FORMATTER = DateTimeFormatter
            .ofPattern("yyyy-MM-dd'T'HH:mm:ss'.'SSSSSSSSS'Z'");

    public static void processItemAddedEvent(Event event) {
        // Not needed: a new item doesnot have UcIntegration metadata (will be added later)
        // ItemAddedEvent itemAddedEvent = (ItemAddedEvent) event;
        // EventsHandler.addMapping(new MappingData(itemAddedEvent.getItem().name));
    }

    public static void processItemRemovedEvent(Event event) {
        final ItemRemovedEvent itemRemovedEvent = (ItemRemovedEvent) event;
        final MappingData mappingData = MappingRegistry.getMappingData(itemRemovedEvent.getItem().name);
        if (Objects.nonNull(mappingData)) {
            LOGGER.trace("UC integration received item removed event: {}", itemRemovedEvent.toString());
            UpdateFunctions.processRemovedEntity(mappingData);
        }
    }

    public static void processItemUpdatedEvent(Event event) {
        final ItemUpdatedEvent itemUpdatedEvent = (ItemUpdatedEvent) event;
        final MappingData mappingData = MappingRegistry.getMappingData(itemUpdatedEvent.getItem().name);
        final MappingData mappingDataOld = MappingRegistry.getMappingData(itemUpdatedEvent.getOldItem().name);
        if (Objects.nonNull(mappingData) || Objects.nonNull(mappingDataOld)) {
            LOGGER.trace("UC integration received item updated event: {}", itemUpdatedEvent.toString());
            UpdateFunctions.processUpdatedItem(itemUpdatedEvent.getOldItem().name, itemUpdatedEvent.getItem().name);
        }
    }

    public static void processItemCommandEvent(Event event) {
        final ItemCommandEvent itemCommandEvent = (ItemCommandEvent) event;
        if (MonitoredItems.isMonitored(itemCommandEvent.getItemName())) {

            LOGGER.trace("UC integration received item command event: {}", itemCommandEvent.toString());

            final EntityCommands command = EntityCommands.parse(itemCommandEvent.getItemCommand().toString());
            final Optional<MappingData> mapping = Optional
                    .ofNullable(MappingRegistry.getMappingData(itemCommandEvent.getItemName()));

            if (!mapping.isPresent()) {
                final Optional<Metadata> memberMetadata = Optional
                        .ofNullable(MetadataFunctions.getMetadataItemIntegrationData(itemCommandEvent.getItemName()));
                if (!memberMetadata.isPresent()) {
                    // no mapping and no metadata present: don't send updates
                    return;
                }
                MappingData memberMappingData = new MappingData(memberMetadata.get());
                for (MappingData parentMappingData : memberMappingData.getMappingDataParents()) {
                    final EntityStateChangeEvent changeEvent = new EntityStateChangeEvent(
                            parentMappingData.mappedEntity().getEntity(), MappingAttributes.getMemberAttributes(
                                    memberMappingData, parentMappingData.mappedEntity().getType()));
                    LOGGER.debug("UC integration broadcast feature change for command event: {} ",
                            changeEvent.toJson());
                    for (RemoteHandler remote : MonitoredItems.getRemotesForItem(parentMappingData.getId())) {
                        remote.sendMessage(changeEvent.toJson());
                    }
                }
            } else if (!command.equals(EntityCommands.NONE) && mapping.isPresent()) {
                MappingData mappingData = mapping.get();
                switch (mappingData.mappedEntity().getEntity().entityType) {
                    case EntityType.BUTTON:
                        // do nothing
                        break;
                    case EntityType.CLIMATE:
                        processCommandEventClimate(mappingData, command);
                        break;
                    case EntityType.COVER:
                        processCommandEventCover(mappingData, command);
                        break;
                    case EntityType.IR_EMITTER:
                        // do nothing
                        break;
                    case EntityType.LIGHT:
                        // do nothing
                        break;
                    case EntityType.MEDIA_PLAYER:
                        processCommandEventMediaplayer(mappingData, command);
                        break;
                    case EntityType.REMOTE:
                        processCommandEventRemote(mappingData, command);
                        break;
                    case EntityType.SENSOR:
                        // do nothing
                        break;
                    case EntityType.SWITCH:
                        processCommandEventSwitch(mappingData, command);
                        break;
                    default:
                        return;
                }
                final HashMap<EntityAttributes, Object> attributes = MappingAttributes.getAttributesEntity(mappingData);
                final EntityStateChangeEvent changeEvent = new EntityStateChangeEvent(
                        mappingData.mappedEntity().getEntity(), attributes);

                LOGGER.debug("UC integration broadcast update for command event: {} ", changeEvent.toJson());

                for (RemoteHandler remote : MonitoredItems.getRemotesForItem(mappingData.getId())) {
                    remote.sendMessage(changeEvent.toJson());
                }

            }
        }
    }

    public static void processItemStatePredictedEvent(Event event) {
        /* Not Used */
        // ItemStatePredictedEvent itemStatePredictedEvent = (ItemStatePredictedEvent) event;
        // if (EventsHMonitoredItemsandler.isMonitored(itemStatePredictedEvent.getItemName())) {
    }

    public static void processItemStateEvent(Event event) {
        /* Not Used */
        // ItemStateEvent itemStateEvent = (ItemStateEvent) event;
        // if (MonitoredItems.isMonitored(itemStateEvent.getItemName())) {
        // }
    }

    public static void processItemStateChangedEvent(Event event) {
        final ItemStateChangedEvent itemStateChangedEvent = (ItemStateChangedEvent) event;
        if (MappingRegistry.isEntityOrFeature(itemStateChangedEvent.getItemName())) {
            LOGGER.trace("UC integration received item state change event: {}", itemStateChangedEvent.toString());

            final MappingData mappingData = Objects.requireNonNullElse(
                    MappingRegistry.getMappingData(itemStateChangedEvent.getItemName()),
                    new MappingData(itemStateChangedEvent.getItemName()));
            if (mappingData.itemIsNotFound()) {
                return;
            }
            // prevent sending updates every second for time position updates (UC remotes keeps track of time),
            // other (bigger) time update will be send
            if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_POSITION)
                    || mappingData.mappedMetadata().hasFeature(MediaplayerFeature.SEEK)) {
                // DateTimeType.class.cast(itemState).getZonedDateTime(ZoneId.systemDefault()).toLocalTime().toSecondOfDay();

                if (mappingData.mappedItem().isDateTimeItem()) {
                    final DateTimeType newState = itemStateChangedEvent.getItemState().as(DateTimeType.class);
                    final DateTimeType oldState = itemStateChangedEvent.getOldItemState().as(DateTimeType.class);
                    if (Objects.nonNull(newState) && Objects.nonNull(oldState)
                            && Duration.between(oldState.getZonedDateTime(ZoneId.systemDefault()),
                                    newState.getZonedDateTime(ZoneId.systemDefault())).toSeconds() == 1) {
                        return;
                    }
                }
                if (mappingData.mappedItem().isStringItem()
                        && Utils.timeStringToDuration(itemStateChangedEvent.getItemState().toFullString())
                                .toSeconds() == Utils
                                        .timeStringToDuration(itemStateChangedEvent.getOldItemState().toFullString())
                                        .toSeconds() + 1) {
                    return;
                }
                if (mappingData.mappedItem().isNumberItem()) {
                    final DecimalType newState = itemStateChangedEvent.getItemState().as(DecimalType.class);
                    final DecimalType oldState = itemStateChangedEvent.getOldItemState().as(DecimalType.class);
                    if (Objects.nonNull(newState) && Objects.nonNull(oldState)) {
                        if (newState.longValue() < 1000 && (newState.intValue() == oldState.intValue() + 1)) {
                            return;
                        } else if (Duration.ofMillis(newState.longValue())
                                .toSeconds() == Duration.ofMillis(oldState.longValue()).toSeconds() + 1) {
                            return;
                        }
                    }
                }
            }
            // cover position changes: start task (to detect stops)
            if (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)
                    || mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION)) {
                mappingData.mappedItem().setTimer();
            }

            if (mappingData.mappedMetadata().isEntity()) {
                mappingData.updateEntityState();
                if (MonitoredItems.isMonitored(itemStateChangedEvent.getItemName())) {
                    processItemStateChangedEventEntity(itemStateChangedEvent, mappingData);
                }
            } else if (mappingData.mappedMetadata().isGroup()) {
                mappingData.updateEntityState();
                if (MonitoredItems.isMonitored(itemStateChangedEvent.getItemName())) {
                    processItemStateChangedEventGroup(itemStateChangedEvent, mappingData);
                }
            } else if (mappingData.mappedMetadata().isMember()) {
                processItemStateChangedEventItem(itemStateChangedEvent, mappingData);
            }
        }
    }

    public static void processGroupItemStateChangedEvent(Event event) {
        final GroupItemStateChangedEvent groupItemStateChangedEvent = (GroupItemStateChangedEvent) event;
        if (MonitoredItems.isMonitored(groupItemStateChangedEvent.getItemName())) {
            LOGGER.trace("UC integration received groupitem state change event: {}",
                    groupItemStateChangedEvent.toString());

            final MappingData mappingData = Objects.requireNonNullElse(
                    MappingRegistry.getMappingData(groupItemStateChangedEvent.getItemName()),
                    new MappingData(groupItemStateChangedEvent.getItemName()));
            if (mappingData.itemIsNotFound()) {
                return;
            }
            mappingData.updateEntityState();
            processItemStateChangedEventEntity(groupItemStateChangedEvent, mappingData);
        }
    }

    private static final void processCommandEventClimate(MappingData mappingData, EntityCommands command) {
        if (command.equals(ClimateCommand.OFF)) {
            processSetState(mappingData, ClimateState.OFF);
        }
        if (command.equals(ClimateCommand.HVAC_MODE)) {
            processSetState(mappingData, ClimateState.AUTO);
        }
    }

    private static final void processCommandEventCover(MappingData mappingData, EntityCommands command) {
        final Boolean invert = Boolean
                .valueOf(mappingData.mappedMetadata().getConfigSettingOrDefault(CoverConfig.INVERT, "false"));
        if (((command.equals(CoverCommand.OPEN) || command.equals(CoverCommand.TILT_DOWN)) && !invert)
                || ((command.equals(CoverCommand.CLOSE) || command.equals(CoverCommand.TILT_UP)) && invert)) {
            processSetState(mappingData, CoverState.OPENING);
        }
        if (((command.equals(CoverCommand.OPEN) || command.equals(CoverCommand.TILT_DOWN)) && invert)
                || ((command.equals(CoverCommand.CLOSE) || command.equals(CoverCommand.TILT_UP)) && !invert)) {
            processSetState(mappingData, CoverState.CLOSING);
        }
        if (command.equals(CoverCommand.STOP) || command.equals(CoverCommand.TILT_STOP)) {
            processSetState(mappingData, MappingState.getState(mappingData));
        }
    }

    private static final void processCommandEventMediaplayer(MappingData mappingData, EntityCommands command) {
        final EntityStates state = mappingData.mappedEntity().getEntityState();
        if (state.equals(MediaplayerState.PLAYING) && command.equals(MediaplayerCommand.PLAY_PAUSE)) {
            processSetState(mappingData, MediaplayerState.PAUSED);
        } else if (state.equals(MediaplayerState.PAUSED) && command.equals(MediaplayerCommand.PLAY_PAUSE)) {
            processSetState(mappingData, MediaplayerState.PLAYING);
        } else if (state.equals(MediaplayerState.PLAYING)
                || state.equals(MediaplayerState.PAUSED) && command.equals(MediaplayerCommand.STOP)) {
            processSetState(mappingData, MediaplayerState.ON);
        } else if (state.equals(MediaplayerState.ON)
                && (command.equals(MediaplayerCommand.OFF) || command.equals(MediaplayerCommand.TOGGLE))) {
            processSetState(mappingData, MediaplayerState.OFF);
        } else if (state.equals(MediaplayerState.OFF)
                && (command.equals(MediaplayerCommand.ON) || command.equals(MediaplayerCommand.TOGGLE))) {
            processSetState(mappingData, MediaplayerState.ON);
        }
    }

    private static final void processCommandEventRemote(MappingData mappingData, EntityCommands command) {
        if (command.equals(RemoteCommand.ON)) {
            processSetState(mappingData, RemoteState.ON);
        }
        if (command.equals(RemoteCommand.OFF)) {
            processSetState(mappingData, RemoteState.OFF);
        }
    }

    private static final void processCommandEventSwitch(MappingData mappingData, EntityCommands command) {
        final EntityStates state = mappingData.mappedEntity().getEntityState();
        if (command.equals(SwitchCommand.ON)
                || (command.equals(SwitchCommand.TOGGLE) && state.equals(SwitchState.OFF))) {
            // one entity ON, complete group is ON
            processSetState(mappingData, SwitchState.ON);
        }
        if (command.equals(SwitchCommand.OFF) || command.equals(SwitchCommand.TOGGLE)) {
            if (mappingData.mappedMetadata().isMember()) {
                // get state for each parent
                for (MappingData parentMappingData : mappingData.getMappingDataParents()) {
                    parentMappingData.updateEntityState();
                }
            } else {
                mappingData.mappedEntity().setState(SwitchState.OFF);
            }
        }
    }

    private static final void processSetState(MappingData mappingData, EntityStates state) {
        if (mappingData.mappedMetadata().isMember()) {
            for (MappingData parentMappingData : mappingData.getMappingDataParents()) {
                parentMappingData.mappedEntity().setState(state);
            }
        } else {
            mappingData.mappedEntity().setState(state);
        }
    }

    public static void processItemStateChangedEventEntity(ItemStateChangedEvent itemStateChangedEvent,
            MappingData mappingData) {
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.putAll(MappingAttributes.getEntityAttributes(mappingData.mappedEntity().getEntity()));
        Optional<ZonedDateTime> lastStateChange = Optional.ofNullable(itemStateChangedEvent.getLastStateChange());
        // for Mediaplayer entity with position feature add event time
        if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_POSITION) && lastStateChange.isPresent()) {
            attributes.put(MediaplayerAttribute.MEDIA_POSITION_UPDATED_AT,
                    DTM_FORMATTER.format(lastStateChange.get().toLocalDateTime()));
        }
        if (mappingData.mappedEntity().getType().equals(EntityType.SELECT)) {
            attributes.put(SelectAttribute.CURRENT_OPTION, itemStateChangedEvent.getItemState().toString());
        }
        final EntityStateChangeEvent changeEvent = new EntityStateChangeEvent(mappingData.mappedEntity().getEntity(),
                attributes);
        LOGGER.debug("UC integration broadcast (entity) change event: {} ", changeEvent.toJson());
        for (RemoteHandler remote : MonitoredItems.getRemotesForItem(itemStateChangedEvent.getItemName())) {
            remote.sendMessage(changeEvent.toJson());
        }
    }

    public static void processItemStateChangedEventGroup(ItemStateChangedEvent itemStateChangedEvent,
            MappingData mappingData) {
        // only state update?
        HashMap<EntityAttributes, Object> attributes = new HashMap<>();
        attributes.put(EntityAttributes.STATE, mappingData.mappedEntity().getState());

        final EntityStateChangeEvent changeEvent = new EntityStateChangeEvent(mappingData.mappedEntity().getEntity(),
                attributes);
        LOGGER.debug("UC integration broadcast (group) change event: {} ", changeEvent.toJson());
        for (RemoteHandler remote : MonitoredItems.getRemotesForItem(itemStateChangedEvent.getItemName())) {
            remote.sendMessage(changeEvent.toJson());
        }
    }

    public static void processItemStateChangedEventItem(ItemStateChangedEvent itemStateChangedEvent,
            MappingData mappingData, Boolean test) {
    }

    public static void processItemStateChangedEventItem(ItemStateChangedEvent itemStateChangedEvent,
            MappingData mappingData) {
        for (MappingData parentMappingData : mappingData.getMappingDataParents()) {
            // update Cover GroupItem state on member item cover position
            if (parentMappingData.mappedMetadata().isCoverEntity()
                    && (mappingData.mappedMetadata().hasFeature(CoverFeature.POSITION)
                            || mappingData.mappedMetadata().hasFeature(CoverFeature.TILT_POSITION))) {
                final CoverConfig config = new CoverConfig(mappingData);

                Byte oldPos = Optional.ofNullable(itemStateChangedEvent.getOldItemState().as(PercentType.class))
                        .orElseGet(() -> PercentType.ZERO).byteValue();
                Byte newPos = Optional.ofNullable(itemStateChangedEvent.getItemState().as(PercentType.class))
                        .orElseGet(() -> PercentType.ZERO).byteValue();

                if ((newPos < config.tresholdValue.byteValue() && !config.invert)
                        || (newPos > (100 - config.tresholdValue.byteValue())) && config.invert) {
                    parentMappingData.mappedEntity().setState(CoverState.CLOSED);
                    mappingData.mappedItem().clearTimer();
                } else if ((newPos < config.tresholdValue.byteValue() && config.invert)
                        || (newPos > (100 - config.tresholdValue.byteValue())) && !config.invert) {
                    parentMappingData.mappedEntity().setState(CoverState.OPEN);
                    mappingData.mappedItem().clearTimer();
                } else if (((oldPos < newPos) && !config.invert) || ((oldPos > newPos) && config.invert)) {
                    parentMappingData.mappedEntity().setState(CoverState.OPENING);
                } else if (((oldPos < newPos) && config.invert) || ((oldPos > newPos) && !config.invert)) {
                    parentMappingData.mappedEntity().setState(CoverState.CLOSING);
                }
            } else {
                parentMappingData.updateEntityState();
            }
            if (MonitoredItems.isMonitored(itemStateChangedEvent.getItemName())) {

                HashMap<EntityAttributes, Object> attributes = new HashMap<>();
                attributes.putAll(
                        MappingAttributes.getMemberAttributes(mappingData, parentMappingData.mappedEntity().getType()));

                // for Mediaplayer entity with position feature add event time
                Optional<ZonedDateTime> lastStateChange = Optional
                        .ofNullable(itemStateChangedEvent.getLastStateChange());
                if (mappingData.mappedMetadata().hasFeature(MediaplayerFeature.MEDIA_POSITION)
                        && lastStateChange.isPresent()) {
                    attributes.put(MediaplayerAttribute.MEDIA_POSITION_UPDATED_AT,
                            DTM_FORMATTER.format(lastStateChange.get().toLocalDateTime()));
                }

                attributes.put(EntityAttributes.STATE, parentMappingData.mappedEntity().getState());
                final EntityStateChangeEvent changeEvent = new EntityStateChangeEvent(
                        parentMappingData.mappedEntity().getEntity(), attributes);

                LOGGER.debug("UC integration broadcast (member) change event: {} ", changeEvent.toJson());

                for (RemoteHandler remote : MonitoredItems.getRemotesForItem(parentMappingData.getId())) {
                    remote.sendMessage(changeEvent.toJson());
                }
            }
        }
    }
}
