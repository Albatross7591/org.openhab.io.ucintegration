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
package org.openhab.io.ucintegration.internal.json;

import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/**
 * Gson Custom LowercaseEnumTypeAdapterFactory with to support for Annotation SerializedName
 * code copied from
 * https://hanru-yeh.medium.com/custom-typeadapterfactory-for-enum-ignores-annotation-serializedname-3a3be550b6a8
 * 
 * Added support for Annotation UppercaseEnum for Uppercase Enums
 * Added support for Annotation FixedcaseEnum for Fixedcase Enums
 * 
 * @author Marijn Clarijs - Initial contribution
 */
// @NonNullByDefault // (generate errors ?):
// Illegal redefinition of parameter gson, inherited method from com.google.gson.TypeAdapterFactory does not constrain
// this parameter
public class LowercaseEnumTypeAdapterFactoryExt implements TypeAdapterFactory {

    @Override
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public @Nullable <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        if (Objects.isNull(gson) || Objects.isNull(type)) {
            return null;
        }
        Class<T> rawType = (Class<T>) type.getRawType();
        if (!rawType.isEnum()) {
            return null;
        }
        return (TypeAdapter<T>) new EnumTypeAdapter(rawType);
    }

    private static String toLowercase(Object o) {
        return o.toString().toLowerCase(Locale.US);
    }

    private static String toUppercase(Object o) {
        return o.toString().toUpperCase(Locale.US);
    }

    // TT is also template class, because T was usage so I cannot reuse T as template
    private static final class EnumTypeAdapter<TT extends Enum<TT>> extends TypeAdapter<TT> {
        private final Map<String, TT> nameToConstant = new HashMap<>();
        private final Map<TT, String> constantToName = new HashMap<>();

        EnumTypeAdapter(Class<TT> classOfT) {
            final TT[] enumConstants = classOfT.getEnumConstants();
            if (Objects.nonNull(enumConstants)) {
                for (TT constant : enumConstants) {
                    constant = Objects.requireNonNull(constant);
                    String name = constant.name();
                    SerializedName serializedName;
                    Boolean isUppercaseEnum;
                    Boolean isFixedcaseEnum;
                    try {
                        serializedName = classOfT.getField(name).getAnnotation(SerializedName.class);
                    } catch (NoSuchFieldException e) {
                        serializedName = null;
                    }
                    try {
                        isUppercaseEnum = classOfT.getField(name).isAnnotationPresent(UppercaseEnum.class);
                    } catch (NoSuchFieldException e) {
                        isUppercaseEnum = false;
                    }
                    try {
                        isFixedcaseEnum = classOfT.getField(name).isAnnotationPresent(FixedcaseEnum.class);
                    } catch (NoSuchFieldException e) {
                        isFixedcaseEnum = false;
                    }
                    if (isUppercaseEnum) {
                        name = toUppercase(constant);
                    } else if (isFixedcaseEnum) {
                        name = constant.toString();
                    } else if (Objects.isNull(serializedName)) {
                        name = toLowercase(constant);
                    } else {
                        name = serializedName.value();
                        for (String alternate : serializedName.alternate()) {
                            nameToConstant.put(alternate, constant);
                        }
                    }
                    nameToConstant.put(name.toLowerCase(), constant); // always use lowercase lookup (also for
                                                                      // UppercaseEnum and FixedcaseEnum)
                    constantToName.put(constant, name);
                }
            }
        }

        @Override
        public @Nullable TT read(JsonReader in) throws IOException {
            if (in.peek() == JsonToken.NULL) {
                in.nextNull();
                return null;
            }
            // return nameToConstant.get(in.nextString());
            return nameToConstant.get(in.nextString().toLowerCase());
        }

        @Override
        public void write(JsonWriter out, TT value) throws IOException {
            out.value(Objects.isNull(value) ? null : constantToName.get(value));
        }
    }
}
