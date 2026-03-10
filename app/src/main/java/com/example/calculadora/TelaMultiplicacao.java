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

public class TelaMultiplicacao extends AppCompatActivity {

        Button btnMult, btnVoltar;
        EditText num1, num2;
        TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_multiplicacao);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnMult = findViewById(R.id.btnMult);
        btnVoltar = findViewById(R.id.voltarMenuMult);
        num1 = findViewById(R.id.numeroMult1);
        num2 = findViewById(R.id.numeroMult2);
        resultado = findViewById(R.id.resultMult);

        btnVoltar.setOnClickListener(v -> {
            finish();
        });

        btnMult.setOnClickListener(v -> {
            int r = Integer.parseInt(num1.getText().toString()) * Integer.parseInt(num2.getText().toString());
            resultado.setText(""+r);
            num1.setText("");
            num2.setText("");
        });
    }
}