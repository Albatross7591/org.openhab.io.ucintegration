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
package org.openhab.io.ucintegration.internal.utils;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.DEFAULT_LANGUAGE_V2;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.DEFAULT_LANGUAGE_V3;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.types.StateDescription;

/**
 * utils for integration
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Utils {

    public static HashMap<String, String> setLanguageText(String text) {
        HashMap<String, String> result = new HashMap<>();
        result.put(DEFAULT_LANGUAGE_V2, text);
        result.put(DEFAULT_LANGUAGE_V3, text);
        return result;
    }

    public static HashMap<String, String> setLanguageText(String Language, String text) {
        HashMap<String, String> result = new HashMap<>();
        result.put(Language, text);
        return result;
    }

    public static String getLanguageText(HashMap<String, String> text) {
        return getLanguageText("", text);
    }

    public static String getLanguageText(String language, HashMap<String, String> text) {
        String result = text.get(language);
        if (result != null) {
            return result;
        }
        result = text.get(DEFAULT_LANGUAGE_V2);
        if (result != null) {
            return result;
        }
        result = text.get(DEFAULT_LANGUAGE_V3);
        if (result != null) {
            return result;
        }
        return "";
    }

    public static Boolean hasGroupFunction(Item item) {
        return (item.getClass().equals(GroupItem.class) && Objects.nonNull(((GroupItem) item).getFunction()));
    }

    public static Boolean isReadOnly(Item item) {
        Optional<StateDescription> stateDescription = Optional.ofNullable(item.getStateDescription());
        return stateDescription.isPresent() ? stateDescription.get().isReadOnly() : false;
    }

    public static Float inRange(Float value, Float min, Float max) {
        return Math.max(min, Math.min(value, max));
    }

    public static Integer inRange(Integer value, Integer min, Integer max) {
        return Math.max(min, Math.min(value, max));
    }

    public static Double inRange(Double value, Double min, Double max) {
        return Math.max(min, Math.min(value, max));
    }

    public static Boolean isNullOrEmpty(@Nullable String text) {
        return (Objects.isNull(text) || text.isEmpty());
    }

    public static Duration timeStringToDuration(String time) {
        return Duration.parse(time.replaceFirst("^(\\d{1,2}):(\\d{2}):(\\d{2})$", "PT$1H$2M$3S")
                .replaceFirst("^(\\d{1,2}):(\\d{2})$", "PT$1M$2S").replaceFirst("^(\\d{1,2})$", "PT$1S"));
    }

    public static String enumerationToString(EnumSet<?> enums) {
        return listToString(enums.stream().map(e -> e.toString()).toList());
    }

    public static String enumerationToString(Enumeration<String> enums) {
        String result = "";
        String seperator = "";
        while (enums.hasMoreElements()) {
            result += seperator + enums.nextElement();
            seperator = ", ";
        }
        return result;
    }

    public static String listToString(List<String> strings) {
        return String.join(", ", strings);
    }

    public static List<String> stringToList(String values, String seperator) {
        values.replace(String.format("%s ", seperator), seperator).replace(String.format(" %s", seperator), seperator);
        if (values.isEmpty()) {
            return List.of();
        }
        return Arrays.asList(values.split(seperator));
    }

    public static String mapToString(Map<String, String[]> parameters) {
        List<String> rows = new ArrayList<>();
        for (Entry<String, String[]> row : parameters.entrySet()) {
            if (Objects.isNull(row.getValue())) {
                rows.add(String.format("%s=NULL", row.getKey()));
            } else if (row.getValue().length > 1) {
                rows.add(String.format("%s=[%s]", row.getKey(),
                        Stream.of(row.getValue()).collect(Collectors.joining(", "))));
            } else {
                rows.add(String.format("%s=%s", row.getKey(), row.getValue()[0]));
            }
        }
        return listToString(rows);
    }

    public static String toTitleCase(String word) {
        if (word.isEmpty()) {
            return "";
        }
        return Stream.of(word.split(" ")).map(w -> w.toUpperCase().charAt(0) + w.toLowerCase().substring(1))
                .reduce((s, s2) -> s + " " + s2).get();
    }

    public static Number calculateAbsoluteValue(Number lowValue, Number highValue, Float percentage) {
        return calculateAbsoluteValue(lowValue, highValue, percentage, false);
    }

    public static Number calculateAbsoluteValue(Number lowValue, Number highValue, Integer percentage) {
        return calculateAbsoluteValue(lowValue, highValue, percentage, false);
    }

    public static Number calculateAbsoluteValue(Number lowValue, Number highValue, Float percentage, Boolean invert) {
        if ((lowValue.floatValue() < highValue.floatValue()) && !invert) {
            return (lowValue.floatValue() + (highValue.floatValue() - lowValue.floatValue()) * percentage);
        } else if ((lowValue.floatValue() > highValue.floatValue()) && !invert) {
            return (highValue.floatValue() + (lowValue.floatValue() - highValue.floatValue()) * percentage);
        } else if ((lowValue.floatValue() < highValue.floatValue()) && invert) {
            return (highValue.floatValue() - (highValue.floatValue() - lowValue.floatValue()) * percentage);
        } else if ((lowValue.floatValue() > highValue.floatValue()) && invert) {
            return (lowValue.floatValue() - (lowValue.floatValue() - highValue.floatValue()) * percentage);
        } else {
            return lowValue;
        }
    }

    public static Number calculateAbsoluteValue(Number lowValue, Number highValue, Integer percentage, Boolean invert) {
        return calculateAbsoluteValue(lowValue, highValue, (percentage / 100f), invert);
    }

    public static Integer calculatePercentageValue(Number lowValue, Number highValue, @Nullable Number value,
            Boolean invert) {
        value = Objects.requireNonNullElse(value, 0);
        value = inRange(value.floatValue(), lowValue.floatValue(), highValue.floatValue());
        if ((lowValue.floatValue() < highValue.floatValue()) && !invert) {
            // example, low:10, high:30, value: 15 => 25%
            return Float.valueOf(
                    (value.floatValue() - lowValue.floatValue()) / (highValue.floatValue() - lowValue.floatValue()))
                    .intValue();
        } else if ((lowValue.floatValue() > highValue.floatValue()) && !invert) {
            // example, low:30, high:10, value: 15 => 75%
            return Float.valueOf(
                    (lowValue.floatValue() - value.floatValue()) / (lowValue.floatValue() - highValue.floatValue()))
                    .intValue();
        } else if ((lowValue.floatValue() < highValue.floatValue()) && invert) {
            // example, low:10, high:30, value: 15 & invert => 75%
            return Float.valueOf(
                    (highValue.floatValue() - value.floatValue()) / (highValue.floatValue() - lowValue.floatValue()))
                    .intValue();
        } else if ((lowValue.floatValue() > highValue.floatValue()) && invert) {
            // example, low:30, high:10, value: 15 & invert => 25%
            return Float.valueOf(
                    (value.floatValue() - highValue.floatValue()) / (lowValue.floatValue() - highValue.floatValue()))
                    .intValue();
        } else {
            // example, low value == high value
            return 0;
        }
    }

    public static String requireNonNullOrBlankElse(@Nullable String text, String defaultText) {
        if (Objects.isNull(text)) {
            return defaultText;
        } else if (text.isBlank()) {
            return defaultText;
        }
        return text;
    }

    public static String removeSpecialCharacters(String str) {
        String regex = "[^a-zA-Z0-9]";
        return str.replaceAll(regex, "");
    }
}
