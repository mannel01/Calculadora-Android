package com.example.calculadora;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaSoma extends AppCompatActivity {
    Button btnVoltar, btnSomar;
    EditText num1, num2;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_soma);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnVoltar = findViewById(R.id.voltarMenuSom);
        btnSomar = findViewById(R.id.btnSomar);
        num1 = findViewById(R.id.numeroSoma1);
        num2 = findViewById(R.id.numeroSoma2);
        resultado = findViewById(R.id.resultSom);

        btnVoltar.setOnClickListener(v -> {
            finish();
        });

        btnSomar.setOnClickListener(v -> {
            int r = Integer.parseInt(num1.getText().toString()) + Integer.parseInt(num2.getText().toString());
            resultado.setText(""+r);
            num1.setText("");
            num2.setText("");
        });

    }
}