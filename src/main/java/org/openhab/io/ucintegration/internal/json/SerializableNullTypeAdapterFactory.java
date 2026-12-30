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
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Custom type adapter for GSON (de)serializing null values
 * 
 * @author Marijn Clarijs - Initial contribution
 */
// @NonNullByDefault // (generate errors ?):
// Illegal redefinition of parameter gson, inherited method from com.google.gson.TypeAdapterFactory does not constrain
// this parameter

public class SerializableNullTypeAdapterFactory implements TypeAdapterFactory {

    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {

        List<Field> declaredFields = new ArrayList<>();
        for (Field field : type.getRawType().getDeclaredFields()) {
            declaredFields.add(field);
        }

        List<String> nullableFieldNames = new ArrayList<>();
        List<String> nonNullableFields = new ArrayList<>();

        for (Field field : declaredFields) {
            SerializedName serializedNameAnnotation = field.getAnnotation(SerializedName.class);

            String serializedName = serializedNameAnnotation != null ? serializedNameAnnotation.value()
                    : field.getName();

            if (field.isAnnotationPresent(SerializeNull.class)) {
                nullableFieldNames.add(serializedName);
            } else {
                nonNullableFields.add(serializedName);
            }
        }

        if (nullableFieldNames.isEmpty()) {
            return null;
        }

        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, type);

        TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);

        return new TypeAdapter<T>() {

            @Override
            public void write(JsonWriter writer, T value) throws IOException {

                JsonObject jsonObject = delegateAdapter.toJsonTree(value).getAsJsonObject();

                for (String fieldName : nonNullableFields) {
                    JsonElement element = jsonObject.get(fieldName);

                    if (element instanceof JsonNull) {
                        jsonObject.remove(fieldName);
                    }
                }

                boolean originalSerializeNulls = writer.getSerializeNulls();

                try {
                    writer.setSerializeNulls(true);
                    elementAdapter.write(writer, jsonObject);
                } finally {
                    writer.setSerializeNulls(originalSerializeNulls);
                }
            }

            @Override
            public T read(JsonReader reader) throws IOException {
                return delegateAdapter.read(reader);
            }
        };
    }
}
