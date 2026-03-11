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
package org.openhab.io.ucintegration.internal.connection;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.INTEGRATION_WS_PATH;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.WS_PROTOCOL;

import java.util.Base64;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

import javax.ws.rs.ProcessingException;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jetty.client.HttpClient;
import org.eclipse.jetty.client.HttpResponseException;
import org.eclipse.jetty.client.api.ContentResponse;
import org.eclipse.jetty.client.api.Request;
import org.eclipse.jetty.client.util.StringContentProvider;
import org.eclipse.jetty.http.HttpHeader;
import org.eclipse.jetty.http.HttpMethod;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.json.JsonFunctions;
import org.openhab.io.ucintegration.internal.setup.SetupPages;
import org.openhab.io.ucintegration.internal.uc.message.dto.DriverMetadata;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class to do manual registration of the integration on a UC remote.
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class ManualDriverRegistration {
    private static final Logger LOGGER = LoggerFactory.getLogger(ManualDriverRegistration.class);

    @Reference
    private static final HttpClient HTTP_CLIENT = UcIntegrationServiceContext.getHttpClient();

    public static void startRegistration(String ip, String code) {
        final DriverMetadata registrationData = new DriverMetadata(true, SetupPages.getSetupInfoPage());
        registrationData.driverUrl = WS_PROTOCOL + UcIntegrationServiceContext.getOpenhabAddress()
                + INTEGRATION_WS_PATH;
        String authentication;
        if (code.length() == 4) {
            // use pincode
            authentication = "Basic "
                    + Base64.getEncoder().encodeToString(String.format("web-configurator:%s", code).getBytes());
        } else {
            // use apikey
            authentication = String.format("Bearer %s", code);
        }
        final String uri = String.format("http://%1$s/api/intg/drivers", ip);
        final String registrationJson = JsonFunctions.toJson(registrationData);

        try {
            final Request request = HTTP_CLIENT.newRequest(uri);
            request.content(new StringContentProvider(registrationJson), "application/json");
            request.method(HttpMethod.POST);
            request.header(HttpHeader.ACCEPT, "application/json");
            request.header(HttpHeader.CONTENT_TYPE, "application/json");
            request.header(HttpHeader.AUTHORIZATION, authentication);

            final ContentResponse response = request.send();
            LOGGER.debug("Result manual registration: '{}'", response);

        } catch (InterruptedException e) {
            LOGGER.debug("An exception occurred during manual driver registration: '{}'", e.getMessage());
        } catch (TimeoutException e) {
            LOGGER.debug("An timeout exception occurred during manual driver registration: '{}'", e.getMessage());
        } catch (ExecutionException e) {
            final HttpResponseException httpResponseException = (HttpResponseException) e.getCause();
            if (Objects.nonNull(httpResponseException)) {
                LOGGER.debug("An http response exception ({}) occurred during manual driver registration: '{}'",
                        httpResponseException.getResponse().getStatus(),
                        httpResponseException.getResponse().getReason());
            } else {
                LOGGER.warn("An exception occurred while invoking a HTTP request: '{}'", e.getMessage());
            }
        } catch (ProcessingException e) {
            LOGGER.warn("An exception occurred while json processing: '{}'", e.getMessage());
        }
    }
}
