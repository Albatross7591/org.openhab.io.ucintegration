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
package org.openhab.io.ucintegration.internal.uc.entity.sensor;

import java.util.Map;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.items.Item;
import org.openhab.core.library.items.NumberItem;

/**
 * dimension mapping to sensor device
 *
 * @author Marijn Clarijs - Initial contribution
 */
@NonNullByDefault
public class SensorMappings {

    public static final Map<String, SensorDeviceClass> MAP_DIMENSION_DEVICECLASS = Map.ofEntries(
            Map.entry("Acceleration", SensorDeviceClass.CUSTOM),
            Map.entry("AmountOfSubstance", SensorDeviceClass.CUSTOM), Map.entry("Angle", SensorDeviceClass.CUSTOM),
            Map.entry("Area", SensorDeviceClass.CUSTOM), Map.entry("ArealDensity", SensorDeviceClass.CUSTOM),
            Map.entry("CatalyticActivity", SensorDeviceClass.CUSTOM), Map.entry("DataAmount", SensorDeviceClass.CUSTOM),
            Map.entry("DataTransferRate", SensorDeviceClass.CUSTOM), Map.entry("Density", SensorDeviceClass.CUSTOM),
            Map.entry("Dimensionless", SensorDeviceClass.CUSTOM),
            Map.entry("ElectricPotential", SensorDeviceClass.VOLTAGE),
            Map.entry("ElectricCapacitance", SensorDeviceClass.CUSTOM),
            Map.entry("ElectricCharge", SensorDeviceClass.CUSTOM), // SensorDeviceClass.BATTERY is in %
            Map.entry("ElectricConductance", SensorDeviceClass.CUSTOM),
            Map.entry("ElectricConductivity", SensorDeviceClass.CUSTOM),
            Map.entry("ElectricCurrent", SensorDeviceClass.CURRENT),
            Map.entry("ElectricInductance", SensorDeviceClass.CUSTOM),
            Map.entry("ElectricResistance", SensorDeviceClass.CUSTOM), Map.entry("Energy", SensorDeviceClass.ENERGY),
            Map.entry("Force", SensorDeviceClass.CUSTOM), Map.entry("Frequency", SensorDeviceClass.CUSTOM),
            Map.entry("Illuminance", SensorDeviceClass.CUSTOM), Map.entry("Intensity", SensorDeviceClass.CUSTOM),
            Map.entry("Length", SensorDeviceClass.CUSTOM), Map.entry("LuminousFlux", SensorDeviceClass.CUSTOM),
            Map.entry("LuminousIntensity", SensorDeviceClass.CUSTOM),
            Map.entry("MagneticFlux", SensorDeviceClass.CUSTOM),
            Map.entry("MagneticFluxDensity", SensorDeviceClass.CUSTOM), Map.entry("Mass", SensorDeviceClass.CUSTOM),
            Map.entry("Power", SensorDeviceClass.POWER), Map.entry("Pressure", SensorDeviceClass.CUSTOM),
            Map.entry("Radioactivity", SensorDeviceClass.CUSTOM),
            Map.entry("RadiantExposure", SensorDeviceClass.CUSTOM),
            Map.entry("RadiationDoseAbsorbed", SensorDeviceClass.CUSTOM),
            Map.entry("RadiationDoseEffective", SensorDeviceClass.CUSTOM),
            Map.entry("RadiationSpecificActivity", SensorDeviceClass.CUSTOM),
            Map.entry("SolidAngle", SensorDeviceClass.CUSTOM), Map.entry("Speed", SensorDeviceClass.CUSTOM),
            Map.entry("Temperature", SensorDeviceClass.TEMPERATURE), Map.entry("Time", SensorDeviceClass.CUSTOM),
            Map.entry("Volume", SensorDeviceClass.CUSTOM), Map.entry("VolumetricFlowRate", SensorDeviceClass.CUSTOM));

    public static SensorDeviceClass mapDimensionToDeviceClass(Item item) {
        if (item.getClass().equals(NumberItem.class) && item.getType().contains(":")) {
            return MAP_DIMENSION_DEVICECLASS.getOrDefault(item.getType().split(":")[1], SensorDeviceClass.CUSTOM);
        }
        return SensorDeviceClass.CUSTOM;
    }
}
