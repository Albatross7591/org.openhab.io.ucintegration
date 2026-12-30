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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.VOICE_ASSISTANT_TYPE;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.WEBVIEW_TYPE;

import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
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
import org.openhab.core.types.State;
import org.openhab.core.types.StateDescription;
import org.openhab.io.ucintegration.internal.openhab.item.ItemBase;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.openhab.item.ItemState;
import org.openhab.io.ucintegration.internal.openhab.item.ItemTags;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistant;
import org.openhab.io.ucintegration.internal.uc.entity.webview.Webview;
import org.openhab.io.ucintegration.internal.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class contains openHAB item data
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MappingItem {
    private final Logger logger = LoggerFactory.getLogger(MappingItem.class);

    private ItemState itemState;

    private Optional<Item> optionalItem = Optional.empty();
    private @Nullable State oldState;
    private final Integer SCHEDULE_PERIOD = 1000;
    private Timer timer = new Timer();

    private class UpdateState extends TimerTask {
        // if item hasn't changed after period, rerun state update
        // use case: if cover has opening/closing state
        // and is not changing during a period,
        // change state to open/close
        @Override
        public void run() {
            if (optionalItem.isPresent() && optionalItem.get().getState().equals(oldState)) {
                // item is not changed during period
                MappingRegistry.updateEntityState(optionalItem.get());
                timer.cancel();
            }
        };
    }

    public MappingItem(String itemId) {
        optionalItem = Optional.ofNullable(ItemFunctions.getItemById(itemId));
        itemState = new ItemState(optionalItem);
        if (optionalItem.isEmpty()) {
            logger.trace("Item not mapped: item {} is not found", itemId);
        }
    }

    public MappingItem(Entity entity) {
        this(entity.entityId);
    }

    public MappingItem(Item item) {
        optionalItem = Optional.of(item);
        itemState = new ItemState(optionalItem);
    }

    public MappingItem(VoiceAssistant voiceAssistant) {
        optionalItem = Optional.of(new ItemBase(voiceAssistant));
        itemState = new ItemState(optionalItem);
    }

    public MappingItem(Webview webview) {
        optionalItem = Optional.of(new ItemBase(webview));
        itemState = new ItemState(optionalItem);
    }

    public Item getItem() {
        return optionalItem.isPresent() ? optionalItem.get() : new ItemBase();
    }

    public ItemState state() {
        return itemState;
    }

    private Class<?> getItemClass() {
        if (optionalItem.isEmpty()) {
            return ItemBase.class;
        } else if (isGroupItem()) {
            Optional<Item> baseItem = Optional.ofNullable(((GroupItem) optionalItem.get()).getBaseItem());
            if (baseItem.isPresent()) {
                return baseItem.get().getClass();
            }
        }
        return optionalItem.get().getClass();
    }

    public String getItemCommand(String command) {
        Optional<Entry<String, String>> entry = ItemFunctions.getItemCommands(optionalItem.get()).entrySet().stream()
                .filter(c -> c.getValue().equals(command)).findFirst();
        if (entry.isPresent()) {
            return entry.get().getKey();
        }
        // when no commands(mapping) are defined/found return original command
        return command;
    }

    public List<String> getItemCommands() {
        if (optionalItem.isEmpty() || Objects.isNull(optionalItem.get().getCommandDescription())) {
            return List.of();
        }
        return ItemFunctions.getItemCommands(optionalItem.get()).entrySet().stream().map(Entry::getValue).sorted()
                .toList();
    }
    // 20260324 backup of old code
    // public String[] getItemCommands() {
    // if (optionalItem.isEmpty() || Objects.isNull(optionalItem.get().getCommandDescription())) {
    // return new String[0];
    // }
    // return ItemFunctions.getItemCommands(optionalItem.get()).entrySet().stream().map(Entry::getValue).sorted()
    // .collect(Collectors.toSet()).toArray(new String[0]);
    // }

    public String[] getItemStates() {
        if (optionalItem.isEmpty() || Objects.isNull(optionalItem.get().getStateDescription())) {
            return new String[0];
        }
        return ItemFunctions.getItemStates(optionalItem.get()).entrySet().stream().map(Entry::getValue).sorted()
                .collect(Collectors.toSet()).toArray(new String[0]);
    }

    public @Nullable StateDescription getItemStateDescription() {
        return optionalItem.isPresent() ? optionalItem.get().getStateDescription() : null;
    }

    public Set<Item> getMembers() {
        try {
            return ((GroupItem) optionalItem.get()).getMembers();
        } catch (Exception e) {
            return Set.of();
        }
    }

    public Set<Item> getParents() {
        HashSet<Item> parents = new HashSet<>();
        if (optionalItem.isPresent()) {
            for (String itemId : optionalItem.get().getGroupNames()) {
                final Optional<Item> parent = Optional.ofNullable(ItemFunctions.getItemById(itemId));
                parent.ifPresent(p -> parents.add(p));
            }
        }
        return parents;
    }

    public State getState() {
        return itemState.getState();
    }

    public <T extends State> @Nullable T getStateAs(Class<T> target) {
        return itemState.getStateAs(target);
    }

    public Boolean isEmptyItem() {
        return optionalItem.isEmpty();
    }

    public Boolean isCallItem() {
        return optionalItem.isPresent() ? getItemClass().equals(CallItem.class) : false;
    }

    public Boolean isColorItem() {
        return optionalItem.isPresent() ? getItemClass().equals(ColorItem.class) : false;
    }

    public Boolean isContactItem() {
        return optionalItem.isPresent() ? getItemClass().equals(ContactItem.class) : false;
    }

    public Boolean isDateTimeItem() {
        return optionalItem.isPresent() ? getItemClass().equals(DateTimeItem.class) : false;
    }

    public Boolean isDimmerItem() {
        return optionalItem.isPresent() ? getItemClass().equals(DimmerItem.class) : false;
    }

    public Boolean isGroupItem() {
        return optionalItem.isPresent() ? optionalItem.get().getClass().equals(GroupItem.class) : false;
    }

    public Boolean isImageItem() {
        return optionalItem.isPresent() ? getItemClass().equals(ImageItem.class) : false;
    }

    public Boolean isLocationItem() {
        return optionalItem.isPresent() ? getItemClass().equals(LocationItem.class) : false;
    }

    public Boolean isNumberItem() {
        return optionalItem.isPresent() ? getItemClass().equals(NumberItem.class) : false;
    }

    public Boolean isPlayerItem() {
        return optionalItem.isPresent() ? getItemClass().equals(PlayerItem.class) : false;
    }

    public Boolean isRollershutterItem() {
        return optionalItem.isPresent() ? getItemClass().equals(RollershutterItem.class) : false;
    }

    public Boolean isStringItem() {
        return optionalItem.isPresent() ? getItemClass().equals(StringItem.class) : false;
    }

    public Boolean isSwitchItem() {
        return optionalItem.isPresent() ? getItemClass().equals(SwitchItem.class) : false;
    }

    public Boolean isVoiceAssistantItem() {
        return optionalItem.isPresent() ? optionalItem.get().getType().equals(VOICE_ASSISTANT_TYPE) : false;
    }

    public Boolean isWebviewItem() {
        return optionalItem.isPresent() ? optionalItem.get().getType().equals(WEBVIEW_TYPE) : false;
    }

    public Boolean hasItemCommand(String command) {
        return ItemFunctions.getItemCommands(optionalItem.get()).containsValue(command);
    }

    public Boolean hasItemCommands() {
        if (optionalItem.isEmpty()) {
            return false;
        } else {
            return ItemFunctions.hasItemCommands(optionalItem.get());
        }
    }

    public Boolean hasItemState(String state) {
        return ItemFunctions.getItemStates(optionalItem.get()).containsValue(state);
    }

    public Boolean hasGroupFunction() {
        return optionalItem.isPresent() ? Utils.hasGroupFunction(optionalItem.get()) : false;
    }

    public Boolean hasTag(ItemTags tag) {
        return optionalItem.isPresent() ? optionalItem.get().hasTag(tag.toString()) : false;
    }

    public Boolean hasTags() {
        return optionalItem.isPresent() ? !optionalItem.get().getTags().isEmpty() : false;
    }

    public Boolean isReadOnlyItem() {
        return optionalItem.isPresent() ? Utils.isReadOnly(optionalItem.get()) : true;
    }

    public void setTimer() {
        if (optionalItem.isPresent()) {
            oldState = optionalItem.get().getState();
            timer.cancel(); // stop old timer
            timer = new Timer();
            timer.schedule(new UpdateState(), SCHEDULE_PERIOD, SCHEDULE_PERIOD);
        }
    }

    public void clearTimer() {
        timer.cancel();
    }
}
