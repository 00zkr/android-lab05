package com.example.lab05;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Locale;

public class DistanceFragment extends Fragment {

    private static final double KM_TO_MILES = 0.621371;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_distance, container, false);

        EditText input = view.findViewById(R.id.etDistInput);
        RadioButton kmToMiles = view.findViewById(R.id.rbKmToMiles);
        TextView result = view.findViewById(R.id.tvDistResult);

        view.findViewById(R.id.btnConvertDist).setOnClickListener(v -> {
            String rawValue = input.getText().toString().trim();
            if (TextUtils.isEmpty(rawValue)) {
                Toast.makeText(getContext(), "Enter a distance first", Toast.LENGTH_SHORT).show();
                return;
            }

            double value = Double.parseDouble(rawValue);
            boolean fromKm = kmToMiles.isChecked();
            double converted = fromKm ? value * KM_TO_MILES : value / KM_TO_MILES;
            String unit = fromKm ? "mi" : "km";

            result.setText(String.format(Locale.US, "Result: %.2f %s", converted, unit));
        });

        return view;
    }
}
