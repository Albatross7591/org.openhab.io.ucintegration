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
package org.openhab.io.ucintegration.internal.uc.message.dto;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.METADATA_DESCRIPTION;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.METADATA_DEVELOPER;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.METADATA_DRIVER_ID;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.METADATA_DRIVER_NAME;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.METADATA_DRIVER_VERSION;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.METADATA_RELEASE_DATE;

import java.time.LocalDate;
import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.setup.dto.SettingsPage;

import com.google.gson.annotations.SerializedName;

/**
 * Driver metadata class
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class DriverMetadata {

    public DriverMetadata() {
    }

    public DriverMetadata(Boolean enabled) {
        this.enabled = enabled;
    }

    public DriverMetadata(SettingsPage setupPage) {
        this.setupDataSchema = setupPage;
    }

    public DriverMetadata(Boolean enabled, SettingsPage setupPage) {
        this(enabled);
        this.setupDataSchema = setupPage;
    }

    @SerializedName("driver_id")
    public String driverId = METADATA_DRIVER_ID;

    public HashMap<String, String> name = METADATA_DRIVER_NAME;

    @SerializedName("driver_url")
    public @Nullable String driverUrl;

    @SerializedName("auth_method")
    public @Nullable String authMethod;

    public String version = METADATA_DRIVER_VERSION;

    @SerializedName("min_core_api")
    public @Nullable String minimalCoreApi;

    public String icon = "custom:openhab.png";

    public HashMap<String, String> description = METADATA_DESCRIPTION;

    public DriverDeveloper developer = new DriverDeveloper(METADATA_DEVELOPER);

    @SerializedName("home_page")
    public @Nullable String homePage;

    @SerializedName("device_discovery")
    public boolean deviceDiscovery = false;

    @SerializedName("setup_data_schema")
    public @Nullable SettingsPage setupDataSchema;// = new SettingsPage();

    @SerializedName("release_date")
    public LocalDate releaseDate = METADATA_RELEASE_DATE;

    public @Nullable Boolean enabled;
}
