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
package org.openhab.io.ucintegration.internal.settings.data;

import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * parameters used in post data by integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class HttpPostParameters {
    public static final String ACTION = "action";
    public static final String ACTIVE_VIEW = "activeview";
    public static final String CONFIG_TYPE = "configtype";
    public static final String ITEM_ID = "metadataitemid";
    public static final String METADATA_CONFIG_TYPE = "metadataconfigtype";
    public static final String CUSTOM_NAME = "customname";
    public static final String ENTITY_TYPE_ID = "entitytypeid";
    public static final String DEVICE_CLASS_ID = "deviceclassid";
    public static final String MEDIA_CLASS_ID = "mediaclassid";
    public static final String FEATURE = "feature";
    public static final String SELECTED_OPTION = "selectedoption";
    public static final String FEATURE_VALUE_ID = "featurevalueid";
    public static final String DISPLAY_MODE = "display_mode";

    public static final Set<String> allFields() {
        return Set.of(ACTION, ACTIVE_VIEW, CONFIG_TYPE, METADATA_CONFIG_TYPE, ITEM_ID, CUSTOM_NAME, ENTITY_TYPE_ID,
                DEVICE_CLASS_ID, MEDIA_CLASS_ID, FEATURE, FEATURE_VALUE_ID, SELECTED_OPTION);
    }
}
