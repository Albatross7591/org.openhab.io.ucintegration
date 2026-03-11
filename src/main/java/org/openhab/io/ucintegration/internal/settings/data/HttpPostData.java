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
package org.openhab.io.ucintegration.internal.settings.data;

import java.io.IOException;
import java.util.Objects;

import javax.servlet.http.HttpServletRequest;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityFeatures;

/**
 * data posted by integration configurator webpage
 *
 * 
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class HttpPostData {
    public String action = "";
    public String data = "";
    private String itemId = "";
    private String remoteId = "";
    private String pincode = "";
    private String feature = "";

    public class Parameters {
        public static final String ACTION = "action";
        public static final String ADD_ITEM_LINK = "add_link";
    }

    public class Actions {
        public static final String INSTALL_INTEGRATION = "install_integration";
        public static final String ADD_ITEM_LINK = "add_link";
        public static final String SHOW_EXAMPLES = "show_examples";
        public static final String DARK_MODE = "dark_mode";
        public static final String SAVE_METADATA = "save_metadata";
        public static final String DELETE_METADATA = "delete_metadata";
    }

    public class Remote {
        public static final String REMOTE_ID = "remoteid";
        public static final String PINCODE = "pincode";
    }

    public HttpPostData(HttpServletRequest request) {
        data = "";
        action = Objects.requireNonNullElse(request.getParameter(HttpPostData.Parameters.ACTION), "");
        // reading body
        try {
            data = new String(request.getInputStream().readAllBytes());
        } catch (IOException ignore) {
        } catch (IllegalStateException ignore) {
        }

        if (data.contains("|") && (action.equals(HttpPostData.Actions.SAVE_METADATA)
                || action.equals(HttpPostData.Actions.DELETE_METADATA))) {
            itemId = data.split("\\|", -1)[0];
        } else if (data.contains("|") && action.equals(HttpPostData.Actions.ADD_ITEM_LINK)) {
            itemId = data.split("\\|", -1)[1];
            feature = data.split("\\|", -1)[2];
        } else if (data.contains("|") && action.equals(HttpPostData.Actions.INSTALL_INTEGRATION)) {
            remoteId = data.split("\\|", -1)[0];
            pincode = data.split("\\|", -1)[1];
        } else if (action.equals(HttpPostData.Actions.ADD_ITEM_LINK)
                || action.equals(HttpPostData.Actions.SAVE_METADATA)
                || action.equals(HttpPostData.Actions.DELETE_METADATA)) {
            itemId = data;
        } else if (action.equals(HttpPostData.Actions.INSTALL_INTEGRATION)) {
            remoteId = data;
        }
    }

    public String getItemId() {
        return itemId;
    }

    public String getRemoteId() {
        return remoteId;
    }

    public String getPincode() {
        return pincode;
    }

    public EntityFeatures getFeature() {
        return EntityFeatures.parse(feature);
    }
}
