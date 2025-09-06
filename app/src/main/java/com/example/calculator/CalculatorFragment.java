package com.example.calculator;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.text.DecimalFormat;

public class CalculatorFragment extends Fragment {
    // Constant symbols
    private static final char ADDITION = '+';
    private static final char SUBTRACTION = '-';
    private static final char MULTIPLICATION = '*';
    private static final char DIVISION = '/';
    private static final char PERCENT = '%';

    // Display and calculation constants
    private static final double MAX_DISPLAY_NUMBER = 1e10; // Threshold for scientific notation

    // UI Components
    private TextView inputdisplay, outputdisplay;
    private Button buttonDot;
    private Button buttonAdd;
    private Button buttonSubtract;
    private Button buttonMultiply;
    private Button buttonDivide;
    private Button buttonPercent;
    private Button buttonClear;
    private Button buttonOff;
    private Button buttonEqual;
    private Button buttonAC;

    // Calculation Variables
    private String currentExpression = "";
    private DecimalFormat decimalFormat;
    private boolean isNewCalculation = true;

    // Store the view to be used in setupNumberButtonListeners
    private View fragmentView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the fragment layout
        fragmentView = inflater.inflate(R.layout.fragment_calculator, container, false);

        // Initialize views
        initializeViews(fragmentView);
        
        // Setup decimal formatting
        setupDecimalFormat();
        
        // Setup button listeners
        setupButtonListeners();

