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
package org.openhab.io.ucintegration.internal.uc.entity.iremitter;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * ports of a dock
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum IrEmitterUcDockPorts {
    ALL("all", "Default (all outputs)"),
    DOCK("dock", "Dock"), // UCD3
    SIDE("intSide", "Dock bottom"), // UCD2
    TOP("intTop", "Dock top"), // UCD2
    EXT1("ext1", "Ext 1"),
    EXT2("ext2", "Ext 2"),
    EXT1_2("ext1_2", "Ext 1 & 2"),
    SIDE_EXT1("intSide_ext1", "Dock bottom & Ext 1"), // UCD2
    SIDE_EXT2("intSide_ext2", "Dock bottom & Ext 2"), // UCD2
    DOCK_EXT1("intDock_ext1", "Dock & Ext 1"), // UCD3
    DOCK_EXT2("intDock_ext2", "Dock & Ext 2"), // UCD3
    NONE("", "Select devicetype");

    private final String id;
    private final String name;

    private IrEmitterUcDockPorts(final String id, final String name) {
        this.id = id;
        this.name = name;
    }

    public static IrEmitterUcDockPorts parse(final String id) {
        if (Objects.isNull(id) || id.isEmpty()) {
            return NONE;
        }
        for (IrEmitterUcDockPorts enm : IrEmitterUcDockPorts.values()) {
            if (id.trim().equalsIgnoreCase(enm.id)) {
                return enm;
            }
        }

        return NONE;
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", id, name);
    }

    public String getid() {
        return id;
    }

    public String getName() {
        return name;
    }
}
