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
package org.openhab.io.ucintegration.internal.uc.entity.button;

import java.util.EnumSet;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.GroupItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.StringItem;
import org.openhab.core.library.items.SwitchItem;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * Entity Button (serialize/deserialize json use only)
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Button extends Entity {

    public Button() {
        entityType = EntityType.BUTTON;
        features = EnumSet.of(ButtonFeature.PRESS);
    }

    private Button(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
    }

    public Button(SwitchItem item) {
        this((Item) item);
    }

    public Button(GroupItem item) {
        this((Item) item);
    }

    public Button(StringItem item) {
        this((Item) item);
    }
}
