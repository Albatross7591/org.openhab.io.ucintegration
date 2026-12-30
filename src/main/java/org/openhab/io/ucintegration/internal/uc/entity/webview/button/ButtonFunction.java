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
package org.openhab.io.ucintegration.internal.uc.entity.webview.button;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * button functions for webview entity
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public enum ButtonFunction {
    ZOOM_IN, // Zoom the page in by one step: 50, 67, 75, 80, 90, 100, 110, 125, 150, 175, 200, 250 and 300 %. The zoom
             // starts at the effective zoom option of the entity. The changed zoom only applies until the web view is
             // closed: it isn't saved to the entity. No effect while a dialog or the on-screen keyboard is open.
    ZOOM_OUT, // Zoom the page out by one step: 50, 67, 75, 80, 90, 100, 110, 125, 150, 175, 200, 250 and 300 %. The
              // zoom starts at the effective zoom option of the entity. The changed zoom only applies until the web
              // view is closed: it isn't saved to the entity. No effect while a dialog or the on-screen keyboard is
              // open.
    ZOOM_RESET, // Zoom back to the effective zoom option of the entity.
    SCROLL_UP, // Scroll the page up by a small step.
    SCROLL_DOWN, // Scroll the page down by a small step.
    PAGE_UP, // Scroll the page up by one screen, like the PageUp and PageDown keys. In a focused text field, they move
             // the cursor.
    PAGE_DOWN, // Scroll the page down by one screen, like the PageUp and PageDown keys. In a focused text field, they
               // move the cursor.
    TOP, // Scroll to the top of the page, like the Home and End keys. In a focused text field, they move the cursor.
    BOTTOM, // Scroll to the the bottom of the page, like the Home and End keys. In a focused text field, they move the
            // cursor.
    BACK, // Go back in the history of the web view.
    FORWARD, // Go forward in the history of the web view.
    BACK_OR_CLOSE, // Go back in the history, or close the web view on its first page.
    RELOAD, // Reload the page.
    STOP, // Stop loading the page.
    CLOSE, // Close the web view and return to the previous screen.
    TOGGLE_NAVIGATION, // Show or hide the navigation controls, see show_navigation. The change isn't saved to the
                       // entity.
    FOCUS_NEXT, // Move the focus to the next element of the page, like Tab and Shift+Tab on a keyboard.
    FOCUS_PREVIOUS, // Move the focus to the the previous element of the page, like Tab and Shift+Tab on a keyboard.
    NONE // The button does nothing.
}
