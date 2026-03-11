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
package org.openhab.io.ucintegration.internal.uc.entity.remote;

import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.entity.remote.button.RemoteButton;
import org.openhab.io.ucintegration.internal.uc.entity.remote.ui.Ui;

import com.google.gson.annotations.SerializedName;

/**
 * Entity Button (serialize/deserialize json use only)
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class RemoteOptions {
    @SerializedName("simple_commands")
    public @Nullable Set<String> simpleCommands;

    @SerializedName("button_mapping")
    public @Nullable Set<RemoteButton> buttonMapping;

    // not used (yet) so not defined
    @SerializedName("user_interface")
    public @Nullable Ui userInterface;

    public RemoteOptions() {
    }

    public RemoteOptions(Set<String> simpleCommands) {
        setSimpleCommands(simpleCommands);
    }

    private void setSimpleCommands(Set<String> simpleCommands) {
        this.simpleCommands = simpleCommands;
    }
}
