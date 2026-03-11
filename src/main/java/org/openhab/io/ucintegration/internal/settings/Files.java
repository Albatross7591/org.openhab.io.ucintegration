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
package org.openhab.io.ucintegration.internal.settings;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_PATH;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Optional;

import javax.servlet.http.HttpServletResponse;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.UcIntegrationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * class the servers files
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Files {
    private static final Logger LOGGER = LoggerFactory.getLogger(Files.class);
    private static final ClassLoader CLASS_LOADER = Objects.requireNonNull(UcIntegrationService.class.getClassLoader());

    public static void serveFontFile(String file, HttpServletResponse response) {
        LOGGER.trace("Read Font from {}", file);
        file = file.replace(INTEGRATION_SETTINGS_PATH + "/", "");
        final String ext = file.substring(file.lastIndexOf('.') + 1);
        switch (ext) {
            case "ttf":
                response.setContentType("font/ttf");
                break;
            case "woff":
                response.setContentType("font/woff");
                break;
            case "woff2":
                response.setContentType("font/woff2");
                break;
            default:
                break;
        }
        try {
            serveFile(file, response);
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("Settings manager: Unable to read {} from bundle resources!", file, e);
        }
    }

    public static void serveImageFile(String file, HttpServletResponse response) {
        LOGGER.trace("Read Image from {}", file);
        file = file.replace(INTEGRATION_SETTINGS_PATH + "/", "");
        final String ext = file.substring(file.lastIndexOf('.') + 1);
        switch (ext) {
            case "gif":
                response.setContentType("image/gif");
                break;
            case "png":
                response.setContentType("image/png");
                break;
            case "svg":
                response.setContentType("image/svg+xml");
                break;
            case "jpg":
            case "jpeg":
                response.setContentType("image/jpeg");
                break;
            default:
                break;
        }

        try {
            serveFile(file, response);
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("Settings manager: Unable to read {} from bundle resources!", file, e);
        }
    }

    public static void serveCssFile(String file, HttpServletResponse response) {
        LOGGER.trace("Read CSS from {}", file);
        file = file.replace(INTEGRATION_SETTINGS_PATH + "/", "");
        response.setContentType("text/css");
        try {
            serveFile(file, response);
        } catch (Exception e) {
            LOGGER.warn("Settings manager: Unable to read {} from bundle resources!", file, e);
        }
    }

    public static void serveScriptFile(String file, HttpServletResponse response) {
        LOGGER.trace("Read script from {}", file);
        file = file.replace(INTEGRATION_SETTINGS_PATH + "/", "");
        response.setContentType("text/javascript");
        try {
            serveFile(file, response);
        } catch (Exception e) {
            LOGGER.warn("Settings manager: Unable to read {} from bundle resources!", file, e);
        }
    }

    private static void serveFile(String file, HttpServletResponse response) throws IOException {
        final Optional<InputStream> inputStream = Optional.ofNullable(CLASS_LOADER.getResourceAsStream(file));
        if (inputStream.isPresent()) {
            inputStream.get().transferTo(response.getOutputStream());
            inputStream.get().close();
        }
    }
}
