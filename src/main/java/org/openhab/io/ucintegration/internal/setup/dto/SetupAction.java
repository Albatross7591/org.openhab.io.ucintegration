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
package org.openhab.io.ucintegration.internal.setup.dto;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.UppercaseEnum;

/**
 * Interface for setup actions
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public interface SetupAction {

    public enum SetupEventType {
        @UppercaseEnum
        START,
        @UppercaseEnum
        SETUP,
        @UppercaseEnum
        STOP
    }

    public enum SetupState {
        @UppercaseEnum
        SETUP,
        @UppercaseEnum
        WAIT_USER_ACTION,
        @UppercaseEnum
        OK,
        @UppercaseEnum
        ERROR
    }

    public enum SetupError {
        @UppercaseEnum
        NONE,
        @UppercaseEnum
        NOT_FOUND,
        @UppercaseEnum
        CONNECTION_REFUSED,
        @UppercaseEnum
        AUTHORIZATION_ERROR,
        @UppercaseEnum
        TIMEOUT,
        @UppercaseEnum
        OTHER
    }
}
