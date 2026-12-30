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
import org.openhab.io.ucintegration.internal.uc.entity.EntityOptions;

/**
 * options for webview entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class WebviewOption {
    public static final String URL = EntityOptions.URL.toString();

    public static class Authentication {
        public static final String METHOD = EntityOptions.METHOD.toString();
        public static final String USERNAME = EntityOptions.USERNAME.toString();
        public static final String PASSWORD = EntityOptions.PASSWORD.toString();
        public static final String TOKEN = EntityOptions.TOKEN.toString();
        public static final String HEADER_NAME = EntityOptions.HEADER_NAME.toString();
        public static final String HEADER_VALUE = EntityOptions.HEADER_VALUE.toString();
    }

    public static class Tls {
        public static final String CERTIFICATE_SHA256 = EntityOptions.CERTIFICATE_SHA256.toString();
        public static final String ALLOW_INVALID_CERTIFICATE = EntityOptions.USERNAME.toString();
    }

    /*
     * cookie settings webview not implemented
     * public class WebviewOptionsCookies {
     * public static final String NAME = EntityOptions.NAME.toString();
     * public static final String VALUE = EntityOptions.VALUE.toString();
     * public static final String DOMAIN = EntityOptions.DOMAIN.toString();
     * public static final String PATH = EntityOptions.PATH.toString();
     * public static final String SECURE = EntityOptions.SECURE.toString();
     * public static final String HTTP_ONLY = EntityOptions.HTTP_ONLY.toString();
     * public static final String EXPIRES = EntityOptions.EXPIRES.toString();
     * }
     */
    public static final String ZOOM = EntityOptions.ZOOM.toString();
    public static final String BACKGROUND_COLOR = EntityOptions.BACKGROUND_COLOR.toString();
    public static final String USER_AGENT = EntityOptions.USER_AGENT.toString();
    public static final String SHOW_NAVIGATION = EntityOptions.SHOW_NAVIGATION.toString();
    public static final String RELOAD_INTERVAL = EntityOptions.RELOAD_INTERVAL.toString();
    public static final String DEVICE_API = EntityOptions.DEVICE_API.toString();
}
