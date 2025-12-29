package com.example.s70315_soalan1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgPercentage;
    private EditText billAmount;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rgPercentage = findViewById(R.id.rgPercentage);
        billAmount = findViewById(R.id.billAmount);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(v -> {
            String billInput = billAmount.getText().toString().trim();

            if (billInput.isEmpty()) {
                Toast.makeText(this, "Bill amount must not be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            double bill;
            try {
                bill = Double.parseDouble(billInput);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid bill amount", Toast.LENGTH_SHORT).show();
                return;
            }

            if (bill <= 0) {
                Toast.makeText(this, "Bill amount must be greater than 0", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = rgPercentage.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "A tip percentage must be selected", Toast.LENGTH_SHORT).show();
                return;
            }

            double tipPercent = 0;
            if (selectedId == R.id.rb5) {
                tipPercent = 5;
            } else if (selectedId == R.id.rb10) {
                tipPercent = 10;
            } else if (selectedId == R.id.rb15) {
                tipPercent = 15;
            }

            double tip = bill * (tipPercent / 100.0);

            String resultMessage = String.format(Locale.getDefault(), "Tip Amount: RM%.2f", tip);
            Toast.makeText(this, resultMessage, Toast.LENGTH_LONG).show();
        });
    }
}
