package com.ultrapro4addnow.buildcalc;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class PaintFragment extends Fragment {

    EditText inputArea, inputCoverage;
    TextView textPaintResult, textPaintInfo;
    Button btnCalculate, btnReset;

    public PaintFragment() {}

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_paint, container, false);

        inputArea = root.findViewById(R.id.inputAreaPaint);
        inputCoverage = root.findViewById(R.id.inputCoverage);

        textPaintResult = root.findViewById(R.id.textPaintResult);
        textPaintInfo = root.findViewById(R.id.textPaintInfo);

        btnCalculate = root.findViewById(R.id.btnCalculatePaint);
        btnReset = root.findViewById(R.id.btnResetPaint);

        btnCalculate.setOnClickListener(v -> calculate());
        btnReset.setOnClickListener(v -> reset());

        return root;
    }

    private void calculate() {
        String aS = inputArea.getText().toString();
        String cS = inputCoverage.getText().toString();

        if (aS.isEmpty() || cS.isEmpty()) {
            Toast.makeText(getContext(), "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double area = Double.parseDouble(aS);
            double coverage = Double.parseDouble(cS);

            double litres = area / coverage;
            double cansNeeded = Math.ceil(litres);

            textPaintResult.setText(String.format("Paint Needed: %.2f L", litres));
            textPaintInfo.setText(String.format("Buy: %.0f L", cansNeeded));

        } catch (Exception e) {
            Toast.makeText(getContext(), "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }

    private void reset() {
        inputArea.setText("");
        inputCoverage.setText("");
        textPaintResult.setText(getString(R.string.paint_result));
        textPaintInfo.setText("");
    }
}
