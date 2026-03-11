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
package org.openhab.io.ucintegration.internal.mapping;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Metadata;
import org.openhab.core.items.MetadataKey;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataParameterNames;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataTypeNames;
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * This class contains openHAB item metadata used in the integration
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MappingMetadata {
    private MetadataData metadata = new MetadataData();
    private Map<String, Object> config = new HashMap<String, Object>();

    public MappingMetadata(@Nullable Metadata data) {
        if (Objects.nonNull(data)) {
            config = data.getConfiguration();
            metadata = new MetadataData(data);
        }
    }

    public Metadata getMetadata() {
        return metadata.getMetadata();
    }

    public @Nullable String getConfigSetting(Object key) {
        Optional<Object> setting = Optional.ofNullable(config.get(key));
        return setting.isPresent() ? setting.get().toString() : null;
    }

    public String getConfigSettingOrDefault(Object key, String defaultSetting) {
        return Optional.ofNullable(config.get(key)).orElseGet(() -> defaultSetting).toString();
    }

    public String getDeviceClass() {
        return getConfigSettingOrDefault(MetadataParameterNames.ConfigKeys.DEVICE, "");
    }

    public String getEntityName() {
        return getConfigSettingOrDefault(MetadataParameterNames.ConfigKeys.NAME, "");
    }

    public MetadataTypeNames getEntityType() {
        return metadata.getEntityType();
    }

    public EnumSet<EntityFeatures> getEntityFeatures() {
        EnumSet<EntityFeatures> foundFeatures = EnumSet.noneOf(EntityFeatures.class);
        Optional<String> features = Optional.ofNullable(getConfigSetting(MetadataParameterNames.ConfigKeys.FEATURES));

        if (!hasConfigSetting(MetadataParameterNames.ConfigKeys.FEATURES) || features.isEmpty()) {
            return foundFeatures;
        }

        for (String string : features.get().split(",")) {
            EntityFeatures parsedFeature = EntityFeatures.parse(string);
            if (parsedFeature != EntityFeatures.NONE) {
                foundFeatures.add(parsedFeature);
            }
        }
        return foundFeatures;
    }

    public EnumSet<EntityAttributes> getEntityAttributes() {
        EnumSet<EntityAttributes> foundAttributes = EnumSet.noneOf(EntityAttributes.class);

        for (Map.Entry<String, Object> attribute : getEntityConfiguration().entrySet()) {
            final EntityAttributes parsedAttribute = EntityAttributes.parse(attribute.getKey());
            if (parsedAttribute != EntityAttributes.NONE) {
                foundAttributes.add(parsedAttribute);
            }
        }
        return foundAttributes;
    }

    public Map<String, Object> getEntityConfiguration() {
        return config.entrySet().stream()
                .filter(e -> !e.getKey().equals(MetadataParameterNames.ConfigKeys.TYPE)
                        && !e.getKey().equals(MetadataParameterNames.ConfigKeys.NAME)
                        && !e.getKey().equals(MetadataParameterNames.ConfigKeys.FEATURES)
                        && !e.getKey().equals(MetadataParameterNames.ConfigKeys.DEVICE))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public void setEntityType(String type) {
        metadata.value = type;
    }

    public Boolean isEntityTypeEmpty() {
        return metadata.value.isEmpty();
    }

    public Boolean isError() {
        return metadata.value.equalsIgnoreCase(MetadataParameterNames.Values.ERROR);
    }

    public Boolean isGroup() {
        return metadata.value.equalsIgnoreCase(MetadataParameterNames.Values.GROUP);
    }

    public Boolean isMember() {
        return metadata.value.equalsIgnoreCase(MetadataParameterNames.Values.MEMBER);
    }

    public Boolean isExcluded() {
        return metadata.value.equalsIgnoreCase(MetadataParameterNames.Values.EXCLUDE);
    }

    public Boolean isEntity() {
        return (!MetadataTypeNames.parse(metadata.value).equals(MetadataTypeNames.NONE));
    }

    public Boolean isButtonEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.BUTTON);
    }

    public Boolean isClimateEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.CLIMATE);
    }

    public Boolean isCoverEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.COVER);
    }

    public Boolean isIrEmitterEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.IR_EMITTER);
    }

    public Boolean isLightEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.LIGHT);
    }

    public Boolean isMediaplayerEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.MEDIAPLAYER);
    }

    public Boolean isRemoteEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.REMOTE);
    }

    public Boolean isSelectEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.SELECT);
    }

    public Boolean isSensorEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.SENSOR);
    }

    public Boolean isSwitchEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.SWITCH);
    }

    public Boolean isVoiceAssistantEntity() {
        return metadata.getEntityType().equals(MetadataTypeNames.VOICE_ASSISTANT);
    }

    public Boolean hasMetadata() {
        return !(metadata.namespace.isEmpty());
    }

    public Boolean hasAttribute(EntityAttributes attribute) {
        return getEntityAttributes().contains(attribute);
    }

    public Boolean hasAttributes() {
        return (!getEntityAttributes().isEmpty());
    }

    public Boolean hasConfigSetting(Object key) {
        return config.containsKey(key);
    }

    public Boolean hasConfigSettings() {
        return (!getEntityConfiguration().isEmpty());
    }

    public Boolean hasDeviceClass() {
        return (!Utils.isNullOrEmpty(getConfigSetting(MetadataParameterNames.ConfigKeys.DEVICE)));
    }

    public Boolean hasEntityName() {
        return (!getEntityName().isEmpty());
    }

    public Boolean hasEntityType() {
        return (!metadata.value.isEmpty());
    }

    public Boolean hasFeature(EntityFeatures feature) {
        return getEntityFeatures().contains(feature);
    }

    public Boolean hasFeatures() {
        return (!getEntityFeatures().isEmpty());
    }

    public class MetadataData {
        private Metadata metadata;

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
        }

        public Metadata getMetadata() {
            return metadata;
        }

        public MetadataTypeNames getEntityType() {
            if (value.equals(MetadataParameterNames.Values.GROUP)
                    || value.equals(MetadataParameterNames.Values.MEMBER)) {
                return MetadataTypeNames.parse(getConfigSetting(MetadataParameterNames.ConfigKeys.TYPE));
            } else if (value.equals(MetadataParameterNames.Values.ERROR)
                    || value.equals(MetadataParameterNames.Values.EXCLUDE)) {
                return MetadataTypeNames.NONE;
            } else {
                return MetadataTypeNames.parse(value);
            }
        }
    }
}
