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
import org.eclipse.jetty.http.HttpStatus;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.MessageBase;
import org.openhab.io.ucintegration.internal.uc.message.MessageKind;
import org.openhab.io.ucintegration.internal.uc.message.request.RequestBase;

import com.google.gson.annotations.SerializedName;

/**
 * Response base class (serialize/deserialize json use only)
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class ResponseBase extends MessageBase {
    @SerializedName("req_id")
    public Integer reqId = 0;
    public Integer code = HttpStatus.OK_200; // default OK response

    public ResponseBase() {
        kind = MessageKind.RESPONSE;
    }

    public ResponseBase(String messageJson) {
        super(messageJson);
        final ResponseBase message = JsonFunctions.fromJson(messageJson, ResponseBase.class);
        this.reqId = message.reqId;
        this.code = message.code;
        // this.msgData = message.msgData;
    }

    public ResponseBase(RequestBase request) {
        this();
        this.reqId = request.id;
    }

    /*
     * @SerializedName("msg_data")
     * public @Nullable JsonObject msgData;
     */
}
