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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;

/**
 * The {@link UcIntegrationServiceConstants} class defines common constants, which are
 * used across the whole service.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MetadataParameterNames {

    public static final String NAMESPACE_DEFAULT = "UcIntegration";
    public static final String NAMESPACE_UNIT = "unit";
    public static final String NAMESPACE_SEMANTICS = "semantics";

    public class Values {
        public final static String EXCLUDE = MetadataValues.EXCLUDE.toString();
        public final static String GROUP = MetadataValues.GROUP.toString();
        public final static String MEMBER = MetadataValues.MEMBER.toString();
        public final static String ERROR = MetadataValues.ERROR.toString();
    }

    public class ConfigKeys {
        public final static String TYPE = MetadataConfigKeys.TYPE.toString();
        public final static String NAME = MetadataConfigKeys.NAME.toString();
        public final static String FEATURES = MetadataConfigKeys.FEATURES.toString();
        public final static String SELECTED_OPTIONS = MetadataConfigKeys.SELECTED_OPTIONS.toString();
        public final static String DEVICE = MetadataConfigKeys.DEVICE_CLASS.toString();
        public final static String OPTION_COMMAND = MetadataConfigKeys.COMMAND.toString();
        public final static String OPTION_COMMANDS = MetadataConfigKeys.COMMANDS.toString();
        public final static String COMMAND_PREFIX = MetadataConfigKeys.COMMAND_PREFIX.toString();
        public final static String TRESHOLD = MetadataConfigKeys.TRESHOLD.toString();
        public final static String INVERT = MetadataConfigKeys.INVERT.toString();
        public final static String OPEN_VALUE = MetadataConfigKeys.OPEN_VALUE.toString();
        public final static String CLOSE_VALUE = MetadataConfigKeys.CLOSE_VALUE.toString();
        public final static String OPTIONS = MetadataConfigKeys.OPTIONS.toString();
        public final static String MEDIA_CLASS = MetadataConfigKeys.MEDIA_CLASS.toString();
        public final static String MEDIA_TYPE = MetadataConfigKeys.MEDIA_TYPE.toString();
    }

    public class TypeNames {
        public final static String BUTTON = EntityType.BUTTON.toString();
        public final static String CLIMATE = EntityType.CLIMATE.toString();
        public final static String COVER = EntityType.COVER.toString();
        public final static String IR_EMITTER = EntityType.IR_EMITTER.toString();
        public final static String LIGHT = EntityType.LIGHT.toString();
        public final static String MEDIAPLAYER = EntityType.MEDIA_PLAYER.toString();
        public final static String NUMBER = EntityType.NUMBER.toString();
        public final static String REMOTE = EntityType.REMOTE.toString();
        public final static String SELECT = EntityType.SELECT.toString();
        public final static String SENSOR = EntityType.SENSOR.toString();
        public final static String SWITCH = EntityType.SWITCH.toString();
        public final static String VOICE_ASSISTANT = EntityType.VOICE_ASSISTANT.toString();
        public final static String WEBVIEW = EntityType.WEBVIEW.toString();
    }
}
