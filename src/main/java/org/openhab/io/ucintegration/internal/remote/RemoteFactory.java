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
package org.openhab.io.ucintegration.internal.remote;

import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.eclipse.jetty.websocket.api.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This factory is responsible for creating UC remotes ({@link RemoteHandler}).
 *
 * @author Marijn Clarijs - Initial contribution
 */

@NonNullByDefault
public class RemoteFactory {
    private static HashMap<String, RemoteHandler> remotes = new HashMap<>();
    private static final Logger LOGGER = LoggerFactory.getLogger(RemoteFactory.class);

    public static void addRemote(RemoteHandler remote) {
        LOGGER.debug("UC integration: added remote {} ({})", remote.getLabel(), remote.getId());
        remotes.put(remote.getId(), remote);
    }

    public static @Nullable RemoteHandler getRemote(String remoteId) {
        return remotes.get(remoteId);
    }

    public static Set<RemoteHandler> getRemotes() {
        LOGGER.debug("UC integration: getremotes: {}", remotes.values().stream().collect(Collectors.toSet()).size());
        return remotes.values().stream().collect(Collectors.toSet());
    }

    public static Set<RemoteHandler> getRemotes(Set<String> remoteIds) {
        return remotes.values().stream().filter(r -> remoteIds.contains(r.getId())).collect(Collectors.toSet());
    }

    public static RemoteHandler createRemote(Session session) {
        RemoteHandler remote = remotes.get(session.getRemoteAddress().getHostString());
        if (Objects.isNull(remote)) {
            remote = new RemoteHandler(session);
            addRemote(remote);
        } else {
            remote.setActiveSession(session);
        }
        return Objects.requireNonNull(remote);
    }
}
