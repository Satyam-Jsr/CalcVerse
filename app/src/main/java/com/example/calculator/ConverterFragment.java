package com.example.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class ConverterFragment extends Fragment {
    // Card Views
    private MaterialCardView cardLength, cardTemperature, cardMass, 
                              cardArea, cardDateDiff, cardBMI;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the fragment layout
        View view = inflater.inflate(R.layout.fragment_converter, container, false);

        // Initialize views
        initializeViews(view);

        // Setup card click listeners
        setupCardClickListeners();

        return view;
    }

    private void initializeViews(View view) {
        // Card Views
        cardLength = view.findViewById(R.id.cardLength);
        cardTemperature = view.findViewById(R.id.cardTemperature);
        cardMass = view.findViewById(R.id.cardMass);
        cardArea = view.findViewById(R.id.cardArea);
        cardDateDiff = view.findViewById(R.id.cardDateDiff);
        cardBMI = view.findViewById(R.id.cardBMI);
    }

    private void setupCardClickListeners() {
        cardLength.setOnClickListener(v -> startConversionActivity(LengthConversionActivity.class));
        cardTemperature.setOnClickListener(v -> startConversionActivity(TemperatureConversionActivity.class));
        cardMass.setOnClickListener(v -> startConversionActivity(MassConversionActivity.class));
        cardArea.setOnClickListener(v -> startConversionActivity(AreaConversionActivity.class));
        cardDateDiff.setOnClickListener(v -> startConversionActivity(DateDiffConversionActivity.class));
        cardBMI.setOnClickListener(v -> startConversionActivity(BMIConversionActivity.class));
    }

    private void startConversionActivity(Class<?> activityClass) {
        Intent intent = new Intent(requireContext(), activityClass);
        startActivity(intent);
    }
}
