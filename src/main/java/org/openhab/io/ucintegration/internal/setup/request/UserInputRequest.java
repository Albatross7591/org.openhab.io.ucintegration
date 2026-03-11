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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.setup.dto.Setting;
import org.openhab.io.ucintegration.internal.setup.dto.SetupAction;
import org.openhab.io.ucintegration.internal.uc.message.request.RequestBase;

/**
 * User input for setup action
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UserInputRequest extends RequestBase implements SetupAction {
    public HashMap<String, String> title = new HashMap<>();
    public List<Setting> settings = new ArrayList<>();
}
