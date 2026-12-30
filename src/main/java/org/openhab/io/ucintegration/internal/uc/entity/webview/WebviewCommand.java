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
package org.openhab.io.ucintegration.internal.uc.entity.webview;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.io.ucintegration.internal.uc.entity.EntityCommands;

/**
 * commands of a webview entity
 * necessary? web view commands are never sent to an integration driver
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault

public class WebviewCommand {
    public static final EntityCommands OPEN = EntityCommands.OPEN; // or use a different OPEN command for webview?
    public static final EntityCommands RELOAD = EntityCommands.RELOAD;
    public static final EntityCommands CLEAR_CACHE = EntityCommands.CLEAR_CACHE;
    public static final EntityCommands CLEAR_DATA = EntityCommands.CLEAR_DATA;
    public static final EntityCommands NONE = EntityCommands.NONE;
}
