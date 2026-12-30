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
package org.openhab.io.ucintegration.internal.openhab.thing;

import java.util.List;
import java.util.Optional;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.thing.Channel;
import org.openhab.core.thing.ChannelUID;
import org.openhab.core.thing.Thing;
import org.openhab.core.thing.ThingRegistry;
import org.openhab.core.thing.ThingUID;
import org.openhab.core.thing.dto.ThingDTO;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.osgi.service.component.annotations.Reference;

/**
 * class to handle interaction with openHAB thingregistry
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ThingFunctions {

    @Reference
    private static final ThingRegistry THINGS = UcIntegrationServiceContext.getThingRegistry();

    @Nullable
    public static Thing getThing(ThingUID thingUID) {
        return THINGS.get(thingUID);
    }

    @Nullable
    public static Thing getThing(ThingDTO thing) {
        return THINGS.get(new ThingUID(thing.UID));
    }

    @Nullable
    public static List<Channel> getChannels(ThingUID thingUID) {
        Optional<Thing> optionalThing = Optional.ofNullable(getThing(thingUID));
        return optionalThing.isPresent() ? optionalThing.get().getChannels() : null;
    }

    @Nullable
    public static Channel getThingChannel(ThingUID thingUID, ChannelUID channelUID) {
        Optional<Thing> optionalThing = Optional.ofNullable(getThing(thingUID));
        return optionalThing.isPresent() ? optionalThing.get().getChannel(channelUID) : null;
    }
}
