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

package org.openhab.io.ucintegration.internal.dock;

import org.eclipse.jdt.annotation.NonNullByDefault;
// import org.openhab.binding.ucremote.internal.json.UppercaseEnum;

/**
 * mode of a port on a dock
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public enum PortModes {
    // @UppercaseEnum
    AUTO("auto", "Auto"),
    NONE("none", "None"),
    IR_BLASTER("ir_blaster", "IR blaster"),
    IR_EMITTER_MONO_PLUG("ir_emitter_mono_plug", "IR emitter with mono plug"),
    IR_EMITTER_STEREO_PLUG("ir_emitter_stereo_plug", "IR emitter with stereo plug"),
    TRIGGER_5V("trigger_5v", "Trigger 5V"),
    RS232("rs232", "RS232");

    private final String text;
    private final String description;

    private PortModes(final String text, final String description) {
        this.text = text;
        this.description = description;
    }

    public static PortModes parse(final String text) {
        if (text.isEmpty()) {
            return NONE;
        }
        for (PortModes enm : PortModes.values()) {
            if (text.trim().equalsIgnoreCase(enm.text)) {
                return enm;
            }
        }

        return NONE;
    }

    @Override
    public String toString() {
        return text;
    }

    public String getDescription() {
        return description;
    }
}
