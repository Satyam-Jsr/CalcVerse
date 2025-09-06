package com.example.calculator;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.text.Editable;
import android.text.TextWatcher;
import java.text.DecimalFormat;
import android.util.Log;
import android.content.res.Configuration;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import android.widget.AdapterView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public abstract class ConversionBaseActivity extends AppCompatActivity {
    protected Spinner spinnerFrom, spinnerTo;
    protected EditText inputValue, outputValue;
    protected Button convertButton;
    protected Toolbar toolbar;
    private TextView conversionType1, conversionType2;

    // Decimal formatter for consistent number display
    private DecimalFormat decimalFormat = new DecimalFormat("#.########");

    // Flag to prevent recursive conversion
    private boolean isConversionInProgress = false;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceId());

        // Initialize views
        initializeViews();

        // Setup toolbar
        setupToolbar();

        // Setup theme-based colors
        setupThemeBasedColors();

        // Setup spinners
        setupSpinners();

        // Setup conversion listeners
        setupConversionListeners();

        // Setup conversion button
        setupConversionButton();
    }

    protected abstract int getLayoutResourceId();

    private void initializeViews() {
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        inputValue = findViewById(R.id.inputValue);
        convertButton = findViewById(R.id.convertButton);
        outputValue = findViewById(R.id.outputValue);
        toolbar = findViewById(R.id.toolbar);
        
        // New conversion type views
        conversionType1 = findViewById(R.id.conversionType1);
        conversionType2 = findViewById(R.id.conversionType2);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            
            // Remove "Conversion" text and keep only the type
            String conversionTitle = getConversionTitle();
            String cleanTitle = conversionTitle.replace(" Conversion", "");
            
            // Set only the current conversion type in the first TextView
            conversionType1.setText(cleanTitle);

            // Check current theme mode
            int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
            boolean isDarkMode = currentNightMode == Configuration.UI_MODE_NIGHT_YES;

            // Set text colors based on theme mode
            if (isDarkMode) {
                // Dark mode: white text
                conversionType1.setTextColor(Color.WHITE);
                conversionType2.setTextColor(Color.LTGRAY);
            } else {
                // Light mode: black text
                conversionType1.setTextColor(Color.BLACK);
                conversionType2.setTextColor(Color.DKGRAY);
            }
        }
    }

    // Modify the method to return the full title (with "Conversion")
    protected abstract String getConversionTitle();

    private void setupSpinners() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
            this, 
            getUnitsArrayResourceId(), 
            android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);
    }

    protected abstract int getUnitsArrayResourceId();

    private void setupConversionListeners() {
        // Add text change listener to input value
        inputValue.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (!isConversionInProgress) {
                    performConversionFromInput();
                }
            }
        });

        // Add text change listener to output value
        outputValue.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (!isConversionInProgress) {
                    performConversionFromOutput();
                }
            }
        });

        // Add spinner selection listeners
        spinnerFrom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                performConversionFromInput();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerTo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                performConversionFromInput();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void performConversionFromInput() {
        if (isConversionInProgress) return;

        try {
            isConversionInProgress = true;

            // Get current values
            String fromUnit = spinnerFrom.getSelectedItem().toString();
            String toUnit = spinnerTo.getSelectedItem().toString();
            
            // Check if input is empty or contains only a decimal point
            String inputText = inputValue.getText().toString().trim();
            if (inputText.isEmpty() || inputText.equals(".")) {
                outputValue.setText("");
                isConversionInProgress = false;
                return;
            }

            // Parse input value
            double inputVal = Double.parseDouble(inputText);
            
            // Perform conversion
            double result = performConversion(inputVal, fromUnit, toUnit);
            
            // Format and set output
            outputValue.setText(decimalFormat.format(result));
        } catch (NumberFormatException | NullPointerException e) {
            // Log the error for debugging
            Log.e("ConversionError", "Error in input conversion", e);
            
            // Clear output on invalid input
            outputValue.setText("");
        } finally {
            isConversionInProgress = false;
        }
    }

    private void performConversionFromOutput() {
        if (isConversionInProgress) return;

        try {
            isConversionInProgress = true;

            // Get current values
            String fromUnit = spinnerTo.getSelectedItem().toString();
            String toUnit = spinnerFrom.getSelectedItem().toString();
            
            // Check if output is empty or contains only a decimal point
            String outputText = outputValue.getText().toString().trim();
            if (outputText.isEmpty() || outputText.equals(".")) {
                inputValue.setText("");
                isConversionInProgress = false;
                return;
            }

            // Parse output value
            double outputVal = Double.parseDouble(outputText);
            
            // Perform reverse conversion
            double result = performConversion(outputVal, fromUnit, toUnit);
            
            // Format and set input
            inputValue.setText(decimalFormat.format(result));
        } catch (NumberFormatException | NullPointerException e) {
            // Log the error for debugging
            Log.e("ConversionError", "Error in output conversion", e);
            
            // Clear input on invalid input
            inputValue.setText("");
        } finally {
            isConversionInProgress = false;
        }
    }

    protected void setupConversionButton() {
        convertButton.setOnClickListener(v -> {
            try {
                double value = Double.parseDouble(inputValue.getText().toString());
                String fromUnit = spinnerFrom.getSelectedItem().toString();
                String toUnit = spinnerTo.getSelectedItem().toString();
                
                double result = performConversion(value, fromUnit, toUnit);
                
                outputValue.setText(String.format("%.4f %s", result, toUnit));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Abstract method to be implemented by subclasses
    protected abstract double performConversion(double value, String fromUnit, String toUnit);

    private void setupThemeBasedColors() {
        // Check current theme mode
        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        boolean isDarkMode = currentNightMode == Configuration.UI_MODE_NIGHT_YES;

        // Update conversion type text colors
        if (isDarkMode) {
            // Dark mode: white text
            conversionType1.setTextColor(Color.WHITE);
            conversionType2.setTextColor(Color.LTGRAY);
            convertButton.setTextColor(Color.WHITE);
            convertButton.setBackgroundTintList(ColorStateList.valueOf(Color.DKGRAY));
        } else {
            // Light mode: black text
            conversionType1.setTextColor(Color.BLACK);
            conversionType2.setTextColor(Color.DKGRAY);
            convertButton.setTextColor(Color.BLACK);
            convertButton.setBackgroundTintList(ColorStateList.valueOf(Color.LTGRAY));
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
