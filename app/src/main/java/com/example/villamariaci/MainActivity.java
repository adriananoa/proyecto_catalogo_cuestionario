package com.example.villamariaci;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button catalogo, cuestionario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        catalogo=findViewById(R.id.btn_catalogo);
        cuestionario=findViewById(R.id.btn_cuestionario);

        catalogo.setOnClickListener(v -> startActivity(
                new Intent(this, CatalogoActivity.class)
        ));
        cuestionario.setOnClickListener(v -> startActivity(
                new Intent(this, CuestionarioActivity.class)
        ));
    }
}