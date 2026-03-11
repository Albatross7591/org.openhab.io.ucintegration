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
        public final static String DEVICE = MetadataConfigKeys.DEVICE_CLASS.toString();
        public final static String OPTION_COMMAND = MetadataConfigKeys.COMMAND.toString();
        public final static String OPTION_COMMANDS = MetadataConfigKeys.COMMANDS.toString();
        public final static String COMMAND_PREFIX = MetadataConfigKeys.COMMAND_PREFIX.toString();
        public final static String TRESHOLD = MetadataConfigKeys.TRESHOLD.toString();
        public final static String INVERT = MetadataConfigKeys.INVERT.toString();
        public final static String OPEN_VALUE = MetadataConfigKeys.OPEN_VALUE.toString();
        public final static String CLOSE_VALUE = MetadataConfigKeys.CLOSE_VALUE.toString();
        public final static String OPTIONS = MetadataConfigKeys.OPTIONS.toString();
    }

    public class TypeNames {
        public final static String BUTTON = MetadataTypeNames.BUTTON.toString();
        public final static String CLIMATE = MetadataTypeNames.CLIMATE.toString();
        public final static String COVER = MetadataTypeNames.COVER.toString();
        public final static String IR_EMITTER = MetadataTypeNames.IR_EMITTER.toString();
        public final static String LIGHT = MetadataTypeNames.LIGHT.toString();
        public final static String MEDIAPLAYER = MetadataTypeNames.MEDIAPLAYER.toString();
        public final static String REMOTE = MetadataTypeNames.REMOTE.toString();
        public final static String SELECT = MetadataTypeNames.SELECT.toString();
        public final static String SENSOR = MetadataTypeNames.SENSOR.toString();
        public final static String SWITCH = MetadataTypeNames.SWITCH.toString();
    }
}
