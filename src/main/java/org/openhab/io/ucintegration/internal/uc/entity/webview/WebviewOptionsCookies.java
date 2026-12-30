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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

/**
 * extra config option for webview entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class WebviewOptionsCookies {
    // cookie settings webview not implemented
    public String name = "";

    public String value = "";

    public @Nullable String domain;

    public @Nullable String path;

    public @Nullable Boolean secure;

    @SerializedName("http_only")
    public @Nullable Boolean httpOnly;

    public @Nullable String expires;
}
