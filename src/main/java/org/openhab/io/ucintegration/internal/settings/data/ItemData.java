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
package org.openhab.io.ucintegration.internal.settings.data;

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.settings.page.Templates;
import org.openhab.io.ucintegration.internal.uc.entity.EnumWithDescription;
import org.openhab.io.ucintegration.internal.uc.entity.EnumWithDescriptionAndIcon;

/**
 * item for integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class ItemData {
    String icon = "";
    String name = "";
    String value = "";
    String status = "";

    public ItemData(EnumWithDescription enumList, EnumWithDescription value) {
        this.value = enumList.toString();
        this.name = enumList.getDescription();
        if (value.equals(enumList)) {
            status = Templates.Values.SELECTED;
        }
    }

    public ItemData(EnumWithDescriptionAndIcon entityType, EnumWithDescriptionAndIcon value) {
        this.icon = entityType.getIcon();
        this.value = entityType.toString();
        this.name = entityType.getDescription();
        if (value.equals(entityType)) {
            status = Templates.Values.SELECTED;
        }
    }

    public ItemData(String value, String status) {
        this.value = value;
        this.status = status;
        this.name = value;
    }

    public ItemData(String value, String status, String name) {
        this(value, status);
        this.name = name;
    }

    public ItemData(String value, String status, String name, String icon) {
        this(value, status, name);
        this.icon = icon;
    }

    public HashMap<String, String> getData() {
        HashMap<String, String> data = new HashMap<>();
        data.put(Templates.Tags.VALUE, value);
        data.put(Templates.Tags.ICON, icon);
        data.put(Templates.Tags.NAME, name);
        data.put(Templates.Tags.STATUS, status);
        return data;
    }
}
