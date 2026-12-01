package com.example.villamariaci;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class InteresesActivity extends AppCompatActivity {

    ImageButton regresar, inicio;
    CheckBox cbInteres1, cbInteres2, cbInteres3, cbInteres4;
    Button btnVerPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intereses);

        regresar = findViewById(R.id.ibtn_regresar);
        inicio = findViewById(R.id.ibtn_casa);
        cbInteres1 = findViewById(R.id.cbInteres1);
        cbInteres2 = findViewById(R.id.cbInteres2);
        cbInteres3 = findViewById(R.id.cbInteres3);
        cbInteres4 = findViewById(R.id.cbInteres4);
        btnVerPerfil = findViewById(R.id.btnVerPerfil);

        regresar.setOnClickListener(v -> finish());
        inicio.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        btnVerPerfil.setOnClickListener(v -> {
            Intent intent = new Intent(this, PerfilInteresesActivity.class);
            intent.putExtra("interes1", cbInteres1.isChecked());
            intent.putExtra("interes2", cbInteres2.isChecked());
            intent.putExtra("interes3", cbInteres3.isChecked());
            intent.putExtra("interes4", cbInteres4.isChecked());
            startActivity(intent);
        });

    }
}