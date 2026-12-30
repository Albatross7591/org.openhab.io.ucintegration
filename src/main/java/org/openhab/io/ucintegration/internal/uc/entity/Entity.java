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
package org.openhab.io.ucintegration.internal.uc.entity;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.types.Command;
import org.openhab.io.ucintegration.internal.mapping.Mappings;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * class defines entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Entity extends EntityBase {
    public EnumSet<EntityFeatures> features = EnumSet.noneOf(EntityFeatures.class);
    public HashMap<String, String> name = new HashMap<>();
    public @Nullable String icon;
    public @Nullable HashMap<String, String> description;
    public @Nullable String area;

    public HashMap<EntityAttributes, Object> attributes = new HashMap<>();

    public Boolean hasSimpleCommand(String command) {
        return false;
    }

    public Boolean hasSimpleCommand(Command command) {
        return false;
    }

    public @Nullable EntitySimpleCommand getSimpleCommandDetails(String command) {
        return null;
    }

    public @Nullable EntitySimpleCommand getSimpleCommandDetails(EntityCommands command) {
        return null;
    }

    public TreeMap<String, String> getSimpleCommands() {
        return new TreeMap<String, String>();
    }

    public TreeMap<String, String> getSimpleCommands(String itemId) {
        return new TreeMap<String, String>();
    }

    public String getDefaultName() {
        return Utils.getLanguageText(name);
    }

    public TreeSet<EntityFeatures> getFeaturesSorted() {
        if (Objects.isNull(features)) {
            return new TreeSet<EntityFeatures>();
        }
        return features.stream().collect(
                Collectors.toCollection(() -> new TreeSet<EntityFeatures>(Comparator.comparing(EntityFeatures::name))));
    }

    public TreeSet<EntityFeatures> getPossibleFeaturesSorted() {
        return Mappings.getFeaturesForEntityType(entityType).stream().collect(
                Collectors.toCollection(() -> new TreeSet<EntityFeatures>(Comparator.comparing(EntityFeatures::name))));
    }
}
