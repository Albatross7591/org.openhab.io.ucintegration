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
package org.openhab.io.ucintegration.internal.uc.message.response;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.io.ucintegration.internal.uc.message.ErrorMessage;
import org.openhab.io.ucintegration.internal.uc.message.request.RequestBase;

import com.google.gson.annotations.SerializedName;

/**
 * Result response to remote
 * Reponse to {@link EntityCommandRequest}.
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ResultResponse extends ResponseBase {
    @SerializedName("msg_data")
    public @Nullable ErrorMessage msgData;

    public ResultResponse() {
        msg = ResponseMessage.RESULT;
    }

    public ResultResponse(RequestBase request) {
        this();
        reqId = request.id;
    }
}
