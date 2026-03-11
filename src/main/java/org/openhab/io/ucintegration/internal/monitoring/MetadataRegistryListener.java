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

package org.openhab.io.ucintegration.internal.monitoring;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.common.registry.RegistryChangeListener;
import org.openhab.core.items.Metadata;
import org.openhab.io.ucintegration.internal.config.ConfigStore;

/**
 * Listens to the MetadataRegistry for metadata changes
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MetadataRegistryListener implements RegistryChangeListener<Metadata> {

    @Override
    public void added(Metadata metadata) {
        if (metadata.getUID().getNamespace().equals(ConfigStore.getNamespace())) {
            UpdateFunctions.processNewMetadata(metadata);
        }
    }

    @Override
    public void removed(Metadata metadata) {
        if (metadata.getUID().getNamespace().equals(ConfigStore.getNamespace())) {
            UpdateFunctions.processRemovedMetadata(metadata);
        }
    }

    @Override
    public void updated(Metadata oldMetadata, Metadata newMetadata) {
        if (oldMetadata.getUID().getNamespace().equals(ConfigStore.getNamespace())
                || newMetadata.getUID().getNamespace().equals(ConfigStore.getNamespace())) {
            UpdateFunctions.processUpdatedMetadata(oldMetadata, newMetadata);
        }
    }
}
