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

import java.util.Map;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

/**
 * extra config option for webview entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class WebviewOptionsAuthentication {

    public AuthenticationMethod type = AuthenticationMethod.NONE;

    public @Nullable String username;

    public @Nullable String password;

    public @Nullable String token;

    @SerializedName("header_name")
    public @Nullable String headerName;

    @SerializedName("header_value")
    public @Nullable String headerValue;

    public WebviewOptionsAuthentication(Map<String, Object> entityConfig) {
        Optional.ofNullable(entityConfig.get(WebviewOption.Authentication.METHOD))
                .ifPresent(t -> type = AuthenticationMethod.parse(t.toString()));
        Optional.ofNullable(entityConfig.get(WebviewOption.Authentication.USERNAME))
                .ifPresent(u -> username = u.toString());
        Optional.ofNullable(entityConfig.get(WebviewOption.Authentication.PASSWORD))
                .ifPresent(p -> password = p.toString());
        Optional.ofNullable(entityConfig.get(WebviewOption.Authentication.TOKEN)).ifPresent(t -> token = t.toString());
        Optional.ofNullable(entityConfig.get(WebviewOption.Authentication.HEADER_NAME))
                .ifPresent(h -> headerName = h.toString());
        Optional.ofNullable(entityConfig.get(WebviewOption.Authentication.HEADER_VALUE))
                .ifPresent(h -> headerValue = h.toString());
    }
}
