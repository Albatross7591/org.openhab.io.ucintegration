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
package org.openhab.io.ucintegration.internal.uc.entity.remote.button;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

/**
 * command for button on remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RemoteButtonCommand {
    @SerializedName("cmd_id")
    public String cmdId = "";
    public @Nullable RemoteButtonCommandParams params;

    public RemoteButtonCommand() {
    }

    public RemoteButtonCommand(String cmdId) {
        this.cmdId = cmdId;
    }

    public RemoteButtonCommand(String cmdId, RemoteButtonCommandParams params) {
        this(cmdId);
        this.params = params;
    }
}
