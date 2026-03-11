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
package org.openhab.io.ucintegration.internal.uc.entity.remote.ui;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

/**
 * UI page for remote entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class UiPage {
    @SerializedName("page_id")
    public String pageId = "";
    public @Nullable String name;
    public UiGrid grid = new UiGrid();
    public List<UiPageItem> items = new ArrayList<>();
}
