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
package org.openhab.io.ucintegration.internal.uc.message.event;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.setup.dto.SettingsPage;
import org.openhab.io.ucintegration.internal.setup.dto.SetupAction.SetupError;
import org.openhab.io.ucintegration.internal.setup.dto.SetupAction.SetupEventType;
import org.openhab.io.ucintegration.internal.setup.dto.SetupAction.SetupState;
import org.openhab.io.ucintegration.internal.setup.request.UserConfirmation;

import com.google.gson.annotations.SerializedName;

/**
 * Emitted for all driver setup flow state changes
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class DriverSetupChange extends EventBase {
    public DriverSetupChange() {
        msg = EventMessage.DRIVER_SETUP_CHANGE;
        cat = EventCategory.DEVICE;
    }

    public DriverSetupChange(SetupEventType event) {
        this();
        msgData.eventType = event;
        if (event.equals(SetupEventType.STOP)) {
            msgData.state = SetupState.OK;
        }
    }

    public DriverSetupChange(RequireUserAction userAction) {
        this();
        msgData.eventType = SetupEventType.SETUP;
        msgData.state = SetupState.WAIT_USER_ACTION;
        msgData.requireUserAction = userAction;
    }

    public DriverSetupChange(SetupError error) {
        this();
        msgData.eventType = SetupEventType.STOP;
        msgData.state = SetupState.ERROR;
        msgData.error = error;
    }

    @SerializedName("msg_data")
    public DriverSetupChangeData msgData = new DriverSetupChangeData();

    public class DriverSetupChangeData {
        @SerializedName("event_type")
        public SetupEventType eventType = SetupEventType.START;
        public SetupState state = SetupState.SETUP;
        public @Nullable SetupError error;
        @SerializedName("require_user_action")
        public @Nullable RequireUserAction requireUserAction;
    }

    public class RequireUserAction {
        public @Nullable SettingsPage input;
        public @Nullable UserConfirmation confirmation;
    }
}
