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
package org.openhab.io.ucintegration.internal.uc.entity;

import java.util.Objects;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.library.types.OnOffType;
import org.openhab.core.library.types.OpenClosedType;
import org.openhab.core.library.types.PlayPauseType;
import org.openhab.core.types.State;
import org.openhab.core.types.UnDefType;

/**
 * all states used by entities
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum EntityStates {
    UNAVAILABLE(UnDefType.UNDEF),
    UNKNOWN(UnDefType.UNDEF),
    AVAILABLE(UnDefType.UNDEF),
    ON(OnOffType.ON),
    OFF(OnOffType.OFF),
    HEAT(UnDefType.UNDEF),
    COOL(UnDefType.UNDEF),
    HEAT_COOL(UnDefType.UNDEF),
    FAN(UnDefType.UNDEF),
    AUTO(UnDefType.UNDEF),
    OPENING(OpenClosedType.OPEN),
    OPEN(OpenClosedType.OPEN),
    CLOSING(OpenClosedType.CLOSED),
    CLOSED(OpenClosedType.CLOSED),
    PLAYING(PlayPauseType.PLAY),
    PAUSED(PlayPauseType.PAUSE),
    STANDBY(PlayPauseType.PAUSE),
    BUFFERING(PlayPauseType.PAUSE);

    private final State state;

    private EntityStates(State state) {
        this.state = state;
    }

    public static EntityStates parse(@Nullable final Object text) {
        return Objects.isNull(text) ? UNKNOWN : parse(text.toString());
    }

    public static EntityStates parse(@Nullable final String text) {
        if (Objects.isNull(text) || text.isEmpty()) {
            return UNKNOWN;
        }
        for (EntityStates enm : EntityStates.values()) {
            if (text.trim().equalsIgnoreCase(enm.name())) {
                return enm;
            }
        }

        return UNKNOWN;
    }

    public State getState() {
        return this.state;
    }
}