        return fragmentView;
    }

    private void initializeViews(View view) {
        // Calculator Display
        inputdisplay = view.findViewById(R.id.input);
        outputdisplay = view.findViewById(R.id.output);

        // Operation Buttons
        buttonAdd = view.findViewById(R.id.add);
        buttonSubtract = view.findViewById(R.id.subtract);
        buttonMultiply = view.findViewById(R.id.multiply);
        buttonDivide = view.findViewById(R.id.divide);
        buttonPercent = view.findViewById(R.id.percent);
        buttonDot = view.findViewById(R.id.dot);
        buttonClear = view.findViewById(R.id.clear);
        buttonOff = view.findViewById(R.id.off);
        buttonEqual = view.findViewById(R.id.equal);
        buttonAC = view.findViewById(R.id.butnAC);

        // Number button click listeners
        int[] buttonIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, 
                           R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        
        for (int buttonId : buttonIds) {
            Button button = view.findViewById(buttonId);
            button.setOnClickListener(v -> {
                addToExpression(button.getText().toString());
            });
        }
    }

    private void setupDecimalFormat() {
        // Improved decimal formatting for large and small numbers
        decimalFormat = new DecimalFormat("0.###############E0");
        decimalFormat.setMaximumFractionDigits(15);
        decimalFormat.setMinimumFractionDigits(0);
        decimalFormat.setGroupingUsed(false);
    }

    private void setupButtonListeners() {
        // Operation Button Listeners
        setupOperationButtonListeners();
        
        // Utility Button Listeners
        setupUtilityButtonListeners();
    }

    private void setupOperationButtonListeners() {
        // Operation button listeners
        buttonAdd.setOnClickListener(v -> addToExpression("+"));
        buttonSubtract.setOnClickListener(v -> addToExpression("-"));
        buttonMultiply.setOnClickListener(v -> addToExpression("x"));
        buttonDivide.setOnClickListener(v -> addToExpression("/"));
        buttonPercent.setOnClickListener(v -> addToExpression("%"));
    }

    private void setupUtilityButtonListeners() {
        buttonDot.setOnClickListener(v -> {
            if (!currentExpression.contains(".") || 
                (currentExpression.matches(".*[+\\-x/].*") && 
                 !currentExpression.substring(currentExpression.lastIndexOf(getLastOperator())).contains("."))) {
                addToExpression(".");
            }
        });

        buttonClear.setOnClickListener(v -> {
            if (!currentExpression.isEmpty()) {
                currentExpression = currentExpression.substring(0, currentExpression.length() - 1);
                updateDisplay();
            }
        });

        buttonAC.setOnClickListener(v -> {
            currentExpression = "";
            isNewCalculation = true;
            updateDisplay();
        });

        buttonOff.setOnClickListener(v -> requireActivity().finish());

        buttonEqual.setOnClickListener(v -> {
            if (!currentExpression.isEmpty()) {
                double result = evaluateExpression(currentExpression);
                if (!Double.isNaN(result) && !Double.isInfinite(result)) {
                    // Add calculation to history
                    String calculation = currentExpression + " = " + formatNumberForDisplay(result);
                    if (getActivity() instanceof MainActivity) {
                        ((MainActivity) getActivity()).addToHistory(calculation);
                    }
                    
                    currentExpression = formatNumberForDisplay(result);
                    isNewCalculation = true;
                    updateDisplay();
                }
            }
        });
    }

    private void addToExpression(String value) {
        // Prevent multiple operators in sequence
        if (value.matches("[+\\-x/]")) {
            if (currentExpression.isEmpty() || currentExpression.matches(".*[+\\-x/]$")) {
                return; // Don't add operator if expression is empty or ends with operator
            }
        }
        
        if (isNewCalculation && !value.matches("[+\\-x/]")) {
            currentExpression = value;
            isNewCalculation = false;
        } else {
            currentExpression += value;
        }
        updateDisplay();
    }


    private void updateDisplay() {
        inputdisplay.setText(currentExpression);
        
        if (!currentExpression.isEmpty() && currentExpression.matches(".*\\d+.*")) {
            try {
                double result = evaluateExpression(currentExpression);
                if (!Double.isNaN(result) && !Double.isInfinite(result)) {
                    outputdisplay.setText(formatNumberForDisplay(result));
                } else {
                    outputdisplay.setText("");
                }
            } catch (Exception e) {
                outputdisplay.setText("");
            }
        } else {
            outputdisplay.setText("");
        }
    }

    private double evaluateExpression(String expression) {
        try {
            expression = expression.replace("x", "*");
            
            // Handle multiple operations by evaluating left to right
            String[] tokens = expression.split("(?=[+\\-*/])|(?<=[+\\-*/])");
            if (tokens.length < 3) {
                return Double.parseDouble(expression);
            }
            
            double result = Double.parseDouble(tokens[0]);
            for (int i = 1; i < tokens.length; i += 2) {
                if (i + 1 < tokens.length) {
                    String operator = tokens[i];
                    double operand = Double.parseDouble(tokens[i + 1]);
                    
                    switch (operator) {
                        case "+":
                            result += operand;
                            break;
                        case "-":
                            result -= operand;
                            break;
                        case "*":
                            result *= operand;
                            break;
                        case "/":
                            if (operand != 0) {
                                result /= operand;
                            } else {
                                return Double.NaN;
                            }
                            break;
                    }
                }
            }
            return result;
        } catch (Exception e) {
            return Double.NaN;
        }
    }


    private String getLastOperator() {
        for (int i = currentExpression.length() - 1; i >= 0; i--) {
            char c = currentExpression.charAt(i);
            if (c == '+' || c == '-' || c == 'x' || c == '/') {
                return String.valueOf(c);
            }
        }
        return "";
    }

    private String formatNumberForDisplay(double number) {
        if (Double.isNaN(number)) {
            return "0";
        }
        
        // Check if number is too large for standard display
        if (Math.abs(number) > MAX_DISPLAY_NUMBER) {
            // Use scientific notation
            return decimalFormat.format(number);
        }
        
        // For more readable numbers, use standard notation with limited decimal places
        DecimalFormat readableFormat = new DecimalFormat("#,##0.###############");
        readableFormat.setMaximumFractionDigits(10);
        readableFormat.setMinimumFractionDigits(0);
        
        // Ensure full number is displayed without truncation
        readableFormat.setGroupingUsed(false);
        
        return readableFormat.format(number);
    }

}
