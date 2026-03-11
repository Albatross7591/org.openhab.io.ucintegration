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
package org.openhab.io.ucintegration.internal.setup.event;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.message.event.EventBase;

import com.google.gson.annotations.SerializedName;

/**
 * If the user aborts the setup process, the UC Remote sends this event.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class AbortDriverSetup extends EventBase {

    public AbortDriverSetup() {
        msg = "abort_driver_setup";
        cat = "DEVICE";
    }

    @SerializedName("msg_data")
    public AbortDriverSetupData msgData = new AbortDriverSetupData();

    public class AbortDriverSetupData {
        public AbortDriverSetupError error = AbortDriverSetupError.NONE;
    }

    public enum AbortDriverSetupError {
        NONE,
        NOT_FOUND,
        CONNECTION_REFUSED,
        AUTHORIZATION_ERROR,
        TIMEOUT,
        OTHER
    }
}
