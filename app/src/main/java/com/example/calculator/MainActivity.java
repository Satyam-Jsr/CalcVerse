package com.example.calculator;

import android.app.Dialog;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private MaterialButton btnCalculator, btnConverter;
    private ImageButton btnMoreOptions;
    private MaterialToolbar toolbar;
    private ViewPagerAdapter viewPagerAdapter;

    // History-related variables
    private List<String> calculationHistory = new ArrayList<>();
    private HistoryAdapter historyAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initializeViews();

        // Setup ViewPager and Adapter
        setupViewPager();

        // Setup top bar navigation
        setupTopBarNavigation();

        // Setup theme-based colors
        setupThemeBasedColors();
    }

    private void initializeViews() {
        viewPager = findViewById(R.id.viewPager);
        btnCalculator = findViewById(R.id.btnCalculator);
        btnConverter = findViewById(R.id.btnConverter);
        btnMoreOptions = findViewById(R.id.btnMoreOptions);
        toolbar = findViewById(R.id.toolbar);
    }

    private void setupViewPager() {
        viewPagerAdapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(viewPagerAdapter);

        // Sync ViewPager with button selection
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateButtonSelection(position);
            }
        });
    }

    private void setupTopBarNavigation() {
        // Set initial button states
        updateButtonSelection(0);

        // Calculator button click listener
        btnCalculator.setOnClickListener(v -> {
            viewPager.setCurrentItem(0);
            updateButtonSelection(0);
        });

        // Converter button click listener
        btnConverter.setOnClickListener(v -> {
            viewPager.setCurrentItem(1);
            updateButtonSelection(1);
        });

        // More options button click listener
        btnMoreOptions.setOnClickListener(v -> showHistoryDialog());
    }

    private void updateButtonSelection(int position) {
        // Check current theme mode
        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        boolean isDarkMode = currentNightMode == Configuration.UI_MODE_NIGHT_YES;

        if (position == 0) {
            // Calculator selected
            btnCalculator.setBackgroundTintList(getColorStateList(isDarkMode ? R.color.top_bar_button_background_selected_dark : R.color.top_bar_button_background_selected_light));
            btnConverter.setBackgroundTintList(getColorStateList(isDarkMode ? R.color.top_bar_button_background_unselected_dark : R.color.top_bar_button_background_unselected_light));
        } else {
            // Converter selected
            btnConverter.setBackgroundTintList(getColorStateList(isDarkMode ? R.color.top_bar_button_background_selected_dark : R.color.top_bar_button_background_selected_light));
            btnCalculator.setBackgroundTintList(getColorStateList(isDarkMode ? R.color.top_bar_button_background_unselected_dark : R.color.top_bar_button_background_unselected_light));
        }

        // Set text colors based on theme mode
        if (isDarkMode) {
            btnCalculator.setTextColor(Color.WHITE);
            btnConverter.setTextColor(Color.WHITE);
            btnMoreOptions.setColorFilter(Color.WHITE);
        } else {
            btnCalculator.setTextColor(Color.BLACK);
            btnConverter.setTextColor(Color.BLACK);
            btnMoreOptions.setColorFilter(Color.BLACK);
        }
    }

    private void setupThemeBasedColors() {
        // Check current theme mode
        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        boolean isDarkMode = currentNightMode == Configuration.UI_MODE_NIGHT_YES;

        // Set initial button colors
        updateButtonSelection(viewPager.getCurrentItem());
    }

    public void addToHistory(String calculation) {
        calculationHistory.add(calculation);
        if (historyAdapter != null) {
            historyAdapter.notifyItemInserted(calculationHistory.size() - 1);
        }
    }

    private void showHistoryDialog() {
        // Create dialog
        Dialog historyDialog = new Dialog(this);
        historyDialog.setContentView(R.layout.dialog_history);

        // Setup RecyclerView
        RecyclerView historyRecyclerView = historyDialog.findViewById(R.id.historyRecyclerView);
        historyAdapter = new HistoryAdapter(calculationHistory);
        historyRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        historyRecyclerView.setAdapter(historyAdapter);

        // Setup Clear History Button
        MaterialButton btnClearHistory = historyDialog.findViewById(R.id.btnClearHistory);
        btnClearHistory.setOnClickListener(v -> {
            calculationHistory.clear();
            historyAdapter.notifyDataSetChanged();
        });

        // Show dialog
        historyDialog.show();
    }
}