package com.example.calculator;

import android.app.DatePickerDialog;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;

public class DateDiffConversionActivity extends AppCompatActivity {
    private Button btnFromDate, btnToDate;
    private Button calculateButton;
    private TextView resultTextView;
    private Toolbar toolbar;

    private LocalDate fromDate;
    private LocalDate toDate;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy");

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Set the theme
        setTheme(R.style.Theme_Calculator);
        
        // Set the content view
        setContentView(R.layout.activity_date_diff_conversion);
        
        // Initialize views
        initializeViews();
        
        // Setup listeners
        setupDatePickerListeners();
        
        // Setup calculate button
        setupCalculateButton();
    }

    private void initializeViews() {
        btnFromDate = findViewById(R.id.btnFromDate);
        btnToDate = findViewById(R.id.btnToDate);
        calculateButton = findViewById(R.id.calculateButton);
        resultTextView = findViewById(R.id.resultTextView);
        toolbar = findViewById(R.id.toolbar);

        // Setup toolbar with back navigation and correct title
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Date Difference");
        }

        // Set initial dates to today
        fromDate = LocalDate.now();
        toDate = LocalDate.now();
        updateDateButtons();
    }

    private void setupDatePickerListeners() {
        btnFromDate.setOnClickListener(v -> showDatePickerDialog(true));
        btnToDate.setOnClickListener(v -> showDatePickerDialog(false));
    }

    private void showDatePickerDialog(boolean isFromDate) {
        // Determine current theme
        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        boolean isDarkMode = currentNightMode == Configuration.UI_MODE_NIGHT_YES;

        // Get current date
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // Create DatePickerDialog with theme-based colors
        DatePickerDialog datePickerDialog = new DatePickerDialog(
            this, 
            (view, selectedYear, selectedMonth, selectedDay) -> {
                // Update the appropriate date
                LocalDate selectedDate = LocalDate.of(selectedYear, selectedMonth + 1, selectedDay);
                
                if (isFromDate) {
                    fromDate = selectedDate;
                } else {
                    toDate = selectedDate;
                }
                
                // Update button text
                updateDateButtons();
            }, 
            year, month, day
        );

        // Customize dialog colors based on theme
        datePickerDialog.setOnShowListener(dialogInterface -> {
            // Get the DatePicker
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(
                isDarkMode ? Color.WHITE : Color.BLACK
            );
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(
                isDarkMode ? Color.WHITE : Color.BLACK
            );
        });

        // Show the dialog
        datePickerDialog.show();
    }

    private void updateDateButtons() {
        // Update From Date button
        btnFromDate.setText(fromDate.format(DATE_FORMATTER));
        
        // Update To Date button
        btnToDate.setText(toDate.format(DATE_FORMATTER));
    }

    private void setupCalculateButton() {
        calculateButton.setOnClickListener(v -> {
            try {
                // Calculate difference
                long daysBetween = Math.abs(ChronoUnit.DAYS.between(fromDate, toDate));
                long yearsBetween = Math.abs(ChronoUnit.YEARS.between(fromDate, toDate));
                long monthsBetween = Math.abs(ChronoUnit.MONTHS.between(fromDate, toDate));

                // Format result
                String result = String.format("Difference:\n%d days\n%d months\n%d years", 
                    daysBetween, monthsBetween, yearsBetween);

                // Display result
                resultTextView.setText(result);
            } catch (Exception e) {
                Toast.makeText(this, "Error calculating date difference", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle back navigation
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
