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

public class WebviewOptionsTls {

    @SerializedName("certificate_sha256")
    public @Nullable String certificateSha256;

    @SerializedName("allow_invalid_certificate")
    public Boolean allowInvalidCertificate = false;

    public WebviewOptionsTls(Map<String, Object> entityConfig) {
        Optional.ofNullable(entityConfig.get(WebviewOption.Tls.CERTIFICATE_SHA256))
                .ifPresent(c -> certificateSha256 = c.toString());
        Optional.ofNullable(entityConfig.get(WebviewOption.Tls.ALLOW_INVALID_CERTIFICATE))
                .ifPresent(a -> allowInvalidCertificate = Boolean.valueOf(a.toString()));
    }
}
