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
package org.openhab.io.ucintegration.internal.uc.entity.webview.button;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * extra config option for webview entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class ButtonDefinition {

    public ButtonAction action = ButtonAction.PASS;

    public @Nullable ButtonFunction function;

    public @Nullable ButtonKey key;

    public ButtonDefinition() {
    }

    public ButtonDefinition(ButtonFunction function) {
        this.action = ButtonAction.FUNCTION;
        this.function = function;
    }

    public ButtonDefinition(ButtonKey key) {
        this.action = ButtonAction.KEY;
        this.key = key;
    }
}
