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
package org.openhab.io.ucintegration.internal.openhab.metadata;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Metadata;
import org.openhab.core.items.MetadataKey;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;

/**
 * This class contains openHAB metadata data
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MetadataData {
    private Metadata metadata;
    private Map<String, Object> config = new HashMap<String, Object>();
    public String key = "";
    public String namespace = "";
    public String value = "";
    public String[] values = new String[0];

    public MetadataData() {
        metadata = new Metadata(new MetadataKey("empty", "empty"), value, config);
    }

    public MetadataData(Metadata metadata) {
        this.metadata = metadata;
        namespace = metadata.getUID().getNamespace();
        key = metadata.getUID().getAsString();
        values = metadata.getValue().split(",");
        value = values[0];
        config = metadata.getConfiguration();
    }

    public Metadata getMetadata() {
        return metadata;
    }

    public EntityType getEntityType() {
        if (value.equals(MetadataParameterNames.Values.GROUP) || value.equals(MetadataParameterNames.Values.MEMBER)) {
            return EntityType.parse(getConfigSetting(MetadataParameterNames.ConfigKeys.TYPE));
        } else if (value.equals(MetadataParameterNames.Values.ERROR)
                || value.equals(MetadataParameterNames.Values.EXCLUDE)) {
            return EntityType.OTHER;
        } else {
            return EntityType.parse(value);
        }
    }

    public @Nullable String getConfigSetting(Object key) {
        Optional<Object> setting = Optional.ofNullable(config.get(key.toString()));
        return setting.isPresent() ? setting.get().toString() : null;
    }

    public Map<String, Object> getEntityConfiguration() {
        return config.entrySet().stream()
                .filter(e -> !e.getKey().equals(MetadataParameterNames.ConfigKeys.TYPE)
                        && !e.getKey().equals(MetadataParameterNames.ConfigKeys.NAME)
                        && !e.getKey().equals(MetadataParameterNames.ConfigKeys.FEATURES)
                        && !e.getKey().equals(MetadataParameterNames.ConfigKeys.DEVICE))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public Boolean hasConfigSetting(Object key) {
        return config.containsKey(key.toString());
    }
}
