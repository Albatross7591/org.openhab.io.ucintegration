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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.HTTP_PROTOCOL;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_VOICE_PATH;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;

import com.google.gson.annotations.SerializedName;

/**
 * Voice assistant speech response
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class AssistantSpeechResponse extends AssistantEventData {
    public String url = "";
    @SerializedName("mime_type")
    public String mimeType = "";

    public AssistantSpeechResponse(Long resultId) {
        url = String.format("%s://%s/%s/%s.mp3", HTTP_PROTOCOL, UcIntegrationServiceContext.getOpenhabAddress(),
                INTEGRATION_VOICE_PATH, resultId.toString());
        mimeType = "audio/mpeg";
    }
}
