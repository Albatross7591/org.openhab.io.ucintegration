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
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.items.Metadata;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataData;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataFunctions;
import org.openhab.io.ucintegration.internal.openhab.metadata.MetadataParameterNames;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityAttributes;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * This class contains openHAB item metadata used in the integration
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class MappingMetadata {
    private MetadataData metadata = new MetadataData();

    public MappingMetadata(@Nullable Metadata data) {
        if (Objects.nonNull(data)) {
            metadata = new MetadataData(data);
        }
    }

    public MappingMetadata(String idOrName) {
        Metadata data = MetadataFunctions.getMetadataItemIntegrationData(idOrName);
        if (Objects.nonNull(data)) {
            metadata = new MetadataData(data);
        }
    }

    public MappingMetadata(Item item) {
        Metadata data = MetadataFunctions.getMetadataItemIntegrationData(item);
        if (Objects.nonNull(data)) {
            metadata = new MetadataData(data);
        }
    }

    public MappingMetadata(Entity entity) {
        Metadata data = MetadataFunctions.getMetadataItemIntegrationData(entity.entityId);
        if (Objects.nonNull(data)) {
            metadata = new MetadataData(data);
        }
    }

    public Metadata getMetadata() {
        return metadata.getMetadata();
    }

    public @Nullable String getConfigSetting(Object key) {
        Optional<Object> setting = Optional.ofNullable(metadata.getConfigSetting(key));
        return setting.isPresent() ? setting.get().toString() : null;
    }

    public String getConfigSettingOrDefault(Object key, String defaultSetting) {
        return Optional.ofNullable(metadata.getConfigSetting(key)).orElseGet(() -> defaultSetting).toString();
    }

    public Integer getConfigSettingOrDefault(Object key, Integer defaultSetting) {
        return Integer.valueOf(getConfigSettingOrDefault(key, defaultSetting.toString()));
    }

    public String getDeviceClass() {
        return getConfigSettingOrDefault(MetadataParameterNames.ConfigKeys.DEVICE, "");
    }

    public String getEntityName() {
        return getConfigSettingOrDefault(MetadataParameterNames.ConfigKeys.NAME, "");
    }

    public EntityType getEntityType() {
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
        return metadata.getEntityConfiguration();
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
        return (!EntityType.parse(metadata.value).equals(EntityType.OTHER));
    }

    public Boolean isButtonEntity() {
        return metadata.getEntityType().equals(EntityType.BUTTON);
    }

    public Boolean isClimateEntity() {
        return metadata.getEntityType().equals(EntityType.CLIMATE);
    }

    public Boolean isCoverEntity() {
        return metadata.getEntityType().equals(EntityType.COVER);
    }

    public Boolean isIrEmitterEntity() {
        return metadata.getEntityType().equals(EntityType.IR_EMITTER);
    }

    public Boolean isLightEntity() {
        return metadata.getEntityType().equals(EntityType.LIGHT);
    }

    public Boolean isMediaplayerEntity() {
        return metadata.getEntityType().equals(EntityType.MEDIA_PLAYER);
    }

    public Boolean isNumberEntity() {
        return metadata.getEntityType().equals(EntityType.NUMBER);
    }

    public Boolean isRemoteEntity() {
        return metadata.getEntityType().equals(EntityType.REMOTE);
    }

    public Boolean isSelectEntity() {
        return metadata.getEntityType().equals(EntityType.SELECT);
    }

    public Boolean isSensorEntity() {
        return metadata.getEntityType().equals(EntityType.SENSOR);
    }

    public Boolean isSwitchEntity() {
        return metadata.getEntityType().equals(EntityType.SWITCH);
    }

    public Boolean isVoiceAssistantEntity() {
        return metadata.getEntityType().equals(EntityType.VOICE_ASSISTANT);
    }

    public Boolean isWebviewEntity() {
        return metadata.getEntityType().equals(EntityType.WEBVIEW);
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
        return metadata.hasConfigSetting(key);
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
}
