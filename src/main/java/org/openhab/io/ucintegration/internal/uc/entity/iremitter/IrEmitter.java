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
package org.openhab.io.ucintegration.internal.uc.entity.iremitter;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.THING_PROPERTIES_DOCK_PORT1;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.THING_PROPERTIES_DOCK_PORT2;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.THING_TYPE_UID_DOCK;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.UC_MODEL_ID_DOCK_2;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.UC_MODEL_ID_DOCK_3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.items.Item;
import org.openhab.core.thing.Thing;
import org.openhab.io.ucintegration.internal.UcIntegrationServiceContext;
import org.openhab.io.ucintegration.internal.dock.PortModes;
import org.openhab.io.ucintegration.internal.uc.entity.Entity;
import org.openhab.io.ucintegration.internal.uc.entity.EntityType;
import org.openhab.io.ucintegration.internal.utils.Utils;

import com.google.gson.annotations.SerializedName;

/**
 * ir emitter entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class IrEmitter extends Entity {
    public @Nullable IrEmitterOptions options;

    public IrEmitter() {
        entityType = EntityType.IR_EMITTER;
        features = EnumSet.of(IrEmitterFeature.SEND_IR);
    }

    public IrEmitter(Item item) {
        this();
        entityId = item.getName();
        name.putAll(Utils.setLanguageText(Objects.requireNonNullElse(item.getLabel(), item.getName())));
        // if item is linked to UC Dock add UC Dock options
        if (itemIsLinkedToUcDock(item)) {
            options = getOptionsUcDock(item);
        }
    }

    public static Boolean itemIsLinkedToUcDock(Item item) {
        return UcIntegrationServiceContext.getItemChannelLinkRegistry().getBoundThings(item.getName()).stream()
                .filter(t -> t.getThingTypeUID().equals(THING_TYPE_UID_DOCK)).count() > 0;
    }

    public static String itemIsLinkedToUcDockVersion(Item item) {
        String result = "";
        for (Thing boundThing : UcIntegrationServiceContext.getItemChannelLinkRegistry().getBoundThings(item.getName())
                .stream().filter(t -> t.getThingTypeUID().equals(THING_TYPE_UID_DOCK)).collect(Collectors.toList())) {
            final Optional<String> modelId = Optional
                    .ofNullable(boundThing.getProperties().get(Thing.PROPERTY_MODEL_ID));
            if (modelId.isEmpty()) {
                continue;
            }
            if (modelId.get().equals(UC_MODEL_ID_DOCK_2) && result.isEmpty()) {
                result = UC_MODEL_ID_DOCK_2;
            } else if (modelId.get().equals(UC_MODEL_ID_DOCK_3)) {
                result = UC_MODEL_ID_DOCK_3;
            }
        }
        return result;
    }

    private @Nullable IrEmitterOptions getOptionsUcDock(Item item) {
        @Nullable
        IrEmitterOptions result = null;
        for (Thing boundThing : UcIntegrationServiceContext.getItemChannelLinkRegistry().getBoundThings(item.getName())
                .stream().filter(t -> t.getThingTypeUID().equals(THING_TYPE_UID_DOCK)).collect(Collectors.toList())) {
            final Optional<String> modelId = Optional
                    .ofNullable(boundThing.getProperties().get(Thing.PROPERTY_MODEL_ID));
            if (modelId.isEmpty()) {
                continue;
            }
            if (modelId.get().equals(UC_MODEL_ID_DOCK_2) && Objects.isNull(result)) {
                result = getOptionsUcDock2();
            } else if (modelId.get().equals(UC_MODEL_ID_DOCK_3)) {
                result = getOptionsUcDock3(
                        PortModes.parse(boundThing.getProperties().getOrDefault(THING_PROPERTIES_DOCK_PORT1, "")),
                        PortModes.parse(boundThing.getProperties().getOrDefault(THING_PROPERTIES_DOCK_PORT2, "")));
            }
        }

        return result;
    }

    private IrEmitterOptions getOptionsUcDock2() {
        return new IrEmitterOptions(IrEmitterIrFormats.HEX, Arrays.asList(
                new IrEmitterOptionsPort(IrEmitterUcDockPorts.ALL), new IrEmitterOptionsPort(IrEmitterUcDockPorts.SIDE),
                new IrEmitterOptionsPort(IrEmitterUcDockPorts.SIDE_EXT1),
                new IrEmitterOptionsPort(IrEmitterUcDockPorts.SIDE_EXT2),
                new IrEmitterOptionsPort(IrEmitterUcDockPorts.TOP), new IrEmitterOptionsPort(IrEmitterUcDockPorts.EXT1),
                new IrEmitterOptionsPort(IrEmitterUcDockPorts.EXT2),
                new IrEmitterOptionsPort(IrEmitterUcDockPorts.EXT1_2)));
    }

    private IrEmitterOptions getOptionsUcDock3(PortModes port1, PortModes port2) {
        List<IrEmitterOptionsPort> ports = new ArrayList<IrEmitterOptionsPort>(
                Arrays.asList(new IrEmitterOptionsPort(IrEmitterUcDockPorts.ALL),
                        new IrEmitterOptionsPort(IrEmitterUcDockPorts.DOCK)));

        if (port1.equals(PortModes.IR_BLASTER) || port1.equals(PortModes.IR_EMITTER_MONO_PLUG)
                || port1.equals(PortModes.IR_EMITTER_STEREO_PLUG)) {
            ports.add(new IrEmitterOptionsPort(IrEmitterUcDockPorts.DOCK_EXT1));
            ports.add(new IrEmitterOptionsPort(IrEmitterUcDockPorts.EXT1));
        }
        if (port2.equals(PortModes.IR_BLASTER) || port2.equals(PortModes.IR_EMITTER_MONO_PLUG)
                || port2.equals(PortModes.IR_EMITTER_STEREO_PLUG)) {
            ports.add(new IrEmitterOptionsPort(IrEmitterUcDockPorts.DOCK_EXT2));
            ports.add(new IrEmitterOptionsPort(IrEmitterUcDockPorts.EXT2));
        }
        if ((port1.equals(PortModes.IR_BLASTER) || port1.equals(PortModes.IR_EMITTER_MONO_PLUG)
                || port1.equals(PortModes.IR_EMITTER_STEREO_PLUG))
                && (port2.equals(PortModes.IR_BLASTER) || port2.equals(PortModes.IR_EMITTER_MONO_PLUG)
                        || port2.equals(PortModes.IR_EMITTER_STEREO_PLUG))) {
            ports.add(new IrEmitterOptionsPort(IrEmitterUcDockPorts.EXT1_2));
        }
        return new IrEmitterOptions(IrEmitterIrFormats.HEX, ports);
    }

    public class IrEmitterOptions {

        public @Nullable List<IrEmitterOptionsPort> ports;
        @SerializedName("ir_formats")
        public @Nullable List<IrEmitterIrFormats> irFormats;

        public IrEmitterOptions() {
        }

        public IrEmitterOptions(IrEmitterIrFormats irFormat, IrEmitterOptionsPort port) {
            this(irFormat, Arrays.asList(port));
        }

        public IrEmitterOptions(IrEmitterIrFormats irFormat, List<IrEmitterOptionsPort> ports) {
            this(Arrays.asList(irFormat), ports);
        }

        public IrEmitterOptions(List<IrEmitterIrFormats> irFormats, List<IrEmitterOptionsPort> ports) {
            this.irFormats = irFormats;
            this.ports = ports;
        }
    }

    public class IrEmitterOptionsPort {
        public String id = "";
        public String name = "";

        public IrEmitterOptionsPort(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public IrEmitterOptionsPort(IrEmitterUcDockPorts port) {
            this.id = port.getid();
            this.name = port.getName();
        }
    }
}
