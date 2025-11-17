package com.ultrapro4addnow.buildcalc;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class TileFragment extends Fragment {

    EditText inputLength, inputWidth, inputTileSize;
    TextView textTileResult, textTileInfo;
    Button btnCalculate, btnReset;

    public TileFragment() {}

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_tile, container, false);

        inputLength = root.findViewById(R.id.inputLengthTile);
        inputWidth = root.findViewById(R.id.inputWidthTile);
        inputTileSize = root.findViewById(R.id.inputTileSize);
        textTileResult = root.findViewById(R.id.textTileResult);
        textTileInfo = root.findViewById(R.id.textTileInfo);
        btnCalculate = root.findViewById(R.id.btnCalculateTile);
        btnReset = root.findViewById(R.id.btnResetTile);

        btnCalculate.setOnClickListener(v -> calculate());
        btnReset.setOnClickListener(v -> reset());

        return root;
    }

    private void calculate() {
        String lS = inputLength.getText().toString();
        String wS = inputWidth.getText().toString();
        String tS = inputTileSize.getText().toString();

        if (lS.isEmpty() || wS.isEmpty() || tS.isEmpty()) {
            Toast.makeText(getContext(), "Enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double length = Double.parseDouble(lS);
            double width = Double.parseDouble(wS);
            double tileCM = Double.parseDouble(tS);

            double area = length * width;             // m²
            double tileM = tileCM / 100.0;            // convert cm → m
            double tileArea = tileM * tileM;          // tile m²

            double needed = Math.ceil(area / tileArea);

            textTileResult.setText(String.format("Total Area: %.2f m²", area));
            textTileInfo.setText(
                    String.format("Tile Size: %.0f cm\nTiles Needed: %.0f", tileCM, needed)
            );

        } catch (Exception e) {
            Toast.makeText(getContext(), "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }

    private void reset() {
        inputLength.setText("");
        inputWidth.setText("");
        inputTileSize.setText("");

        textTileResult.setText(getString(R.string.tile_result));
        textTileInfo.setText("");
    }
}
