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
package org.openhab.io.ucintegration.internal.setup.request;

import java.util.HashMap;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.setup.dto.SetupAction;

/**
 * User confirmation for setup action
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UserConfirmation implements SetupAction {
    public HashMap<String, String> title = new HashMap<>();
    public @Nullable HashMap<String, String> header = new HashMap<>();
    public @Nullable String image;
    public @Nullable HashMap<String, String> footer = new HashMap<>();
}
