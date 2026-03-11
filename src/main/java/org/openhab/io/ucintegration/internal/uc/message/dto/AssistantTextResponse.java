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
package org.openhab.io.ucintegration.internal.uc.message.dto;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * Voice assistant text response
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class AssistantTextResponse extends AssistantEventData {
    public boolean success = true;
    public String text = "";

    public AssistantTextResponse() {
    }

    public AssistantTextResponse(String text) {
        this.text = text;
    }
}
