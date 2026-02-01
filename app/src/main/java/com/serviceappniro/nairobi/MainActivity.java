package com.serviceappniro.nairobi;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNumberA, editTextNumberB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textGCDCalcResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNumberA = findViewById(R.id.editTextNumberA);
        editTextNumberB = findViewById(R.id.editTextNumberB);
        btnCalculate = findViewById(R.id.btnCalculateGCDCalc);
        btnCopy = findViewById(R.id.btnCopyGCDCalc);
        btnShare = findViewById(R.id.btnShareGCDCalc);
        btnReset = findViewById(R.id.btnResetGCDCalc);
        resultCard = findViewById(R.id.resultCardGCDCalc);
        textGCDCalcResult = findViewById(R.id.textGCDCalcResult);

        resultCard.setVisibility(View.VISIBLE);
        textGCDCalcResult.setText("GCD value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGCD();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateGCD() {
        String aStr = editTextNumberA.getText().toString().trim();
        String bStr = editTextNumberB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int a = Integer.parseInt(aStr);
            int b = Integer.parseInt(bStr);

            if (a <= 0 || b <= 0) {
                resultText = "Both numbers must be positive integers.";
            } else {
                int gcd = gcd(a, b);
                resultText = String.format("GCD: %d\nA: %d, B: %d", gcd, a, b);
            }
            textGCDCalcResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("GCDCalc Result", resultText);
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
        editTextNumberA.setText("");
        editTextNumberB.setText("");
        resultText = "";
        textGCDCalcResult.setText("GCD value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}