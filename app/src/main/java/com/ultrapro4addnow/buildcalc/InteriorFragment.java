package com.ultrapro4addnow.buildcalc;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class InteriorFragment extends Fragment {

    EditText inputItems, inputCost;
    TextView textInteriorResult, textInteriorInfo;
    Button btnCalculate, btnReset;

    public InteriorFragment() {}

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_interior, container, false);

        inputItems = root.findViewById(R.id.inputItemsInterior);
        inputCost = root.findViewById(R.id.inputCostInterior);

        textInteriorResult = root.findViewById(R.id.textInteriorResult);
        textInteriorInfo = root.findViewById(R.id.textInteriorInfo);

        btnCalculate = root.findViewById(R.id.btnCalculateInterior);
        btnReset = root.findViewById(R.id.btnResetInterior);

        btnCalculate.setOnClickListener(v -> calculate());
        btnReset.setOnClickListener(v -> reset());

        return root;
    }

    private void calculate() {
        String nS = inputItems.getText().toString();
        String cS = inputCost.getText().toString();

        if (nS.isEmpty() || cS.isEmpty()) {
            Toast.makeText(getContext(), "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int n = Integer.parseInt(nS);
            double cost = Double.parseDouble(cS);

            double base = n * cost;
            double contingency = base * 0.10;
            double total = base + contingency;

            textInteriorResult.setText(String.format("Total Budget: ₹ %.2f", total));
            textInteriorInfo.setText(
                    "Items: " + n +
                            "\nBase Cost: ₹ " + String.format("%.2f", base) +
                            "\nContingency (10%): ₹ " + String.format("%.2f", contingency)
            );

        } catch (Exception e) {
            Toast.makeText(getContext(), "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }

    private void reset() {
        inputItems.setText("");
        inputCost.setText("");

        textInteriorResult.setText(getString(R.string.interior_result));
        textInteriorInfo.setText("");
    }
}
