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
package org.openhab.io.ucintegration.internal.uc.entity;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * all options for entities
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum EntityOptions {
    TEMPERATURE_UNIT("temperature_unit"),
    TARGET_TEMPERATURE_STEP("target_temperature_step"),
    MAX_TEMPERATURE("max_temperature"),
    MIN_TEMPERATURE("min_temperature"),
    FAN_MODES("fan_modes"),
    PORTS("ports"),
    IR_FORMATS("ir_formats"),
    COLOR_TEMPERATURE_STEPS("color_temperature_steps"),
    SIMPLE_COMMANDS("simple_commands"),
    VOLUME_STEPS("volume_steps"),
    BUTTON_MAPPING("button_mapping"),
    USER_INTERFACE("user_interface"),
    CUSTOM_LABEL("custom_label"),
    CUSTOM_UNIT("custom_unit"),
    NATIVE_UNIT("native_unit"),
    DECIMALS("decimals"),
    MIN_VALUE("min_value"),
    MAX_VALUE("max_value"),
    READABLE("readable"),
    AUDIO_CFG("audio_cfg"),
    PROFILES("profiles"),
    PREFERRED_PROFILE("preferred_profile"),
    MIN("min"),
    MAX("max"),
    STEP("step"),
    UNIT("unit"),
    DISPLAY_MODE("display_mode"),

    URL("url"),
    METHOD("method"),
    USERNAME("username"),
    PASSWORD("password"),
    TOKEN("token"),
    HEADER_NAME("header_name"),
    HEADER_VALUE("header_value"),
    CERTIFICATE_SHA256("certificate_sha256"),
    ALLOW_INVALID_CERTIFICATE("allow_invalid_certificate"),
    // NAME("name"), // cookie settings webview not implemented
    // VALUE("value"), // cookie settings webview not implemented
    // DOMAIN("domain"), // cookie settings webview not implemented
    // PATH("path"), // cookie settings webview not implemented
    // SECURE("secure"), // cookie settings webview not implemented
    // HTTP_ONLY("http_only"), // cookie settings webview not implemented
    // EXPIRES("expires"), // cookie settings webview not implemented
    ZOOM("zoom"),
    BACKGROUND_COLOR("background_color"),
    USER_AGENT("user_agent"),
    SHOW_NAVIGATION("show_navigation"),
    RELOAD_INTERVAL("reload_interval"),
    DEVICE_API("device_api"),

    NONE("");

    private final String text;

    private EntityOptions(final String text) {
        this.text = text;
    }

    public static EntityOptions parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return NONE;
        }
        for (EntityOptions enm : EntityOptions.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }

        return NONE;
    }

    @Override
    public String toString() {
        return text;
    }
}
