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

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.*;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * Driver version class
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class DriverVersion {

    public DriverVersion() {
    }

    public String name = INTEGRATION_NAME;
    public DriverVersionDetails version = new DriverVersionDetails();

    public class DriverVersionDetails {
        public DriverVersionDetails() {
        }

        public String api = METADATA_DRIVER_API;
        public String driver = METADATA_DRIVER_VERSION;
    }
}
