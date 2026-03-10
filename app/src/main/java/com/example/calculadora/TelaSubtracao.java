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

public class TelaSubtracao extends AppCompatActivity {

        Button btnSub, btnVoltar;
        EditText num1, num2;
        TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_subtracao);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnSub = findViewById(R.id.btnSubtrair);
        btnVoltar = findViewById(R.id.voltarMenuSub);
        num1 = findViewById(R.id.numeroSubtracao1);
        num2 = findViewById(R.id.numeroSub2);
        resultado = findViewById(R.id.resultSub);

        btnVoltar.setOnClickListener(v -> {
            finish();
        });

        btnSub.setOnClickListener(v -> {
            int r = Integer.parseInt(num1.getText().toString()) - Integer.parseInt(num2.getText().toString());
            resultado.setText(""+r);
            num1.setText("");
            num2.setText("");
        });
    }
}