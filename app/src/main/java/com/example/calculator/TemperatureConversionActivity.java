package com.example.calculator;

public class TemperatureConversionActivity extends ConversionBaseActivity {
    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_conversion_base;
    }

    @Override
    protected String getConversionTitle() {
        return "Temperature Conversion";
    }

    @Override
    protected int getUnitsArrayResourceId() {
        return R.array.temperature_units;
    }

    @Override
    protected double performConversion(double value, String fromUnit, String toUnit) {
        if (fromUnit.equals(toUnit)) {
            return value;
        }

        // First, convert the input value to Celsius
        double valueInCelsius;
        switch (fromUnit) {
            case "Fahrenheit":
                valueInCelsius = (value - 32) * 5.0 / 9.0;
                break;
            case "Kelvin":
                valueInCelsius = value - 273.15;
                break;
            case "Rankine":
                valueInCelsius = (value - 491.67) * 5.0 / 9.0;
                break;
            case "Reaumur":
                valueInCelsius = value * 5.0 / 4.0;
                break;
            case "Celsius":
            default:
                valueInCelsius = value;
                break;
        }

        // Then, convert from Celsius to the target unit
        switch (toUnit) {
            case "Fahrenheit":
                return (valueInCelsius * 9.0 / 5.0) + 32;
            case "Kelvin":
                return valueInCelsius + 273.15;
            case "Rankine":
                return (valueInCelsius * 9.0 / 5.0) + 491.67;
            case "Reaumur":
                return valueInCelsius * 4.0 / 5.0;
            case "Celsius":
            default:
                return valueInCelsius;
        }
    }
}
