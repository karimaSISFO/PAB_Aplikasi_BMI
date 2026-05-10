package com.example.a13120240038_b1_karima;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtBerat, edtTinggi;
    RadioGroup radioGroupGender;
    TextView txtHasil, txtKategori;
    Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtBerat = findViewById(R.id.edtBerat);
        edtTinggi = findViewById(R.id.edtTinggi);

        radioGroupGender = findViewById(R.id.radioGroupGender);

        txtHasil = findViewById(R.id.txtHasil);
        txtKategori = findViewById(R.id.txtKategori);

        btnReset = findViewById(R.id.btnReset);

        // Event saat text berubah
        edtBerat.addTextChangedListener(textWatcher);
        edtTinggi.addTextChangedListener(textWatcher);

        // Event radio button
        radioGroupGender.setOnCheckedChangeListener((group, checkedId) -> hitungBMI());

        // Tombol reset
        btnReset.setOnClickListener(v -> {
            edtBerat.setText("");
            edtTinggi.setText("");
            radioGroupGender.clearCheck();

            txtHasil.setText("BMI : 0");
            txtKategori.setText("Kategori : -");
        });
    }

    TextWatcher textWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {

        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            hitungBMI();
        }

        @Override
        public void afterTextChanged(Editable s) {

        }
    };

    private void hitungBMI() {

        String beratStr = edtBerat.getText().toString();
        String tinggiStr = edtTinggi.getText().toString();

        if (beratStr.isEmpty() || tinggiStr.isEmpty()) {
            txtHasil.setText("BMI : 0");
            txtKategori.setText("Kategori : -");
            return;
        }

        double berat = Double.parseDouble(beratStr);
        double tinggiCm = Double.parseDouble(tinggiStr);

        // Convert cm ke meter
        double tinggiMeter = tinggiCm / 100;

        // Rumus BMI
        double bmi = berat / (tinggiMeter * tinggiMeter);

        txtHasil.setText("BMI : " + String.format("%.2f", bmi));

        // Kategori BMI
        String kategori;

        if (bmi < 18.5) {
            kategori = "Kurus";
        }
        else if (bmi < 25) {
            kategori = "Normal";
        }
        else if (bmi < 30) {
            kategori = "Gemuk";
        }
        else {
            kategori = "Obesitas";
        }

        txtKategori.setText("Kategori : " + kategori);
    }
}