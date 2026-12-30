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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

/**
 * Class for handling JSON actions
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class JsonFunctions {
    private static final Gson GSON = new GsonBuilder().setExclusionStrategies(new AnnotationExclusionStrategy())
            .registerTypeAdapter(LocalDate.class, new LocalDateTypeAdapter()).setDateFormat("yyyy-MM-dd")
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeTypeAdapter())
            .setDateFormat("yyyy-MM-dd'T'hh:mm:ss'.'SSSSSSSSS'Z'")
            .registerTypeAdapterFactory(new LowercaseEnumTypeAdapterFactoryExt())
            .registerTypeAdapterFactory(new SerializableNullTypeAdapterFactory()).create();

    public static <T> T fromJson(String json, Class<T> classOfT) throws JsonSyntaxException {
        if (Objects.isNull(json) || json.isEmpty()) {
            throw new JsonSyntaxException("Json string is invalid (empty or null)");
        }
        return Objects.requireNonNull(GSON.fromJson(json, classOfT));
    }

    public static String toJson(Object object) {
        return GSON.toJson(object);
    }
}
