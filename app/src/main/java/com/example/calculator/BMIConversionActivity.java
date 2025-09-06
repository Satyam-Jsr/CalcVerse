package com.example.calculator;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class BMIConversionActivity extends ConversionBaseActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Customize the base layout for BMI calculation
        spinnerFrom.setVisibility(android.view.View.GONE);
        spinnerTo.setVisibility(android.view.View.GONE);
    }

    @Override
    protected int getLayoutResourceId() {
        return R.layout.activity_conversion_base;
    }

    @Override
    protected String getConversionTitle() {
        return "BMI Calculator";
    }

    @Override
    protected int getUnitsArrayResourceId() {
        return R.array.bmi_units; // You'll need to add this to arrays.xml
    }

    @Override
    protected void setupConversionButton() {
        convertButton.setText("Calculate BMI");
        convertButton.setOnClickListener(v -> {
            try {
                double height = Double.parseDouble(inputValue.getText().toString());
                double weight = Double.parseDouble(outputValue.getText().toString());
                
                // BMI calculation (assuming height in meters and weight in kg)
                double bmi = weight / (height * height);
                
                String bmiCategory;
                if (bmi < 18.5) bmiCategory = "Underweight";
                else if (bmi < 25) bmiCategory = "Normal weight";
                else if (bmi < 30) bmiCategory = "Overweight";
                else bmiCategory = "Obese";
                
                outputValue.setText(String.format("BMI: %.1f\nCategory: %s", bmi, bmiCategory));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            }
        });

        // Customize input hints
        inputValue.setHint("Height (meters)");
        outputValue.setHint("Weight (kg)");
        inputValue.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        outputValue.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
    }

    @Override
    protected double performConversion(double value, String fromUnit, String toUnit) {
        // Not used for BMI calculation
        return value;
    }
}
