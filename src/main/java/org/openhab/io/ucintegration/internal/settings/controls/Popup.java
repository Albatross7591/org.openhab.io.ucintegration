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
package org.openhab.io.ucintegration.internal.settings.controls;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.VIEWS_LIST;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.GroupItem;
import org.openhab.io.ucintegration.internal.mapping.Mappings;
import org.openhab.io.ucintegration.internal.settings.page.Builder;
import org.openhab.io.ucintegration.internal.settings.page.Templates;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * build popup screen for the integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class Popup {

    public static final String buildPopup(@Nullable String data) {
        // situations:
        // no itemid => full screen
        // only itemid => full screen with filtered features
        // itemid, view => full screen with specified view active with filtered feature
        // itemid, view, feature id => specified view filtered for a feature
        // itemid, view, empty feature, name => specified view filtered for a name
        // itemid, view, feature id, name => specified view filtered for a feature and name

        data = Objects.requireNonNullElse(data, "");
        String[] dataParts = data.split("/", -1);
        String itemId = dataParts[0];

        if (data.isEmpty() || dataParts.length < 3) {
            String activeView = "";
            if (dataParts.length == 2) {
                activeView = dataParts[1];
            }
            return buildFullPopupScreen(itemId, activeView);
        } else {
            String name = "";
            String view = "";

            if (dataParts.length == 4 && !dataParts[3].isEmpty()) {
                name = URLDecoder.decode(dataParts[3], StandardCharsets.UTF_8);
            }
            // only view
            EntityFeatures feature = EntityFeatures.parse(dataParts[2]);
            if (!feature.equals(EntityFeatures.NONE)) {
                Set<Class<?>> itemTypes = Mappings.getItemTypeForFeature(feature);
                itemTypes.add(GroupItem.class);
                if (dataParts[1].equals("listview")) {
                    view = ListView.buildItemListSectionMembers(itemId, name, itemTypes);
                } else {
                    view = TreeView.buildSingleNode(itemId, itemTypes);
                }
            } else {
                if (dataParts[1].equals("listview")) {
                    view = ListView.buildItemListSectionMembers(itemId, name, null);
                } else {
                    view = TreeView.buildSingleNode(itemId, null);
                }
            }
            return view.replace("itemClick", "popupItemClick");
        }
    }

    private static final String buildFullPopupScreen(String itemId, String activeView) {
        Map<String, String> properties = new HashMap<>();
        String featureCombo = "";
        String treeView = "";
        String listView = "";
        // fullscreen
        featureCombo = Dropdown.buildFeaturesDropdown(itemId)
                .replace("dropdownOptionClicked(this.parentElement.parentElement)", "popupFeatureSelected(this)");
        properties.put(Templates.Controls.CONTROL_DROPDOWN_FEATURES_FOR_ITEM, featureCombo);

        if (activeView.equals(VIEWS_LIST)) {
            properties.put(Templates.Tags.POPUP_TREEVIEW, Templates.Values.HIDDEN);
            properties.put(Templates.Tags.POPUP_BUTTON_LISTVIEW, Templates.Values.ON);
        } else {
            properties.put(Templates.Tags.POPUP_LISTVIEW, Templates.Values.HIDDEN);
            properties.put(Templates.Tags.POPUP_BUTTON_TREEVIEW, Templates.Values.ON);
        }
        treeView = TreeView.buildSingleNode(itemId, null);
        listView = ListView.buildItemListSectionMembers(itemId, "", null);
        properties.put(Templates.Sections.ITEMS_TREE, treeView.replace("itemClick", "popupItemClick"));
        properties.put(Templates.Sections.ITEMS_LIST, listView.replace("itemClick", "popupItemClick"));

        return Builder.buildPagePart(Templates.POPUP_ITEM_SEARCH, properties);
    }
}
