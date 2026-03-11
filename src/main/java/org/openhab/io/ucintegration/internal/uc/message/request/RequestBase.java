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

package org.openhab.io.ucintegration.internal.uc.message.request;

import java.util.concurrent.atomic.AtomicInteger;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.MessageBase;
import org.openhab.io.ucintegration.internal.uc.message.MessageKind;

/**
 * Request base class (serialize/deserialize json use only)
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class RequestBase extends MessageBase {
    private static final AtomicInteger INSTANCE_COUNTER = new AtomicInteger();

    public Integer id;

    public RequestBase() {
        id = INSTANCE_COUNTER.incrementAndGet();
        kind = MessageKind.REQUEST;
        msg = RequestMessage.NONE;
    }

    public RequestBase(String messageJson) {
        super(messageJson);
        final RequestBase message = JsonFunctions.fromJson(messageJson, RequestBase.class);
        this.id = message.id;
        this.kind = message.kind;
    }
}
