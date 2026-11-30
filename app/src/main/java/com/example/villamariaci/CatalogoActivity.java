package com.example.villamariaci;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class CatalogoActivity extends AppCompatActivity {

    ImageButton regresar, inicio;
    MaterialCardView modulo1, modulo2, modulo3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalogo);

        regresar=findViewById(R.id.ibtn_regresar);
        inicio=findViewById(R.id.ibtn_casa);
        modulo1=findViewById(R.id.c_mod_1);
        modulo2=findViewById(R.id.c_mod_2);
        modulo3=findViewById(R.id.c_mod_3);

        regresar.setOnClickListener(v -> finish());
        inicio.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        modulo1.setOnClickListener(v -> {
            Intent intent = new Intent(this, DetalleModuloActivity.class);
            intent.putExtra("modulo", 1);
            startActivity(intent);
        });

        modulo2.setOnClickListener(v -> {
            Intent intent = new Intent(this, DetalleModuloActivity.class);
            intent.putExtra("modulo", 2);
            startActivity(intent);
        });

        modulo3.setOnClickListener(v -> {
            Intent intent = new Intent(this, DetalleModuloActivity.class);
            intent.putExtra("modulo", 3);
            startActivity(intent);
        });

    }
}