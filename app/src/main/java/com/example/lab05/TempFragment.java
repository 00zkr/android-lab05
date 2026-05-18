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

public class TempFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_temp, container, false);

        EditText input = view.findViewById(R.id.etTempInput);
        RadioButton celsiusToFahrenheit = view.findViewById(R.id.rbCtoF);
        TextView result = view.findViewById(R.id.tvTempResult);

        view.findViewById(R.id.btnConvertTemp).setOnClickListener(v -> {
            String rawValue = input.getText().toString().trim();
            if (TextUtils.isEmpty(rawValue)) {
                Toast.makeText(getContext(), "Enter a temperature first", Toast.LENGTH_SHORT).show();
                return;
            }

            double value = Double.parseDouble(rawValue);
            boolean fromCelsius = celsiusToFahrenheit.isChecked();
            double converted = fromCelsius ? (value * 9 / 5) + 32 : (value - 32) * 5 / 9;
            String unit = fromCelsius ? "F" : "C";

            result.setText(String.format(Locale.US, "Result: %.2f %s", converted, unit));
        });

        return view;
    }
}
