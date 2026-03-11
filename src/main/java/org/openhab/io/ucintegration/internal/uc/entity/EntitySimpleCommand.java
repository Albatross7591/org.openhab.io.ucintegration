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
package org.openhab.io.ucintegration.internal.uc.entity;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.mapping.MappingBase;

/**
 * simple commands that can be used on an entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class EntitySimpleCommand {
    private String itemCommand;
    private String itemId;
    private MappingBase details;

    public EntitySimpleCommand(String itemCommand, MappingBase details) {
        this.itemCommand = itemCommand;
        this.details = details;
        this.itemId = details.getId();
    }

    public String getCommand() {
        return itemCommand;
    }

    public String getId() {
        return itemId;
    }

    public MappingBase getDetails() {
        return details;
    }
}
