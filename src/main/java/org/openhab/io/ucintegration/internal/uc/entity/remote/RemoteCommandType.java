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

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.library.types.IncreaseDecreaseType;
import org.openhab.core.library.types.NextPreviousType;
import org.openhab.core.library.types.OnOffType;
import org.openhab.core.library.types.OpenClosedType;
import org.openhab.core.library.types.PercentType;
import org.openhab.core.library.types.PlayPauseType;
import org.openhab.core.library.types.StringType;
import org.openhab.core.library.types.UpDownType;
import org.openhab.core.types.Command;
import org.openhab.core.types.PrimitiveType;
import org.openhab.core.types.State;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.mapping.Mappings;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommandType;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * additional commands for remote
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum RemoteCommandType implements PrimitiveType, State, Command {
    // text, EntityFeatures, ColorItem, DimmerItem, NumberItem, PlayerItem, Rollershutter, StringItem, SwitchItem,
    // Toggle commands) {
    BRIGHT("bright", EntityFeatures.DIM, IncreaseDecreaseType.INCREASE, IncreaseDecreaseType.INCREASE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, OnOffType.ON, OnOffType.ON,
            Map.of()),
    DIM("dim", EntityFeatures.DIM, IncreaseDecreaseType.DECREASE, IncreaseDecreaseType.DECREASE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, OnOffType.OFF, OnOffType.OFF, Map.of()),
    PLAY("play", EntityFeatures.PLAY_PAUSE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            PlayPauseType.PLAY, EntityCommandType.NONE, PlayPauseType.PLAY, OnOffType.ON, Map.of()),
    PAUSE("pause", EntityFeatures.PLAY_PAUSE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            PlayPauseType.PAUSE, EntityCommandType.NONE, PlayPauseType.PAUSE, OnOffType.OFF, Map.of()),
    REPEAT_OFF("repeat_off", EntityFeatures.REPEAT, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            OnOffType.OFF, Map.of()),
    REPEAT_ONE("repeat_on", EntityFeatures.REPEAT, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            OnOffType.ON, Map.of()),
    REPEAT_ALL("repeat_all", EntityFeatures.REPEAT, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            OnOffType.ON, Map.of()),
    SHUFFLE_OFF("shuffle_off", EntityFeatures.SHUFFLE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, OnOffType.OFF, OnOffType.OFF,
            Map.of()),
    SHUFFLE_ON("shuffle_on", EntityFeatures.SHUFFLE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, OnOffType.ON, OnOffType.ON,
            Map.of()),
    OPEN("open", EntityFeatures.OPEN_CLOSE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, OpenClosedType.OPEN, OpenClosedType.OPEN, OpenClosedType.OPEN, Map.of()),
    CLOSE("close", EntityFeatures.OPEN_CLOSE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, OpenClosedType.CLOSED, OpenClosedType.CLOSED, OpenClosedType.CLOSED, Map.of()),
    UP("up", Set.of(), EntityCommandType.NONE, IncreaseDecreaseType.INCREASE, EntityCommandType.NONE,
            NextPreviousType.NEXT, UpDownType.UP, UpDownType.UP, EntityCommandType.NONE, Map.of()),
    DOWN("down", Set.of(), EntityCommandType.NONE, IncreaseDecreaseType.DECREASE, EntityCommandType.NONE,
            NextPreviousType.PREVIOUS, UpDownType.DOWN, UpDownType.DOWN, EntityCommandType.NONE, Map.of()),
    NONE("", Set.of(), EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE,
            EntityCommandType.NONE, EntityCommandType.NONE, EntityCommandType.NONE, Map.of());

    private static final Map<Command, Command> INVERT_COMMAND = Map.of(OnOffType.ON, OnOffType.OFF, OnOffType.OFF,
            OnOffType.ON, UpDownType.UP, UpDownType.DOWN, UpDownType.DOWN, UpDownType.UP, PercentType.ZERO,
            PercentType.HUNDRED, PercentType.HUNDRED, PercentType.ZERO);

    private final String text;
    private final Set<EntityFeatures> featuresItem;
    private final @Nullable Command colorItem;
    private final @Nullable Command dimmerItem;
    private final @Nullable Command numberItem;
    private final @Nullable Command playerItem;
    private final @Nullable Command rollershutter;
    private final @Nullable Command stringItem;
    private final @Nullable Command switchItem;
    private final @Nullable Map<Class<?>, List<Command>> toggleItem;

    private RemoteCommandType(final String text, Set<EntityFeatures> featuresItem, final Command colorItem,
            final Command dimmerItem, final Command numberItem, final Command playerItem, final Command rollershutter,
            final Object stringItem, final Command switchItem, final Map<Class<?>, List<Command>> toggleItem) {
        this.text = text;
        this.featuresItem = featuresItem;
        // convert empty commands to null values (using null instead of EntityCommandType.NONE gives
        // java.lang.NoClassDefFoundError )
        this.colorItem = !colorItem.equals(EntityCommandType.NONE) ? colorItem : null;
        this.dimmerItem = !dimmerItem.equals(EntityCommandType.NONE) ? dimmerItem : null;
        this.numberItem = !numberItem.equals(EntityCommandType.NONE) ? numberItem : null;
        this.playerItem = !playerItem.equals(EntityCommandType.NONE) ? playerItem : null;
        this.rollershutter = !rollershutter.equals(EntityCommandType.NONE) ? rollershutter : null;
        this.stringItem = !stringItem.equals(EntityCommandType.NONE) ? new StringType(stringItem.toString()) : null;
        this.switchItem = !switchItem.equals(EntityCommandType.NONE) ? switchItem : null;
        this.toggleItem = !toggleItem.isEmpty() ? toggleItem : null;
    }

    private RemoteCommandType(final String text, final EntityFeatures featureItem, final Command colorItem,
            final Command dimmerItem, final Command numberItem, final Command playerItem, final Command rollershutter,
            final Object stringItem, final Command switchItem, final Map<Class<?>, List<Command>> toggleItem) {
        this(text, Set.of(featureItem), colorItem, dimmerItem, numberItem, playerItem, rollershutter, stringItem,
                switchItem, toggleItem);
    }

    public static RemoteCommandType parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (RemoteCommandType enm : RemoteCommandType.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }

        return NONE;
    }

    @Override
    public <T extends State> @Nullable T as(@Nullable Class<T> target) {
        return State.super.as(target);
    }

    public Boolean hasCommandMapping(MappingBase mappingBase) {
        return (Objects.nonNull(getCommandMapping(mappingBase)));
    }

    public @Nullable Command getCommandMapping(MappingBase mappingBase) {
        return getCommandMapping(mappingBase, false);
    }

    @SuppressWarnings("null")
    public @Nullable Command getCommandMapping(MappingBase mappingBase, Boolean inverse) {
        // check default and extra feature(s) with required feature for command (at least one match)
        if (getFeatures().stream().filter(f -> mappingBase.mappedMetadata().getEntityFeatures().contains(f)
                || (Mappings.contains(mappingBase.mappedMetadata().getEntityType(), f))).count() == 0) {
            return null;
        }
        // is command Toggle type?
        if (Objects.nonNull(toggleItem)) {
            final State state = mappingBase.mappedItem().getItem().getState();
            // if not matching command class is found, continue with normal command matching
            final Optional<List<Command>> toggleCommands = Optional.ofNullable(toggleItem.get(state.getClass()));
            if (toggleCommands.isPresent()) {
                if (state.equals((State) toggleCommands.get().get(0))) {
                    return toggleCommands.get().get(1);
                } else {
                    return toggleCommands.get().get(0);
                }
            }
        }

        if (mappingBase.mappedItem().isCallItem()) {
            return null;
        } else if (mappingBase.mappedItem().isColorItem() && hasColorCommand()) {
            return getColorCommand(inverse);
        } else if ((mappingBase.mappedItem().isDimmerItem() || mappingBase.mappedItem().isColorItem())
                && hasDimmerCommand()) {
            return getDimmerCommand(inverse);
        } else if ((mappingBase.mappedItem().isSwitchItem() || mappingBase.mappedItem().isDimmerItem()
                || mappingBase.mappedItem().isColorItem()) && hasSwitchCommand()) {
            return getSwitchCommand(inverse);
        } else if (mappingBase.mappedItem().isContactItem()) {
            return null;
        } else if (mappingBase.mappedItem().isDateTimeItem()) {
            return null;
        } else if (mappingBase.mappedItem().isEmptyItem()) {
            return null;
        } else if (mappingBase.mappedItem().isGroupItem()) {
            return null;
        } else if (mappingBase.mappedItem().isImageItem()) {
            return null;
        } else if (mappingBase.mappedItem().isLocationItem()) {
            return null;
        } else if (mappingBase.mappedItem().isNumberItem()) {
            return getNumberCommand(inverse);
        } else if (mappingBase.mappedItem().isPlayerItem()) {
            return getMediaplayerCommand(inverse);
        } else if (mappingBase.mappedItem().isRollershutterItem()) {
            return getRollershutterCommand(inverse);
        } else if (mappingBase.mappedItem().isStringItem()) {
            return getStringCommand(inverse);
        }
        return null;
    }

    public Set<EntityFeatures> getFeatures() {
        return featuresItem;
    }

    public Boolean hasColorCommand() {
        return (Objects.nonNull(colorItem));
    }

    public @Nullable Command getColorCommand() {
        return colorItem;
    }

    public @Nullable Command getColorCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(colorItem);
        } else {
            return colorItem;
        }
    }

    public Boolean hasDimmerCommand() {
        return (Objects.nonNull(dimmerItem));
    }

    public @Nullable Command getDimmerCommand() {
        return dimmerItem;
    }

    public @Nullable Command getDimmerCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(dimmerItem);
        } else {
            return dimmerItem;
        }
    }

    public Boolean hasNumberCommand() {
        return (Objects.nonNull(numberItem));
    }

    public @Nullable Command getNumberCommand() {
        return numberItem;
    }

    public @Nullable Command getNumberCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(numberItem);
        } else {
            return numberItem;
        }
    }

    public Boolean hasMediaplayerCommand() {
        return (Objects.nonNull(playerItem));
    }

    public @Nullable Command getMediaplayerCommand() {
        return playerItem;
    }

    public @Nullable Command getMediaplayerCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(playerItem);
        } else {
            return playerItem;
        }
    }

    public Boolean hasRollershutterCommand() {
        return (Objects.nonNull(rollershutter));
    }

    public @Nullable Command getRollershutterCommand() {
        return rollershutter;
    }

    public @Nullable Command getRollershutterCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(rollershutter);
        } else {
            return rollershutter;
        }
    }

    public Boolean hasStringCommand() {
        return (Objects.nonNull(stringItem));
    }

    public @Nullable Command getStringCommand() {
        return stringItem;
    }

    public @Nullable Command getStringCommand(Boolean inverted) {
        // ignore inverted
        return stringItem;
    }

    public Boolean hasSwitchCommand() {
        return (Objects.nonNull(switchItem));
    }

    public @Nullable Command getSwitchCommand() {
        return switchItem;
    }

    public @Nullable Command getSwitchCommand(Boolean inverted) {
        if (inverted) {
            return getInvertedCommand(switchItem);
        } else {
            return switchItem;
        }
    }

    private @Nullable Command getInvertedCommand(@Nullable Command command) {
        if (Objects.isNull(command) || command.equals(EntityCommandType.NONE)) {
            return null;
        }
        return INVERT_COMMAND.get(command);
    }

    @Override
    public String format(String pattern) {
        return String.format(pattern, this.toString());
    }

    @Override
    public String toString() {
        return toFullString();
    }

    @Override
    public String toFullString() {
        return super.toString();
    }
}
