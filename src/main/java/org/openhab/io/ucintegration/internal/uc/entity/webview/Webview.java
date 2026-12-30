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
package org.openhab.io.ucintegration.internal.uc.entity.webview;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_REMOTE_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.WEBVIEW_ID;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.WEBVIEW_NAME;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.Item;
import org.openhab.core.library.types.StringType;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteButtons;
import org.openhab.io.ucintegration.internal.uc.entity.webview.button.ButtonDefinition;
import org.openhab.io.ucintegration.internal.uc.entity.webview.button.ButtonFunction;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * webview entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Webview extends Entity {
    public WebviewOptions options = new WebviewOptions();

    public Webview() {
        entityType = EntityType.WEBVIEW;
    }

    private Webview(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
        this.options.url = item.getStateAs(StringType.class).toString();
    }

    public Webview(Item item, WebviewOptions options) {
        this(item);
        this.options = options;
        this.options.url = item.getStateAs(StringType.class).toString();
    }

    public Webview(Item item, Map<String, Object> entityConfig) {
        this(item);
        options = new WebviewOptions(entityConfig);
        this.options.url = item.getStateAs(StringType.class).toString();
    }

    public Webview(MappingBase mappingBase) {
        this(mappingBase.mappedItem().getItem(), mappingBase.mappedMetadata().getEntityConfiguration());
    }

    public Webview(String id) {
        this();
        this.entityId = id;

        if (id.equalsIgnoreCase(WEBVIEW_ID)) {
            buildOhSetupView();
        }
    }

    public Webview(String id, String name, WebviewOptions options) {
        this(id);
        this.name.putAll(Utils.setLanguageText(name));
        this.options = options;
    }

    private void buildOhSetupView() {
        this.name.putAll(Utils.setLanguageText(WEBVIEW_NAME));
        options.url = "http://" + UcIntegrationServiceContext.getOpenhabAddress() + INTEGRATION_SETTINGS_REMOTE_PATH;
        options.backgroundColor = "#111111";
        options.zoom = 100;
        options.buttons = new HashMap<>();
        options.buttons.put(RemoteButtons.BACK, new ButtonDefinition(ButtonFunction.BACK_OR_CLOSE));
        options.buttons.put(RemoteButtons.PLAY, new ButtonDefinition(ButtonFunction.TOGGLE_NAVIGATION));
        options.buttons.put(RemoteButtons.CHANNEL_UP, new ButtonDefinition(ButtonFunction.SCROLL_UP));
        options.buttons.put(RemoteButtons.CHANNEL_DOWN, new ButtonDefinition(ButtonFunction.SCROLL_DOWN));
        options.buttons.put(RemoteButtons.DPAD_UP, new ButtonDefinition(ButtonFunction.FOCUS_PREVIOUS));
        options.buttons.put(RemoteButtons.DPAD_DOWN, new ButtonDefinition(ButtonFunction.FOCUS_NEXT));
    }
}
