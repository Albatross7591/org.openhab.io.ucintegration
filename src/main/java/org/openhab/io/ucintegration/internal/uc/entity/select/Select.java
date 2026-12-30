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
    @Exclude
    private List<String> optionSelectedList = new ArrayList<>();

    public Select() {
        entityType = EntityType.SELECT;
        features = EnumSet.noneOf(EntityFeatures.class);
    }

    private Select(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
    }

    private Select(Item item, List<String> optionList) {
        this(item, optionList, List.of());
    }

    private Select(Item item, List<String> optionList, List<String> selectedList) {
        this(item);
        this.optionList = new ArrayList<String>(optionList);
        this.optionList.sort(Comparator.naturalOrder());

        this.optionSelectedList = new ArrayList<String>(optionList);
        if (!selectedList.isEmpty()) {
            this.optionSelectedList.retainAll(selectedList);
        }
        this.optionSelectedList.sort(Comparator.naturalOrder());
    }

    public Select(GroupItem item) {
        this((Item) item);
    }

    public Select(GroupItem item, List<String> optionList) {
        this((Item) item, optionList);
    }

    public Select(GroupItem item, List<String> optionList, List<String> selectedList) {
        this((Item) item, optionList, selectedList);
    }

    public Select(StringItem item) {
        this((Item) item);
    }

    public Select(StringItem item, List<String> optionList) {
        this((Item) item, optionList);
    }

    public Select(StringItem item, List<String> optionList, List<String> selectedList) {
        this((Item) item, optionList, selectedList);
    }

    public List<String> getOptions() {
        return optionList;
    }

    public List<String> getOptionsSelected() {
        return optionSelectedList;
    }

    public String getFirstOption() {
        if (optionSelectedList.isEmpty()) {
            return "";
        }
        return optionSelectedList.getFirst();
    }

    public String getLastOption() {
        if (optionSelectedList.isEmpty()) {
            return "";
        }
        return optionSelectedList.getLast();
    }

    public String getPreviousOption(String currentValue, Boolean cycle) {
        if (optionSelectedList.isEmpty()) {
            return "";
        }
        int currentPosition = optionSelectedList.indexOf(currentValue);
        if (currentPosition < 0 || (currentPosition == 0 && !cycle)) {
            return optionSelectedList.getFirst();
        } else if (currentPosition == 0 && cycle) {
            return optionSelectedList.getLast();
        }
        return optionSelectedList.get(currentPosition - 1);
    }

    public String getNextOption(String currentValue, Boolean cycle) {
        if (optionSelectedList.isEmpty()) {
            return "";
        }
        int currentPosition = optionSelectedList.indexOf(currentValue);
        if (currentPosition < 0 || (currentPosition + 1 == optionSelectedList.size() && !cycle)) {
            return optionSelectedList.getLast();
        } else if (currentPosition + 1 == optionSelectedList.size() && cycle) {
            return optionSelectedList.getFirst();
        }
        return optionSelectedList.get(currentPosition + 1);
    }
}
