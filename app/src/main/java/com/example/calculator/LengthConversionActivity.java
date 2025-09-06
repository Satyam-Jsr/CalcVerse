package com.example.calculator;

import java.util.HashMap;
import java.util.Map;

public class LengthConversionActivity extends ConversionBaseActivity {
    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_conversion_base;
    }

    @Override
    protected String getConversionTitle() {
        return "Length Conversion";
    }

    @Override
    protected int getUnitsArrayResourceId() {
        return R.array.length_units;
    }

    @Override
    protected double performConversion(double value, String fromUnit, String toUnit) {
        Map<String, Double> toMeters = new HashMap<>();
        toMeters.put("m", 1.0);
        toMeters.put("mm", 0.001);
        toMeters.put("cm", 0.01);
        toMeters.put("km", 1000.0);
        toMeters.put("miles", 1609.34);
        toMeters.put("inch", 0.0254);
        toMeters.put("foot", 0.3048);
        toMeters.put("yard", 0.9144);

        if (!toMeters.containsKey(fromUnit) || !toMeters.containsKey(toUnit)) {
            return value;
        }

        double valueInMeters = value * toMeters.get(fromUnit);
        return valueInMeters / toMeters.get(toUnit);
    }
}
