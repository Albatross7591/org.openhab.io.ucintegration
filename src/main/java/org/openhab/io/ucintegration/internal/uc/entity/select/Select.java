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
package org.openhab.io.ucintegration.internal.uc.entity.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.StringItem;
import org.openhab.io.ucintegration.internal.json.Exclude;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * select entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Select extends Entity {
    @Exclude
    private List<String> optionList = new ArrayList<>();

    public Select() {
        entityType = EntityType.SELECT;
        features = EnumSet.noneOf(EntityFeatures.class);
    }

    private Select(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
    }

    public Select(GroupItem item) {
        this((Item) item);
    }

    public Select(GroupItem item, Collection<String> list) {
        this(item, list, true);
    }

    public Select(GroupItem item, Collection<String> list, Boolean sorted) {
        this((Item) item);
        optionList = new ArrayList<String>(list);
        if (sorted) {
            optionList.sort(Comparator.naturalOrder());
        }
    }

    public Select(StringItem item) {
        this((Item) item);
    }

    public Select(StringItem item, String[] optionsList) {
        this(item, optionsList, true);
    }

    public Select(StringItem item, String[] optionsList, Boolean sorted) {
        this((Item) item);
        optionList = Arrays.asList(optionsList);
        if (sorted) {
            optionList.sort(Comparator.naturalOrder());
        }
    }

    public List<String> getOptions() {
        return optionList;
    }

    public String getFirstOption() {
        if (optionList.isEmpty()) {
            return "";
        }
        return optionList.getFirst();
    }

    public String getLastOption() {
        if (optionList.isEmpty()) {
            return "";
        }
        return optionList.getLast();
    }

    public String getPreviousOption(String currentValue, Boolean cycle) {
        if (optionList.isEmpty()) {
            return "";
        }
        int currentPosition = optionList.indexOf(currentValue);
        if (currentPosition < 0 || (currentPosition == 0 && !cycle)) {
            return optionList.getFirst();
        } else if (currentPosition == 0 && cycle) {
            return optionList.getLast();
        }
        return optionList.get(currentPosition - 1);
    }

    public String getNextOption(String currentValue, Boolean cycle) {
        if (optionList.isEmpty()) {
            return "";
        }
        int currentPosition = optionList.indexOf(currentValue);
        if (currentPosition < 0 || (currentPosition + 1 == optionList.size() && !cycle)) {
            return optionList.getLast();
        } else if (currentPosition + 1 == optionList.size() && cycle) {
            return optionList.getFirst();
        }
        return optionList.get(currentPosition + 1);
    }
}
