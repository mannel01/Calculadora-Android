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

public class TelaDivisao extends AppCompatActivity {

        Button btnDiv, btnVoltar;
        EditText num1, num2;
        TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_divisao);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnDiv = findViewById(R.id.btnDividir);
        btnVoltar = findViewById(R.id.voltarMenuDiv);
        num1 = findViewById(R.id.numeroDiv1);
        num2 = findViewById(R.id.numeroDiv2);
        resultado = findViewById(R.id.resultDiv);

        btnVoltar.setOnClickListener(v -> {
            finish();
        });

        btnDiv.setOnClickListener(v -> {
            Double r = Double.parseDouble(num1.getText().toString()) / Double.parseDouble(num2.getText().toString());
            resultado.setText(""+r);
            num1.setText("");
            num2.setText("");
        });
    }
}