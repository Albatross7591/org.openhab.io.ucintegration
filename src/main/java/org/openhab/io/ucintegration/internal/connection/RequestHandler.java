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

import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;
import org.openhab.io.ucintegration.internal.setup.SetupPages;
import org.openhab.io.ucintegration.internal.setup.dto.SetupAction.SetupEventType;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.message.dto.AvailableEntitiesFilterData;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommand;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommandBase;
import org.openhab.io.ucintegration.internal.uc.message.dto.EntityCommandVoiceStart;
import org.openhab.io.ucintegration.internal.uc.message.event.AssistantEventEvent;
import org.openhab.io.ucintegration.internal.uc.message.event.DriverSetupChange;
import org.openhab.io.ucintegration.internal.uc.message.event.EntityStateChangeEvent;
import org.openhab.io.ucintegration.internal.uc.message.request.BrowseMediaRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.EntityCommandRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.EntityCommandRequestBase;
import org.openhab.io.ucintegration.internal.uc.message.request.EntityCommandRequestVoiceStart;
import org.openhab.io.ucintegration.internal.uc.message.request.GetAvailableEntitiesRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.GetAvailableEntitiesRequest.AvailableEntitiesFilter;
import org.openhab.io.ucintegration.internal.uc.message.request.GetDeviceStateRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.GetDriverMetadataRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.GetDriverVersionRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.GetEntityStatesRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.RequestBase;
import org.openhab.io.ucintegration.internal.uc.message.request.RequestMessage;
import org.openhab.io.ucintegration.internal.uc.message.request.SearchMediaRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.SetupDriverRequest;
import org.openhab.io.ucintegration.internal.uc.message.request.SubscribeEventsRequest;
import org.openhab.io.ucintegration.internal.uc.message.response.AvailableEntitiesResponse;
import org.openhab.io.ucintegration.internal.uc.message.response.BrowseMediaResponse;
import org.openhab.io.ucintegration.internal.uc.message.response.DeviceStateResponse;
import org.openhab.io.ucintegration.internal.uc.message.response.DriverMetadataResponse;
import org.openhab.io.ucintegration.internal.uc.message.response.DriverVersionResponse;
import org.openhab.io.ucintegration.internal.uc.message.response.EntityStatesResponse;
import org.openhab.io.ucintegration.internal.uc.message.response.ResultResponse;
import org.openhab.io.ucintegration.internal.uc.message.response.SearchMediaResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class process requests from UC remotes (received in {@link IntegrationSocket})
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RequestHandler {
    private final static Logger LOGGER = LoggerFactory.getLogger(RequestHandler.class);

    public static void processRequestMessage(RemoteHandler remote, String messageJson) {
        final RequestBase request = new RequestBase(messageJson);

        switch (request.msg) {
            case RequestMessage.BROWSE_MEDIA:
                BrowseMediaResponse browseMediaResponse = new BrowseMediaResponse(new BrowseMediaRequest(messageJson));
                remote.sendMessage(browseMediaResponse.toJson());
                break;
            case RequestMessage.SEARCH_MEDIA:
                final SearchMediaResponse searchMediaResponse = new SearchMediaResponse(
                        new SearchMediaRequest(messageJson));
                remote.sendMessage(searchMediaResponse.toJson());
                break;
            case RequestMessage.ENTITY_COMMAND:
                final EntityCommandRequestBase entityCommandRequest = new EntityCommandRequestBase(messageJson);
                final ResultResponse commandResultResponse = new ResultResponse(entityCommandRequest);
                final EntityCommandBase entityCommandBase = entityCommandRequest.msgData;

                if (entityCommandBase.command().equals(EntityCommands.VOICE_START)) {
                    // confirm voice command
                    remote.sendMessage(commandResultResponse.toJson());
                    EntityCommandVoiceStart voiceCommand = new EntityCommandRequestVoiceStart(messageJson).msgData;
                    remote.startVoiceCommand(voiceCommand);
                    // send voice command ready
                    remote.sendMessage(new AssistantEventEvent(voiceCommand).toJson());
                } else {
                    final EntityCommand entityCommand = new EntityCommandRequest(messageJson).msgData;
                    CommandHandler.processEntityCommand(entityCommand);
                    remote.sendMessage(commandResultResponse.toJson());
                }
                break;
            case RequestMessage.GET_AVAILABLE_ENTITIES:
                final GetAvailableEntitiesRequest getAvailableEntitiesRequest = new GetAvailableEntitiesRequest(
                        messageJson);
                final AvailableEntitiesResponse availableEntitiesResponse = new AvailableEntitiesResponse(
                        getAvailableEntitiesRequest);

                final Optional<AvailableEntitiesFilter> data = Optional.ofNullable(getAvailableEntitiesRequest.msgData);
                final Optional<AvailableEntitiesFilterData> filter = data.isPresent()
                        ? Optional.ofNullable(data.get().filter)
                        : Optional.empty();

                if (data.isEmpty() || filter.isEmpty()) {
                    // provide list with entities without (specs) or with (home assistant) attributes ???
                    availableEntitiesResponse.msgData.availableEntities.addAll(MappingRegistry.getEntities());
                    // availableEntitiesResponse.msgData.availableEntities
                    // .addAll(MappingRegistry.getEntitiesWithAttributes());
                } else {
                    final Optional<String> deviceId = Optional.ofNullable(filter.get().deviceId);
                    final Optional<String> entityType = Optional.ofNullable(filter.get().entityType);
                    availableEntitiesResponse.msgData.availableEntities
                            .addAll(MappingRegistry.getEntitiesFiltered(entityType, deviceId));
                }
                remote.sendMessage(availableEntitiesResponse.toJson());

                break;
            case RequestMessage.GET_DRIVER_METADATA:
                final GetDriverMetadataRequest getDriverMetadataRequest = new GetDriverMetadataRequest(messageJson);
                final DriverMetadataResponse driverMetadataResponse = new DriverMetadataResponse(
                        getDriverMetadataRequest, SetupPages.getSetupInfoPage());
                remote.sendMessage(driverMetadataResponse.toJson());
                break;
            case RequestMessage.GET_DEVICE_STATE:
                final DeviceStateResponse deviceStateResponse = new DeviceStateResponse(
                        new GetDeviceStateRequest(messageJson));
                remote.sendMessage(deviceStateResponse.toJson());
                break;
            case RequestMessage.GET_ENTITY_STATES:
                final GetEntityStatesRequest getEntityStatesRequest = new GetEntityStatesRequest(messageJson);
                final EntityStatesResponse entityStatesResponse = new EntityStatesResponse(getEntityStatesRequest,
                        MappingRegistry.getEntityStates(remote.getSubcribeEntityKeys()));
                remote.sendMessage(entityStatesResponse.toJson());
                break;
            case RequestMessage.SUBSCRIBE_EVENTS:
                final SubscribeEventsRequest subscribeEventsRequest = new SubscribeEventsRequest(messageJson);
                final SubscribeEventsRequest.SubscribeEvents subscribeEvents = subscribeEventsRequest.msgData;
                final ResultResponse subscribeResultResponse = new ResultResponse(subscribeEventsRequest);
                remote.setSubcribeEntities(subscribeEvents.entityIds);
                remote.sendMessage(subscribeResultResponse.toJson());

                // for known and mapped item-entities send state update (ignore others)
                for (String entityId : subscribeEvents.entityIds.stream()
                        .filter(s -> MappingRegistry.keySet().contains(s)).toList()) {
                    Optional.ofNullable(MappingRegistry.getMappingData(entityId))
                            .ifPresent(m -> remote.sendMessage(new EntityStateChangeEvent(m.mappedEntity()).toJson()));
                }
                break;
            case RequestMessage.SETUP_DRIVER:
                // Driver setup for integration not required ()
                final SetupDriverRequest setupDriverRequest = new SetupDriverRequest(messageJson);
                // confirm start setup
                final ResultResponse setupDriverResultResponse = new ResultResponse(setupDriverRequest);
                remote.sendMessage(setupDriverResultResponse.toJson());
                // send event start setup
                final DriverSetupChange setupStart = new DriverSetupChange(SetupEventType.START);
                remote.sendMessage(setupStart.toJson());
                // send event stop with ok
                final DriverSetupChange setupStop = new DriverSetupChange(SetupEventType.STOP);
                remote.sendMessage(setupStop.toJson());
                break;
            case RequestMessage.GET_DRIVER_VERSION:
                final DriverVersionResponse driverVersionResponse = new DriverVersionResponse(
                        new GetDriverVersionRequest(messageJson));
                remote.sendMessage(driverVersionResponse.toJson());
                break;
            default:
                LOGGER.warn("Unknown request {} from {}. Details: {}", request.msg, remote.getRemoteAddress(),
                        messageJson);
                break;
        }
    }
}
