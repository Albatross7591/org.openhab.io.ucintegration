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
package org.openhab.io.ucintegration.internal.uc.entity.light;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.KELVIN_TEMPERATURE_MAX;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.KELVIN_TEMPERATURE_MIN;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.types.StateDescription;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataConfigKeys;

/**
 * metadata config for light entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class LightConfig {

    public static final String COLOR_TEMP_MIN = MetadataConfigKeys.MIN_VALUE.toString();
    public static final String COLOR_TEMP_MAX = MetadataConfigKeys.MAX_VALUE.toString();

    public static final String OPEN_VALUE = MetadataConfigKeys.OPEN_VALUE.toString();
    public static final String CLOSE_VALUE = MetadataConfigKeys.CLOSE_VALUE.toString();

    public Double colorTemperatureMin = KELVIN_TEMPERATURE_MIN;
    public Double colorTemperatureMax = KELVIN_TEMPERATURE_MAX;

    public LightConfig() {
    }

    public LightConfig(MappingData mappingData) {
        final StateDescription itemStateDescription = mappingData.mappedItem().getItemStateDescription();

        if (mappingData.mappedMetadata().hasConfigSetting(COLOR_TEMP_MIN)) {
            colorTemperatureMin = Double.valueOf(mappingData.mappedMetadata().getConfigSettingOrDefault(COLOR_TEMP_MIN,
                    KELVIN_TEMPERATURE_MIN.toString()));
        } else if (Objects.nonNull(itemStateDescription) && Objects.nonNull(itemStateDescription.getMinimum())) {
            colorTemperatureMin = Objects.requireNonNull(itemStateDescription.getMinimum()).doubleValue();
        }

        if (mappingData.mappedMetadata().hasConfigSetting(COLOR_TEMP_MAX)) {
            colorTemperatureMax = Double.valueOf(mappingData.mappedMetadata().getConfigSettingOrDefault(COLOR_TEMP_MAX,
                    KELVIN_TEMPERATURE_MAX.toString()));
        } else if (Objects.nonNull(itemStateDescription) && Objects.nonNull(itemStateDescription.getMaximum())) {
            colorTemperatureMax = Objects.requireNonNull(itemStateDescription.getMaximum()).doubleValue();
        }
    }
}
