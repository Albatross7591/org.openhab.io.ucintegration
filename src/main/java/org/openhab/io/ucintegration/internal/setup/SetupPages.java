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
package org.openhab.io.ucintegration.internal.setup;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_SETTINGS_PATH;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.setup.dto.Setting;
import org.openhab.io.ucintegration.internal.setup.dto.SettingType;
import org.openhab.io.ucintegration.internal.setup.dto.SettingTypeLabel;
import org.openhab.io.ucintegration.internal.setup.dto.SettingsPage;
import org.openhab.io.ucintegration.internal.utils.Utils;

/**
 * Setting page for setup
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SetupPages {

    public static SettingsPage getSetupInfoPage() {
        final String configSite = UcIntegrationServiceContext.getOpenhabAddress() + INTEGRATION_SETTINGS_PATH;
        SettingsPage page = new SettingsPage();
        page.title = Utils.setLanguageText("openHAB integration");
        page.settings.add(new Setting("label", "Notice", new SettingType(new SettingTypeLabel(
                "The openHAB integration is installed. Before you can control/use openHAB items, you first have to configure openHAB. The configuration is available at the following website: http://"
                        + configSite))));

        return page;
    }
}
