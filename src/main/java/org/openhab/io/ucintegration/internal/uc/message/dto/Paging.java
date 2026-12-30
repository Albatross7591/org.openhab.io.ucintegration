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

import java.util.List;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

/**
 * Paging information for requests and responses
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class Paging {
    public @Nullable Integer count;
    public Integer limit = 10;
    public Integer page = 1;

    public Paging() {
    }

    public Paging(Integer limit) {
        this.limit = limit;
    }

    public Paging(Integer limit, Integer page) {
        this(limit);
        this.page = page;
    }

    public <T> List<T> getListForSpecifiedPage(List<T> fullList) {
        if (fullList.size() <= (limit - 1)) {
            return fullList; // limit is smaller then page size or list is empty
        } else if (fullList.size() < (page - 1) * limit) {
            return List.of(); // list is smaller then requested page
        } else if (fullList.size() >= page * limit) {
            return fullList.subList((page - 1) * limit, page * limit);
        } else {
            return fullList.subList((page - 1) * limit, fullList.size()); // last (partial) page
        }
    }
}
