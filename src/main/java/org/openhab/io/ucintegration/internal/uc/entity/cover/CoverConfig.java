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
package org.openhab.io.ucintegration.internal.uc.entity.cover;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.DEFAULT_VALUE_CLOSE;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.DEFAULT_VALUE_OPEN;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.DEFAULT_VALUE_TRESHOLD;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.types.StateDescription;
import org.openhab.io.ucintegration.internal.mapping.MappingData;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataConfigKeys;

/**
 * metadata config for cover entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class CoverConfig {
    public static final String TRESHOLD = MetadataConfigKeys.TRESHOLD.toString();
    public static final String INVERT = MetadataConfigKeys.INVERT.toString();
    public static final String OPEN_VALUE = MetadataConfigKeys.OPEN_VALUE.toString();
    public static final String CLOSE_VALUE = MetadataConfigKeys.CLOSE_VALUE.toString();

    public Boolean invert = false;
    public Integer openValue = DEFAULT_VALUE_OPEN;
    public Integer closeValue = DEFAULT_VALUE_CLOSE;
    public Integer tresholdValue = DEFAULT_VALUE_TRESHOLD;

    public CoverConfig() {
    }

    public CoverConfig(MappingData mappingData) {
        invert = Boolean.valueOf(mappingData.mappedMetadata().getConfigSettingOrDefault(INVERT, "false"));
        final StateDescription itemStateDescription = mappingData.mappedItem().getItemStateDescription();

        if (mappingData.mappedMetadata().hasConfigSetting(OPEN_VALUE)) {
            openValue = Integer.valueOf(
                    mappingData.mappedMetadata().getConfigSettingOrDefault(OPEN_VALUE, DEFAULT_VALUE_OPEN.toString()));
        } else if (Objects.nonNull(itemStateDescription) && Objects.nonNull(itemStateDescription.getMaximum())) {
            openValue = Objects.requireNonNull(itemStateDescription.getMaximum()).intValueExact();
        }

        if (mappingData.mappedMetadata().hasConfigSetting(CLOSE_VALUE)) {
            closeValue = Integer.valueOf(mappingData.mappedMetadata().getConfigSettingOrDefault(CLOSE_VALUE,
                    DEFAULT_VALUE_CLOSE.toString()));
        } else if (Objects.nonNull(itemStateDescription) && Objects.nonNull(itemStateDescription.getMinimum())) {
            closeValue = Objects.requireNonNull(itemStateDescription.getMinimum()).intValueExact();
        }

        if (mappingData.mappedMetadata().hasConfigSetting(TRESHOLD)) {
            tresholdValue = Integer.valueOf(mappingData.mappedMetadata().getConfigSettingOrDefault(TRESHOLD,
                    DEFAULT_VALUE_TRESHOLD.toString()));
        }
    }
}
