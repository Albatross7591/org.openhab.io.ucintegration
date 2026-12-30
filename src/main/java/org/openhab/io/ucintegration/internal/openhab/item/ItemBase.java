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
package org.openhab.io.ucintegration.internal.openhab.item;

import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.VOICE_ASSISTANT_TYPE;
import static org.openhab.io.ucintegration.internal.UcIntegrationServiceConstants.WEBVIEW_TYPE;

import java.util.List;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.GenericItem;
import org.openhab.core.items.Item;
import org.openhab.core.library.types.OnOffType;
import org.openhab.core.types.Command;
import org.openhab.core.types.RefreshType;
import org.openhab.core.types.State;
import org.openhab.core.types.UnDefType;
import org.openhab.io.ucintegration.internal.uc.entity.voiceassistant.VoiceAssistant;
import org.openhab.io.ucintegration.internal.uc.entity.webview.Webview;

/**
 * ItemBase is an empty GenericItem class to avoid Null testing / error
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class ItemBase extends GenericItem {
    private static final List<Class<? extends State>> ACCEPTED_DATA_TYPES = List.of(UnDefType.class);
    private static final List<Class<? extends Command>> ACCEPTED_COMMAND_TYPES = List.of(RefreshType.class);

    public ItemBase() {
        this("Empty", "Empty");
    }

    private ItemBase(String type, String name) {
        super(type, name);
    }

    public ItemBase(Item item) {
        super(item.getType(), item.getName());
    }

    public ItemBase(VoiceAssistant voiceAssistant) {
        super(VOICE_ASSISTANT_TYPE, voiceAssistant.entityId);
        state = OnOffType.ON;
    }

    public ItemBase(Webview webview) {
        super(WEBVIEW_TYPE, webview.entityId);
        state = OnOffType.ON;
    }

    @Override
    public List<Class<? extends State>> getAcceptedDataTypes() {
        return ACCEPTED_DATA_TYPES;
    }

    @Override
    public List<Class<? extends Command>> getAcceptedCommandTypes() {
        return ACCEPTED_COMMAND_TYPES;
    }
}
