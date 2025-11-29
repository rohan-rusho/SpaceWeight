package com.overdevx.imageresizer;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextWeight;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSpaceWeightResult;
    private String resultText = "";

    private static final String[] PLANETS = {
            "Mercury", "Venus", "Earth", "Mars", "Jupiter",
            "Saturn", "Uranus", "Neptune"
    };
    private static final double[] MULTIPLIERS = {
            0.38, 0.91, 1.00, 0.38, 2.34, 1.06, 0.92, 1.19
    };

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextWeight = findViewById(R.id.editTextWeight);
        btnCalc = findViewById(R.id.btnCalculateSpaceWeight);
        btnCopy = findViewById(R.id.btnCopySpaceWeight);
        btnShare = findViewById(R.id.btnShareSpaceWeight);
        btnReset = findViewById(R.id.btnResetSpaceWeight);
        resultCard = findViewById(R.id.resultCardSpaceWeight);
        textSpaceWeightResult = findViewById(R.id.textSpaceWeightResult);

        resultCard.setVisibility(View.VISIBLE);
        textSpaceWeightResult.setText("Planet weights will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateWeights();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateWeights() {
        String weightStr = editTextWeight.getText().toString().trim();

        if (weightStr.isEmpty()) {
            Toast.makeText(this, "Please enter your weight on Earth.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double earthWeight = Double.parseDouble(weightStr);
            if (earthWeight <= 0) {
                Toast.makeText(this, "Weight must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < PLANETS.length; i++) {
                double planetWeight = earthWeight * MULTIPLIERS[i];
                sb.append(PLANETS[i]).append(": ")
                        .append(format.format(planetWeight)).append("\n");
            }
            resultText = sb.toString().trim();
            textSpaceWeightResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
            // Input is NOT cleared on calculate
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SpaceWeight Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextWeight.setText("");
        resultText = "";
        textSpaceWeightResult.setText("Planet weights will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}