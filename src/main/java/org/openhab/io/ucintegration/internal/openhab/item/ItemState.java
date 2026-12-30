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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import javax.measure.Unit;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.library.types.DateTimeType;
import org.openhab.core.library.types.DecimalType;
import org.openhab.core.library.types.HSBType;
import org.openhab.core.library.types.IncreaseDecreaseType;
import org.openhab.core.library.types.NextPreviousType;
import org.openhab.core.library.types.OnOffType;
import org.openhab.core.library.types.OpenClosedType;
import org.openhab.core.library.types.PercentType;
import org.openhab.core.library.types.PlayPauseType;
import org.openhab.core.library.types.PointType;
import org.openhab.core.library.types.QuantityType;
import org.openhab.core.library.types.RewindFastforwardType;
import org.openhab.core.library.types.StopMoveType;
import org.openhab.core.library.types.StringType;
import org.openhab.core.library.types.UpDownType;
import org.openhab.core.types.State;
import org.openhab.core.types.UnDefType;

/**
 * ItemState handle all item state situation: state types en state mappings
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ItemState {
    private Optional<Item> item;
    private Map<String, String> itemStates = new HashMap<>();

    public ItemState(Optional<Item> item) {
        this.item = item;
        item.ifPresent(i -> itemStates = ItemFunctions.getItemStates(i));
    }

    public State getState() {
        if (item.isEmpty()) {
            return UnDefType.UNDEF;
        }
        if (!isStringTypeState() || itemStates.isEmpty()) {
            return item.get().getState();
        }
        Optional<String> mappedState = Optional.ofNullable(itemStates.get(item.get().getState().toString()));
        if (mappedState.isPresent()) {
            return new StringType(mappedState.get());
        }
        return item.get().getState();
    }

    public <T extends State> @Nullable T getStateAs(Class<T> target) {
        return getState().as(target);
    }

    public @Nullable Unit<?> getUnit() {
        Optional<QuantityType<?>> state = Optional.ofNullable(item.get().getStateAs(QuantityType.class));
        if (isQuantityTypeState() && state.isPresent()) {
            return state.get().getUnit();
        }
        return null;
    }

    public Boolean isUnDefTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(UnDefType.class) : false;
    }

    public Boolean isDateTimeTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(DateTimeType.class) : false;
    }

    public Boolean isDecimalTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(DecimalType.class) : false;
    }

    public Boolean isHSBTypeTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(HSBType.class) : false;
    }

    public Boolean isIncreaseDecreaseTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(IncreaseDecreaseType.class) : false;
    }

    public Boolean isNextPreviousTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(NextPreviousType.class) : false;
    }

    public Boolean isOpenClosedTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(OpenClosedType.class) : false;
    }

    public Boolean isOnOffTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(OnOffType.class) : false;
    }

    public Boolean isPercentTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(PercentType.class) : false;
    }

    public Boolean isPlayPauseTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(PlayPauseType.class) : false;
    }

    public Boolean isPointTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(PointType.class) : false;
    }

    public Boolean isQuantityTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(QuantityType.class) : false;
    }

    public Boolean isRewindFastforwardTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(RewindFastforwardType.class) : false;
    }

    public Boolean isStopMoveTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(StopMoveType.class) : false;
    }

    public Boolean isStringTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(StringType.class) : false;
    }

    public Boolean isUpDownTypeState() {
        return item.isPresent() ? item.get().getState().getClass().equals(UpDownType.class) : false;
    }

    @SuppressWarnings("null")
    public short shortValue() {
        if (isDecimalTypeState() && Objects.nonNull(item.get().getStateAs(DecimalType.class))) {
            return item.get().getStateAs(DecimalType.class).shortValue();
        } else if (isQuantityTypeState() && Objects.nonNull(item.get().getStateAs(QuantityType.class))) {
            return item.get().getStateAs(QuantityType.class).shortValue();
        }
        return 0;
    }

    @SuppressWarnings("null")
    public long longValue() {
        if (isDecimalTypeState() && Objects.nonNull(item.get().getStateAs(DecimalType.class))) {
            return item.get().getStateAs(DecimalType.class).longValue();
        } else if (isQuantityTypeState() && Objects.nonNull(item.get().getStateAs(QuantityType.class))) {
            return item.get().getStateAs(QuantityType.class).longValue();
        }
        return 0;
    }

    @SuppressWarnings("null")
    public double doubleValue() {
        if (isDecimalTypeState() && Objects.nonNull(item.get().getStateAs(DecimalType.class))) {
            return item.get().getStateAs(DecimalType.class).doubleValue();
        } else if (isQuantityTypeState() && Objects.nonNull(item.get().getStateAs(QuantityType.class))) {
            return item.get().getStateAs(QuantityType.class).doubleValue();
        }
        return 0;
    }

    @SuppressWarnings("null")
    public byte byteValue() {
        if (isDecimalTypeState() && Objects.nonNull(item.get().getStateAs(DecimalType.class))) {
            return item.get().getStateAs(DecimalType.class).byteValue();
        } else if (isQuantityTypeState() && Objects.nonNull(item.get().getStateAs(QuantityType.class))) {
            return item.get().getStateAs(QuantityType.class).byteValue();
        }
        return 0;
    }

    @SuppressWarnings("null")
    public int intValue() {
        if (isDecimalTypeState() && Objects.nonNull(item.get().getStateAs(DecimalType.class))) {
            return item.get().getStateAs(DecimalType.class).intValue();
        } else if (isQuantityTypeState() && Objects.nonNull(item.get().getStateAs(QuantityType.class))) {
            return item.get().getStateAs(QuantityType.class).intValue();
        }
        return 0;
    }

    @SuppressWarnings("null")
    public float floatValue() {
        if (isDecimalTypeState() && Objects.nonNull(item.get().getStateAs(DecimalType.class))) {
            return item.get().getStateAs(DecimalType.class).floatValue();
        } else if (isQuantityTypeState() && Objects.nonNull(item.get().getStateAs(QuantityType.class))) {
            return item.get().getStateAs(QuantityType.class).floatValue();
        }
        return 0;
    }

    @SuppressWarnings("null")
    public @Nullable LocalDate dateValue() {
        if (isDateTimeTypeState() && Objects.nonNull(item.get().getStateAs(DateTimeType.class))) {
            return item.get().getStateAs(DateTimeType.class).getZonedDateTime(ZoneId.systemDefault()).toLocalDate();
        }
        return null;
    }

    @SuppressWarnings("null")
    public @Nullable LocalDateTime datetimeValue() {
        if (isDateTimeTypeState() && Objects.nonNull(item.get().getStateAs(DateTimeType.class))) {
            return item.get().getStateAs(DateTimeType.class).getZonedDateTime(ZoneId.systemDefault()).toLocalDateTime();
        }
        return null;
    }

    @SuppressWarnings("null")
    public @Nullable LocalTime timeValue() {
        if (isDateTimeTypeState() && Objects.nonNull(item.get().getStateAs(DateTimeType.class))) {
            return item.get().getStateAs(DateTimeType.class).getZonedDateTime(ZoneId.systemDefault()).toLocalTime();
        }
        return null;
    }

    @SuppressWarnings("null")
    public String textValue() {
        if (isDateTimeTypeState() && Objects.nonNull(item.get().getStateAs(DateTimeType.class))) {
            return item.get().getStateAs(DateTimeType.class).toFullString(ZoneId.systemDefault());
        }
        if (isDecimalTypeState() && Objects.nonNull(item.get().getStateAs(DecimalType.class))) {
            // use mappings and other definition to convert value to text
            return ItemFunctions.getItemStates(item.get()).getOrDefault(
                    item.get().getStateAs(DecimalType.class).toString(),
                    item.get().getStateAs(DecimalType.class).toString());
        }
        if (isHSBTypeTypeState() && Objects.nonNull(item.get().getStateAs(HSBType.class))) {
            return item.get().getStateAs(HSBType.class).toString();
        }
        if (isIncreaseDecreaseTypeState()) {
            // IncreaseDecreaseType.INCREASE, IncreaseDecreaseType.DECREASE
        }
        if (isOpenClosedTypeState() && Objects.nonNull(item.get().getStateAs(OpenClosedType.class))) {
            return item.get().getStateAs(OpenClosedType.class).toString();
        }
        if (isOnOffTypeState() && Objects.nonNull(item.get().getStateAs(OnOffType.class))) {
            return item.get().getStateAs(OnOffType.class).toString();
        }
        if (isPercentTypeState() && Objects.nonNull(item.get().getStateAs(PercentType.class))) {
            return item.get().getStateAs(PercentType.class).toString();
        }
        if (isPlayPauseTypeState() && Objects.nonNull(item.get().getStateAs(PlayPauseType.class))) {
            return item.get().getStateAs(PlayPauseType.class).toString();
        }
        if (isPointTypeState() && Objects.nonNull(item.get().getStateAs(PointType.class))) {
            return item.get().getStateAs(PointType.class).toString();
        }
        if (isQuantityTypeState() && Objects.nonNull(item.get().getStateAs(QuantityType.class))) {
            return item.get().getStateAs(QuantityType.class).toFullString();
        }
        if (isRewindFastforwardTypeState() && Objects.nonNull(item.get().getStateAs(RewindFastforwardType.class))) {
            return item.get().getStateAs(RewindFastforwardType.class).toString();
        }
        if (isStringTypeState() && Objects.nonNull(getStateAs(StringType.class))) {
            // use mappings and other definition to convert value to text
            return ItemFunctions.getItemStates(item.get()).getOrDefault(getStateAs(StringType.class),
                    getStateAs(StringType.class).toString());
        }
        if (isUpDownTypeState() && Objects.nonNull(item.get().getStateAs(UpDownType.class))) {
            return item.get().getStateAs(UpDownType.class).toString();
        }

        return "";
    }
}
