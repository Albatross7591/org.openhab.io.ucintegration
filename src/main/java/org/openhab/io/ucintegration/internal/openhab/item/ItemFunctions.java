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
package org.openhab.io.ucintegration.internal.openhab.item;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.config.core.Configuration;
import org.openhab.core.items.GenericItem;
import org.openhab.core.items.GroupFunction;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.items.ItemRegistry;
import org.openhab.core.items.Metadata;
import org.openhab.core.thing.Channel;
import org.openhab.core.thing.Thing;
import org.openhab.core.thing.link.ItemChannelLink;
import org.openhab.core.thing.link.ItemChannelLinkRegistry;
import org.openhab.core.thing.type.ChannelTypeUID;
import org.openhab.core.transform.TransformationHelper;
import org.openhab.core.transform.TransformationRegistry;
import org.openhab.core.transform.TransformationService;
import org.openhab.core.types.CommandDescription;
import org.openhab.core.types.CommandOption;
import org.openhab.core.types.StateDescription;
import org.openhab.core.types.StateOption;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.mapping.MappingRegistry;
import org.openhab.io.ucintegration.internal.mapping.Mappings;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataParameterNames;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.osgi.service.component.annotations.Reference;

/**
 * class to handle interaction with openHAB itemregistry
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ItemFunctions {
    private static final String CHANNEL_CONFIG_PROFILE = "profile";
    private static final String CHANNEL_CONFIG_FUNCTION = "function";
    private static final String CHANNEL_CONFIG_TRANSFORM_MAP = "transform:MAP";

    @Reference
    private static final ItemRegistry ITEMS = UcIntegrationServiceContext.getItemRegistry();
    @Reference
    private static final ItemChannelLinkRegistry CHANNELS = UcIntegrationServiceContext.getItemChannelLinkRegistry();

    @Reference
    private static final TransformationRegistry TRANSFORMATIONS = UcIntegrationServiceContext
            .getTransformationRegistry();

    public static Item addItem(GenericItem item, String label) {
        item.setLabel(label);
        return ITEMS.add(item);
    }

    public static Item addItem(GenericItem item, String label, Collection<String> tags) {
        item.addTags(tags);
        return addItem(item, label);
    }

    public static Item addItem(GenericItem item, String label, String parentItem) {
        item.addGroupName(parentItem);
        return addItem(item, label);
    }

    public static Item addItem(GenericItem item, String label, String parentItem, Collection<String> tags) {
        item.addTags(tags);
        return addItem(item, label, parentItem);
    }

    public static GroupItem addGroupItem(GroupItem item) {
        return (GroupItem) ITEMS.add(item);
    }

    public static GroupItem addGroupItem(String itemId, String label) {
        return (GroupItem) addItem(new GroupItem(itemId), label);
    }

    public static GroupItem addGroupItem(String itemId, String label, Collection<String> tags) {
        return (GroupItem) addItem(new GroupItem(itemId), label, tags);
    }

    public static GroupItem addGroupItem(String itemId, String label, String parentItem) {
        return (GroupItem) addItem(new GroupItem(itemId), label, parentItem);
    }

    public static GroupItem addGroupItem(String itemId, String label, String parentItem, Collection<String> tags) {
        return (GroupItem) addItem(new GroupItem(itemId), label, parentItem, tags);
    }

    public static GroupItem addGroupItem(String itemId, String label, String parentItem, Collection<String> tags,
            Item baseItem, GroupFunction function) {
        return (GroupItem) addItem(new GroupItem(itemId, baseItem, function), label, parentItem, tags);
    }

    public static void deleteItemById(String itemId) {
        ITEMS.remove(itemId);
    }

    public static void deleteItemByName(String itemId) {
        deleteItemByName(itemId, false);
    }

    public static void deleteItemByName(String itemId, boolean recursive) {
        ITEMS.remove(itemId, recursive);
    }

    @Nullable
    public static Item getItemById(String itemId) {
        return ITEMS.get(itemId);
    }

    public static String getItemName(String itemId) {
        return getItemName(Optional.ofNullable(ITEMS.get(itemId)));
    }

    public static String getItemName(Optional<Item> item) {
        return item.isPresent() ? getItemName(item.get()) : "";
    }

    public static String getItemName(Item item) {
        return Objects.requireNonNullElse(item.getLabel(), item.getName());
    }

    public static String getItemDetails(String itemId) {
        return getItemDetails(Optional.ofNullable(ITEMS.get(itemId)));
    }

    public static String getItemDetails(Optional<Item> item) {
        return item.isPresent() ? getItemDetails(item.get()) : "";
    }

    public static String getItemDetails(Item item) {
        final StringJoiner stringJoiner = new StringJoiner(", ");
        stringJoiner.add("type: " + item.getType());

        if (Utils.isReadOnly(item)) {
            stringJoiner.add("item is Readonly");
        }

        final Optional<StateDescription> stateDescription = Optional.ofNullable(item.getStateDescription());
        if (stateDescription.isPresent() && !stateDescription.get().getOptions().isEmpty()) {

            Optional.ofNullable(stateDescription.get().getMinimum())
                    .ifPresent(min -> stringJoiner.add("minimum: " + min.toString()));
            Optional.ofNullable(stateDescription.get().getMaximum())
                    .ifPresent(max -> stringJoiner.add("maximum: " + max.toString()));
            Optional.ofNullable(stateDescription.get().getMinimum())
                    .ifPresent(step -> stringJoiner.add("step: " + step.toString()));

            stringJoiner.add("states: " + getItemStates(item).entrySet().stream().map(Entry::getValue).sorted()
                    .collect(Collectors.joining(", ")));
        }
        return stringJoiner.toString();
    }

    public static Map<String, String> getItemCommands(@Nullable Item item) {
        if (Objects.isNull(item)) {
            return new HashMap<>();
        }
        item = Objects.requireNonNull(item);
        final CommandDescription commandDescription = item.getCommandDescription();
        if (Objects.isNull(commandDescription) || commandDescription.getCommandOptions().isEmpty()) {
            return new HashMap<>();
        }
        HashMap<String, String> result = new HashMap<>();
        Set<ItemChannelLink> channelLinks = CHANNELS.getLinks(item.getName());
        if (channelLinks.isEmpty()) {
            Set<String> elements = new HashSet<>();
            final List<CommandOption> duplicates = commandDescription.getCommandOptions().stream()
                    .filter(s -> !elements.add(Objects.requireNonNullElse(s.getLabel(), s.getCommand())))
                    .collect(Collectors.toList());
            result.putAll(commandDescription.getCommandOptions().stream().filter(s -> !duplicates.contains(s))
                    .collect(Collectors.toMap(s -> s.getCommand(),
                            s -> Objects.requireNonNullElse(s.getLabel(), s.getCommand()))));

            for (CommandOption option : duplicates) {
                Integer counter = 1;
                final String state = Objects.requireNonNullElse(option.getLabel(), option.getCommand());
                while (result.containsKey(String.format("%s (%s)", state, counter))) {
                    counter += 1;
                }
                result.put(String.format("%s (%s)", state, counter), state);
            }
        } else {
            for (ItemChannelLink itemChannelLink : channelLinks) {

                Configuration channelConfig = itemChannelLink.getConfiguration();
                Optional<Object> configProfile = Optional.ofNullable(channelConfig.get(CHANNEL_CONFIG_PROFILE));
                Optional<Object> configFunction = Optional.ofNullable(channelConfig.get(CHANNEL_CONFIG_FUNCTION));
                if (configProfile.isPresent() && configProfile.get().equals(CHANNEL_CONFIG_TRANSFORM_MAP)
                        && configFunction.isPresent()) {
                    final String service = configProfile.get().toString().split(":")[1];
                    final String function = configFunction.get().toString();
                    TransformationService transformation = TransformationHelper.getTransformationService(service);
                    for (CommandOption commandOption : commandDescription.getCommandOptions()) {
                        String stateKey = Objects.requireNonNullElse(commandOption.getLabel(),
                                commandOption.getCommand());
                        if (Objects.nonNull(transformation)) {
                            try {
                                String stateValue = TransformationHelper.transform(transformation, function, "%s",
                                        stateKey);
                                if (Objects.isNull(stateValue) || stateValue.isEmpty()) {
                                    result.put(stateKey, stateKey);
                                } else {
                                    result.put(stateKey, stateValue);
                                }
                            } catch (Exception ignore) {
                                // ignore not mapped values
                            }
                        } else {
                            result.put(stateKey, stateKey);
                        }
                    }
                } else {
                    Set<String> elements = new HashSet<>();
                    final List<CommandOption> duplicates = commandDescription.getCommandOptions().stream()
                            .filter(s -> !elements.add(Objects.requireNonNullElse(s.getLabel(), s.getCommand())))
                            .collect(Collectors.toList());
                    result.putAll(commandDescription.getCommandOptions().stream().filter(s -> !duplicates.contains(s))
                            .collect(Collectors.toMap(s -> s.getCommand(),
                                    s -> Objects.requireNonNullElse(s.getLabel(), s.getCommand()))));

                    for (CommandOption option : duplicates) {
                        Integer counter = 1;
                        final String state = Objects.requireNonNullElse(option.getLabel(), option.getCommand());
                        while (result.containsKey(String.format("%s (%s)", state, counter))) {
                            counter += 1;
                        }
                        result.put(String.format("%s (%s)", state, counter), state);
                    }
                }
            }
        }
        return result;
    }

    public static Map<String, String> getItemStates(@Nullable Item item) {
        if (Objects.isNull(item)) {
            return new HashMap<>();
        }
        item = Objects.requireNonNull(item);
        final StateDescription stateDescription = item.getStateDescription();
        if (Objects.isNull(stateDescription) || stateDescription.getOptions().isEmpty()) {
            return new HashMap<>();
        }
        HashMap<String, String> result = new HashMap<>();
        Set<ItemChannelLink> channelLinks = CHANNELS.getLinks(item.getName());
        if (channelLinks.isEmpty()) {
            Set<String> elements = new HashSet<>();
            final List<StateOption> duplicates = stateDescription.getOptions().stream()
                    .filter(s -> !elements.add(Objects.requireNonNullElse(s.getLabel(), s.getValue())))
                    .collect(Collectors.toList());
            result.putAll(stateDescription.getOptions().stream().filter(s -> !duplicates.contains(s)).collect(
                    Collectors.toMap(s -> s.getValue(), s -> Objects.requireNonNullElse(s.getLabel(), s.getValue()))));

            for (StateOption option : duplicates) {
                Integer counter = 1;
                final String state = Objects.requireNonNullElse(option.getLabel(), option.getValue());
                while (result.containsKey(String.format("%s (%s)", state, counter))) {
                    counter += 1;
                }
                result.put(String.format("%s (%s)", state, counter), state);
            }
        } else {
            for (ItemChannelLink itemChannelLink : channelLinks) {

                Configuration channelConfig = itemChannelLink.getConfiguration();
                Optional<Object> configProfile = Optional.ofNullable(channelConfig.get(CHANNEL_CONFIG_PROFILE));
                Optional<Object> configFunction = Optional.ofNullable(channelConfig.get(CHANNEL_CONFIG_FUNCTION));
                if (configProfile.isPresent() && configProfile.get().equals(CHANNEL_CONFIG_TRANSFORM_MAP)
                        && configFunction.isPresent()) {
                    final String service = configProfile.get().toString().split(":")[1];
                    final String function = configFunction.get().toString();
                    TransformationService transformation = TransformationHelper.getTransformationService(service);
                    for (StateOption stateOption : stateDescription.getOptions()) {
                        String stateKey = Objects.requireNonNullElse(stateOption.getLabel(), stateOption.getValue());
                        if (Objects.nonNull(transformation)) {
                            try {
                                String stateValue = TransformationHelper.transform(transformation, function, "%s",
                                        stateKey);
                                if (Objects.isNull(stateValue) || stateValue.isEmpty()) {
                                    result.put(stateKey, stateKey);
                                } else {
                                    result.put(stateKey, stateValue);
                                }
                            } catch (Exception ignore) {
                                // ignore not mapped values
                            }
                        } else {
                            result.put(stateKey, stateKey);
                        }
                    }
                } else {
                    Set<String> elements = new HashSet<>();
                    final List<StateOption> duplicates = stateDescription.getOptions().stream()
                            .filter(s -> !elements.add(Objects.requireNonNullElse(s.getLabel(), s.getValue())))
                            .collect(Collectors.toList());
                    result.putAll(stateDescription.getOptions().stream().filter(s -> !duplicates.contains(s))
                            .collect(Collectors.toMap(s -> s.getValue(),
                                    s -> Objects.requireNonNullElse(s.getLabel(), s.getValue()))));

                    for (StateOption option : duplicates) {
                        Integer counter = 1;
                        final String state = Objects.requireNonNullElse(option.getLabel(), option.getValue());
                        while (result.containsKey(String.format("%s (%s)", state, counter))) {
                            counter += 1;
                        }
                        result.put(String.format("%s (%s)", state, counter), state);
                    }
                }
            }
        }
        return result;
    }

    public static Collection<Item> getAllItems() {
        return ITEMS.getItems();
    }

    public static List<Item> getMemberItems(Optional<Item> item) {
        return item.isPresent() ? getMemberItems(item.get()) : Collections.emptyList();
    }

    public static List<Item> getMemberItems(Item item) {
        return ITEMS.getItems().stream().filter(i -> i.getGroupNames().contains(item.getName()))
                .collect(Collectors.toList());
    }

    public static List<Item> getParentItems(Optional<Item> item) {
        return item.isPresent() ? getParentItems(item.get()) : Collections.emptyList();
    }

    public static List<Item> getParentItems(Item item) {
        return ITEMS.getItems().stream().filter(i -> item.getGroupNames().contains(i.getName()))
                .collect(Collectors.toList());
    }

    public static Boolean hasItemCommands(@Nullable Item item) {
        if (Objects.isNull(item)) {
            return false;
        }
        item = Objects.requireNonNull(item);
        final CommandDescription commandDescription = item.getCommandDescription();
        if (Objects.isNull(commandDescription) || commandDescription.getCommandOptions().isEmpty()) {
            return false;
        }
        return true;
    }

    public static Boolean hasMemberItems(String itemId) {
        final Item item = ITEMS.get(itemId);
        return Objects.isNull(item) ? false : hasMemberItems(item);
    }

    public static Boolean hasMemberItems(Item item) {
        return (ITEMS.getItems().stream().filter(i -> i.getGroupNames().contains(item.getName())).count() > 0);
    }

    public static Boolean hasMappedParents(String itemId) {
        final Item item = ITEMS.get(itemId);
        return Objects.isNull(item) ? false : hasMappedParents(item);
    }

    public static Boolean hasMappedParents(Item item) {
        return (MappingRegistry.keySet().stream().filter(i -> item.getGroupNames().contains(i)).count() > 0);
    }

    public static List<Item> getModelRootItems() {
        return ITEMS.getItems().stream().filter(i -> i.getGroupNames().isEmpty() && !i.getTags().isEmpty())
                .collect(Collectors.toList());
    }

    public static List<Item> getNotInModelRootItems() {
        return ITEMS.getItems().stream().filter(i -> i.getGroupNames().isEmpty() && i.getTags().isEmpty())
                .collect(Collectors.toList());
    }

    public static Collection<Item> getItemsByPattern(String pattern) {
        return ITEMS.getItems(pattern);
    }

    public static Collection<Item> getItemsByTags(String[] tags) {
        return ITEMS.getItemsByTag(tags);
    }

    public static Collection<Item> getItemsOfType(String type) {
        return ITEMS.getItemsOfType(type);
    }

    public static Collection<Item> getItemsLinkToChannel(String type) {
        return ITEMS.getItemsOfType(type);
    }

    public static EntityType discoverEntityType(String itemId) {
        try {
            return discoverEntityType(ITEMS.getItem(itemId));
        } catch (Exception e) {
            return EntityType.OTHER;
        }
    }

    public static EntityType discoverEntityType(Item item) {
        EntityType result = EntityType.OTHER;

        if (item.getClass().equals(GroupItem.class)) {
            return discoverEntityType((GroupItem) item);
        }

        HashSet<ChannelTypeUID> channelTypes = new HashSet<ChannelTypeUID>();

        final Set<ItemChannelLink> links = CHANNELS.getLinks(item.getName());
        final Set<Thing> boundThings = CHANNELS.getBoundThings(item.getName());
        for (Thing thing : boundThings) {
            for (ItemChannelLink itemChannelLink : links) {
                @Nullable
                Channel channel = thing.getChannel(itemChannelLink.getLinkedUID());

                if (Objects.nonNull(channel)) {
                    ChannelTypeUID channelTypeUID = channel.getChannelTypeUID();
                    if (Objects.nonNull(channelTypeUID)) {
                        channelTypes.add(channelTypeUID);
                    }
                }
            }
        }

        for (ChannelTypeUID channelType : channelTypes) {
            if (ChannelTypesUid.BUTTON.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.BUTTON);
            }
            if (ChannelTypesUid.CLIMATE.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.CLIMATE);
            }
            if (ChannelTypesUid.COVER.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.COVER);
            }
            if (ChannelTypesUid.IR_EMITTER.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.IR_EMITTER);
            }
            if (ChannelTypesUid.LIGHT.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.LIGHT);
            }
            if (ChannelTypesUid.MEDIAPLAYER.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.MEDIA_PLAYER);
            }
            if (ChannelTypesUid.NUMBER.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.NUMBER);
            }
            if (ChannelTypesUid.REMOTE.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.REMOTE);
            }
            if (ChannelTypesUid.SENSOR.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.SENSOR);
            }
            if (ChannelTypesUid.SWITCH.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.SWITCH);
            }
            if (ChannelTypesUid.VOICE_ASSISTANT.contains(channelType.getAsString())) {
                result = getPreferredEntityType(result, EntityType.VOICE_ASSISTANT);
            }
        }

        for (String tag : item.getTags()) {
            if (!ItemTags.parse(tag).equals(ItemTags.NONE)) {
                result = getPreferredEntityType(result,
                        Objects.requireNonNull(Mappings.TAG_ENTITYTYPE.get(ItemTags.parse(tag))));
            }
        }
        return result;
    }

    public static EntityType discoverEntityType(GroupItem groupItem) {
        final Metadata groupMetadata = MetadataFunctions.getMetadataItemIntegrationData(groupItem.getName());
        EntityType result = EntityType.OTHER;
        /* only use direct members (not the members of a subgroup) */
        for (Item item : groupItem.getMembers()) {
            final Metadata metadata = MetadataFunctions.getMetadataItemIntegrationData(item.getName());
            if (item.getClass().equals(GroupItem.class)) {
                // only one level deep, don't process GroupItems in a GroupItem
                continue;
            }
            if ((Objects.nonNull(metadata) && metadata.getValue() == MetadataParameterNames.Values.MEMBER)
                    || Objects.nonNull(groupItem.getBaseItem())) {
                // only process members and members from GroupItem with groupfunction
                result = getPreferredEntityType(result, discoverEntityType(item));
            } else if (Objects.isNull(metadata) && Objects.isNull(groupMetadata)) {
                result = getPreferredEntityType(result, discoverEntityType(item));
            }
        }
        return result;
    }

    public static Set<Thing> getLinkedThings(Item item) {
        return CHANNELS.getBoundThings(item.getName());
    }

    private static final EntityType getPreferredEntityType(EntityType existingType, EntityType newType) {
        if (existingType.equals(EntityType.MEDIA_PLAYER) || newType.equals(EntityType.MEDIA_PLAYER)) {
            return EntityType.MEDIA_PLAYER;
        } else if (existingType.equals(EntityType.LIGHT) || newType.equals(EntityType.LIGHT)) {
            return EntityType.LIGHT;
        } else if (existingType.equals(EntityType.SENSOR) || newType.equals(EntityType.SENSOR)) {
            return EntityType.SENSOR;
        } else if (existingType.equals(EntityType.CLIMATE) || newType.equals(EntityType.CLIMATE)) {
            return EntityType.CLIMATE;
        } else if (existingType.equals(EntityType.IR_EMITTER) || newType.equals(EntityType.IR_EMITTER)) {
            return EntityType.IR_EMITTER;
        } else if (existingType.equals(EntityType.BUTTON) || newType.equals(EntityType.BUTTON)) {
            return EntityType.BUTTON;
        } else if (existingType.equals(EntityType.SWITCH) || newType.equals(EntityType.SWITCH)) {
            return EntityType.SWITCH;
        }
        return existingType;
    }
}
