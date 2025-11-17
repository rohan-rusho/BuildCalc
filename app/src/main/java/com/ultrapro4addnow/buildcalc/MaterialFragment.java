package com.ultrapro4addnow.buildcalc;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class MaterialFragment extends Fragment {

    EditText inputArea, inputCement, inputSand;
    TextView textMaterialResult, textMaterialInfo;
    Button btnCalculate, btnReset;

    public MaterialFragment() {}

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_material, container, false);

        inputArea = root.findViewById(R.id.inputAreaMaterial);
        inputCement = root.findViewById(R.id.inputCement);
        inputSand = root.findViewById(R.id.inputSand);
        textMaterialResult = root.findViewById(R.id.textMaterialResult);
        textMaterialInfo = root.findViewById(R.id.textMaterialInfo);
        btnCalculate = root.findViewById(R.id.btnCalculateMaterial);
        btnReset = root.findViewById(R.id.btnResetMaterial);

        btnCalculate.setOnClickListener(v -> calculate());
        btnReset.setOnClickListener(v -> reset());

        return root;
    }

    private void calculate() {
        String aS = inputArea.getText().toString();
        String cS = inputCement.getText().toString();
        String sS = inputSand.getText().toString();

        if (aS.isEmpty() || cS.isEmpty() || sS.isEmpty()) {
            Toast.makeText(getContext(), "Please enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double area = Double.parseDouble(aS);
            double cementPerSq = Double.parseDouble(cS);
            double sandPerSq = Double.parseDouble(sS);

            double totalCement = area * cementPerSq;
            double totalSand = area * sandPerSq;

            textMaterialResult.setText(String.format("Materials for %.2f m²", area));
            textMaterialInfo.setText(
                    "Cement: " + String.format("%.2f bags", totalCement) +
                            "\nSand: " + String.format("%.2f m³", totalSand)
            );
        } catch (Exception e) {
            Toast.makeText(getContext(), "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }

    private void reset() {
        inputArea.setText("");
        inputCement.setText("");
        inputSand.setText("");

        textMaterialResult.setText(getString(R.string.material_result));
        textMaterialInfo.setText("");
    }
}
