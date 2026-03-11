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

package org.openhab.io.ucintegration.internal.monitoring.payload;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;

/**
 * Data from item state change event
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class PayloadItemStateChange extends PayloadBase {
    public String oldType = "";
    public String oldValue = "";

    public PayloadItemStateChange(String json) {
        super(json);
        PayloadItemStateChange payload = JsonFunctions.fromJson(json, PayloadItemStateChange.class);
        this.oldType = payload.oldType;
        this.oldValue = payload.oldValue;
    }
}
