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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.remote.RemoteButtons;
import org.openhab.io.ucintegration.internal.uc.entity.webview.button.ButtonDefinition;

import com.google.gson.annotations.SerializedName;

/**
 * extra config option for webview entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class WebviewOptions {
    public String url = "";

    public @Nullable WebviewOptionsAuthentication auth;

    public @Nullable WebviewOptionsTls tls;

    // cookie settings webview not implemented
    public @Nullable List<WebviewOptionsCookies> cookies;// = new ArrayList<>();

    public @Nullable Integer zoom;

    @SerializedName("background_color")
    public @Nullable String backgroundColor;

    @SerializedName("user_agent")
    public @Nullable String userAgent;

    @SerializedName("show_navigation")
    public @Nullable Boolean showNavigation;

    @SerializedName("reload_interval")
    public @Nullable Integer reloadInterval;

    @SerializedName("device_api")
    public @Nullable Boolean deviceApi;

    public @Nullable HashMap<RemoteButtons, ButtonDefinition> buttons;

    public WebviewOptions() {
    }

    public WebviewOptions(Map<String, Object> entityConfig) {

        Optional.ofNullable(entityConfig.get(WebviewOption.URL)).ifPresent(u -> url = u.toString());
        auth = new WebviewOptionsAuthentication(entityConfig);
        if (entityConfig.containsKey(WebviewOption.Tls.CERTIFICATE_SHA256)
                || entityConfig.containsKey(WebviewOption.Tls.ALLOW_INVALID_CERTIFICATE)) {
            tls = new WebviewOptionsTls(entityConfig);
        }

        Optional.ofNullable(entityConfig.get(WebviewOption.ZOOM)).ifPresent(z -> zoom = Integer.valueOf(z.toString()));
        Optional.ofNullable(entityConfig.get(WebviewOption.BACKGROUND_COLOR))
                .ifPresent(b -> backgroundColor = b.toString());
        Optional.ofNullable(entityConfig.get(WebviewOption.USER_AGENT)).ifPresent(u -> userAgent = u.toString());
        Optional.ofNullable(entityConfig.get(WebviewOption.SHOW_NAVIGATION))
                .ifPresent(s -> showNavigation = Boolean.valueOf(s.toString()));
        Optional.ofNullable(entityConfig.get(WebviewOption.RELOAD_INTERVAL))
                .ifPresent(r -> reloadInterval = Integer.valueOf(r.toString()));
        Optional.ofNullable(entityConfig.get(WebviewOption.DEVICE_API))
                .ifPresent(d -> showNavigation = Boolean.valueOf(d.toString()));
    }
}
