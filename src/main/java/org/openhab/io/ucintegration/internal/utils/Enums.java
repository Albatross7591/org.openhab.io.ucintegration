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

import java.util.Arrays;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * enum functions
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Enums {
    public static TreeSet<EntityFeatures> getFeaturesSorted() {
        return Arrays.stream(EntityFeatures.values()).filter(f -> !f.equals(EntityFeatures.NONE)).collect(
                Collectors.toCollection(() -> new TreeSet<EntityFeatures>(Comparator.comparing(EntityFeatures::name))));
    }

    public static TreeSet<EntityCommands> getCommandsSorted() {
        return Arrays.stream(EntityCommands.values()).filter(c -> !c.equals(EntityCommands.NONE)).collect(
                Collectors.toCollection(() -> new TreeSet<EntityCommands>(Comparator.comparing(EntityCommands::name))));
    }
}
