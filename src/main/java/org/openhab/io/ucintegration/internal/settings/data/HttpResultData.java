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

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jetty.http.HttpStatus;
import org.openhab.io.ucintegration.internal.settings.Responses;

/**
 * result of actions for integration configurator webpage
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class HttpResultData {
    private Integer code = HttpStatus.OK_200;
    private String page = "";

    public HttpResultData(String page) {
        this.page = page;
    }

    public HttpResultData(String page, Integer code) {
        this(page);
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }

    public String getPage() {
        if (page.isEmpty()) {
            return Responses.getDefaultPage();
        } else {
            return page;
        }
    }
}
