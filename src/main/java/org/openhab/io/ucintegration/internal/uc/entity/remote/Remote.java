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
package org.openhab.io.ucintegration.internal.uc.entity.remote;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.ContactItem;
import org.openhab.core.library.items.DateTimeItem;
import org.openhab.core.library.items.DimmerItem;
import org.openhab.core.library.items.NumberItem;
import org.openhab.core.library.items.PlayerItem;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;
import org.openhab.core.types.Command;
import org.openhab.io.ucintegration.internal.json.Exclude;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.mapping.MappingMetadata;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntitySimpleCommand;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * Entity Button (serialize/deserialize json use only)
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Remote extends Entity {
    public @Nullable RemoteOptions options;

    @Exclude
    private HashMap<String, EntitySimpleCommand> simpleCommandDetails = new HashMap<>();

    public Remote() {
        entityType = EntityType.REMOTE;
        features = EnumSet.of(RemoteFeature.SEND_CMD); // always present
    }

    private Remote(Item item, EnumSet<EntityFeatures> defaultFeatures) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
        final MappingMetadata metadata = new MappingMetadata(MetadataFunctions.getMetadataItemIntegrationData(item));
        if (metadata.hasFeatures()) {
            features.addAll(defaultFeatures);
        }
    }

    public Remote(ContactItem item) {
        this((Item) item, EnumSet.noneOf(EntityFeatures.class));
    }

    public Remote(DateTimeItem item) {
        this((Item) item, EnumSet.noneOf(EntityFeatures.class));
    }

    public Remote(DimmerItem item) {
        this((Item) item, EnumSet.noneOf(EntityFeatures.class));
    }

    public Remote(NumberItem item) {
        this((Item) item, EnumSet.noneOf(EntityFeatures.class));
    }

    public Remote(PlayerItem item) {
        this((Item) item, EnumSet.noneOf(EntityFeatures.class));
    }

    public Remote(GroupItem item) {
        this((Item) item, EnumSet.noneOf(EntityFeatures.class));
    }

    public Remote(StringItem item) {
        this((Item) item, EnumSet.noneOf(EntityFeatures.class));
    }

    public Remote(SwitchItem item) {
        this((Item) item, EnumSet.of(RemoteFeature.ON_OFF, RemoteFeature.TOGGLE));
    }

    // @SuppressWarnings("null")
    public void addSimpleCommand(String entityCommand, String itemCommand, MappingBase mapping) {
        if (simpleCommandDetails.containsKey(entityCommand)) {
            return;
        }
        simpleCommandDetails.put(entityCommand, new EntitySimpleCommand(itemCommand, mapping));
        if (Objects.nonNull(options)) {
            options.simpleCommands = simpleCommandDetails.keySet();
        } else {
            options = new RemoteOptions(simpleCommandDetails.keySet());
        }
    }

    public void addSimpleCommand(String entityCommand, Command itemCommand, MappingBase mapping) {
        addSimpleCommand(entityCommand, itemCommand.toString(), mapping);
    }

    @Override
    public @Nullable EntitySimpleCommand getSimpleCommandDetails(String command) {
        return simpleCommandDetails.get(command.toUpperCase());
    }

    @Override
    public @Nullable EntitySimpleCommand getSimpleCommandDetails(EntityCommands command) {
        return getSimpleCommandDetails(command.toString());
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

    @Override
    public Boolean hasSimpleCommand(Command command) {
        return hasSimpleCommand(command.toString());
    }
}
