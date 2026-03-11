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

package org.openhab.io.ucintegration.internal.monitoring;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.Item;
import org.openhab.io.ucintegration.internal.openhab.item.ItemFunctions;
import org.openhab.io.ucintegration.internal.remote.RemoteFactory;
import org.openhab.io.ucintegration.internal.remote.RemoteHandler;

/**
 * This class contains the monitored openHAB items for which UC remote. When these items change (state or
 * configuration). These UC remotes will get updates.
 * 
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class MonitoredItems {
    private static HashMap<String, Set<String>> monitoringItems = new HashMap<>();

    public static void addItems(String remoteId, List<String> items) {
        for (String itemId : items) {
            HashSet<String> remote = new HashSet<>(Set.of(remoteId));
            // remote.add(remoteId);
            if (monitoringItems.containsKey(itemId)) {
                remote.addAll(Objects.requireNonNull(monitoringItems.get(itemId)));
                monitoringItems.remove(itemId);
                monitoringItems.put(itemId, remote);
            } else {
                monitoringItems.put(itemId, remote);
            }
        }
    }

    public static void removeItem(String itemId) {
        monitoringItems.remove(itemId);
    }

    public static void removeItems(String remoteId, List<String> items) {
        for (String itemId : items) {
            Optional<Set<String>> monitored = Optional.ofNullable(monitoringItems.get(itemId));
            if (monitored.isPresent()) {
                Set<String> remote = monitored.get().stream().filter(s -> !s.contains(remoteId))
                        .collect(Collectors.toSet());
                monitoringItems.remove(itemId);
                monitoringItems.put(itemId, remote);
            }
        }
    }

    public static Set<RemoteHandler> getRemotesForItem(String itemId) {
        final Optional<Set<String>> items = Optional.ofNullable(monitoringItems.get(itemId));
        return items.isPresent() ? RemoteFactory.getRemotes(items.get()) : Set.of();
    }

    public static Set<RemoteHandler> getRemotesForItem(Item item) {
        return getRemotesForItem(item.getName());
    }

    public static boolean isMonitored(String itemId) {
        final Optional<Item> item = Optional.ofNullable(ItemFunctions.getItemById(itemId));
        return isMonitored(item);
    }

    public static boolean isMonitored(Optional<Item> item) {
        return item.isPresent() ? isMonitored(item.get()) : false;
    }

    public static boolean isMonitored(Item item) {
        // is item or parent monitored?
        return (monitoringItems.containsKey(item.getName())
                || item.getGroupNames().stream().filter(i -> monitoringItems.containsKey(i)).count() > 0);
    }
}
