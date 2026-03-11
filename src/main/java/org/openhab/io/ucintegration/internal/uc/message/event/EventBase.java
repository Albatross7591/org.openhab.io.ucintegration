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

package org.openhab.io.ucintegration.internal.uc.message.event;

import java.time.LocalDateTime;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.uc.message.MessageBase;
import org.openhab.io.ucintegration.internal.uc.message.MessageKind;

/**
 * Event base class (serialize/deserialize json use only)
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class EventBase extends MessageBase {
    public String cat = EventCategory.NONE;
    public LocalDateTime ts = LocalDateTime.now();

    public EventBase() {
        kind = MessageKind.EVENT;
        msg = EventMessage.NONE;
    }

    public EventBase(String messageJson) {
        super(messageJson);
        final EventBase event = JsonFunctions.fromJson(messageJson, EventBase.class);
        this.cat = event.cat;
        this.ts = event.ts;
    }
}
