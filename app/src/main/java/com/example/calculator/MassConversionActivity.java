package com.example.calculator;

import java.util.HashMap;
import java.util.Map;

public class MassConversionActivity extends ConversionBaseActivity {
    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_conversion_base;
    }

    @Override
    protected String getConversionTitle() {
        return "Mass Conversion";
    }

    @Override
    protected int getUnitsArrayResourceId() {
        return R.array.mass_units;
    }

    @Override
    protected double performConversion(double value, String fromUnit, String toUnit) {
        Map<String, Double> toKilograms = new HashMap<>();
        toKilograms.put("kg", 1.0);
        toKilograms.put("g", 0.001);
        toKilograms.put("gram", 0.001);
        toKilograms.put("milligram", 0.000001);
        toKilograms.put("ton", 1000.0);
        toKilograms.put("lbs", 0.453592);
        toKilograms.put("ounce", 0.0283495);
        toKilograms.put("stone", 6.35029);

        if (!toKilograms.containsKey(fromUnit) || !toKilograms.containsKey(toUnit)) {
            return value;
        }

        double valueInKg = value * toKilograms.get(fromUnit);
        return valueInKg / toKilograms.get(toUnit);
    }
}
