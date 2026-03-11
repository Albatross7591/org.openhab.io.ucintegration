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

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;

/**
 * GSON exclusion strategy to use Annotation {@link Exclude} for excluding fields and classes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class AnnotationExclusionStrategy implements ExclusionStrategy {

    @Override
    public boolean shouldSkipField(@Nullable FieldAttributes field) {
        return Objects.isNull(field) ? false : Objects.nonNull(field.getAnnotation(Exclude.class));
    }

    @Override
    public boolean shouldSkipClass(@Nullable Class<?> clazz) {
        return Objects.isNull(clazz) ? false : Objects.nonNull(clazz.getAnnotation(Exclude.class));
    }
}
