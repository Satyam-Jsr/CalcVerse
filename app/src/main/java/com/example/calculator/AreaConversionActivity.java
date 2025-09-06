package com.example.calculator;

import java.util.HashMap;
import java.util.Map;

public class AreaConversionActivity extends ConversionBaseActivity {
    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_conversion_base;
    }

    @Override
    protected String getConversionTitle() {
        return "Area Conversion";
    }

    @Override
    protected int getUnitsArrayResourceId() {
        return R.array.area_units;
    }

    @Override
    protected double performConversion(double value, String fromUnit, String toUnit) {
        Map<String, Double> toSquareMeters = new HashMap<>();
        toSquareMeters.put("sq m", 1.0);
        toSquareMeters.put("sq cm", 0.0001);
        toSquareMeters.put("sq km", 1000000.0);
        toSquareMeters.put("sq acres", 4046.86);
        toSquareMeters.put("hectare", 10000.0);
        toSquareMeters.put("sq foot", 0.092903);
        toSquareMeters.put("sq inch", 0.00064516);
        toSquareMeters.put("sq yard", 0.836127);

        if (!toSquareMeters.containsKey(fromUnit) || !toSquareMeters.containsKey(toUnit)) {
            return value;
        }

        double valueInSqM = value * toSquareMeters.get(fromUnit);
        return valueInSqM / toSquareMeters.get(toUnit);
    }
}
