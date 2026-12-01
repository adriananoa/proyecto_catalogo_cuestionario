package com.example.villamariaci;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultadosActivity extends AppCompatActivity {

    ImageButton regresar, inicio;
    TextView tvPuntaje, tvMensaje, tvM1, tvM2, tvM3, tvMejor, tvVerModulo;
    Button btnCompartir, btnIntereses, btnVolverInicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultados);

        regresar = findViewById(R.id.ibtn_regresar);
        inicio = findViewById(R.id.ibtn_casa);
        tvPuntaje = findViewById(R.id.tvPuntaje);
        tvMensaje = findViewById(R.id.tvMensaje);
        tvM1 = findViewById(R.id.tvM1);
        tvM2 = findViewById(R.id.tvM2);
        tvM3 = findViewById(R.id.tvM3);
        tvMejor = findViewById(R.id.tvMejor);
        tvVerModulo = findViewById(R.id.tvVerModulo);
        btnCompartir = findViewById(R.id.btnCompartir);
        btnIntereses = findViewById(R.id.btnIntereses);
        btnVolverInicio = findViewById(R.id.btnVolverInicio);

        int m1 = getIntent().getIntExtra("aciertosM1", 0);
        int m2 = getIntent().getIntExtra("aciertosM2", 0);
        int m3 = getIntent().getIntExtra("aciertosM3", 0);
        int total = m1 + m2 + m3;

        tvPuntaje.setText(total + " / 12");
        tvM1.setText("Módulo 1: " + m1 + " de 4");
        tvM2.setText("Módulo 2: " + m2 + " de 4");
        tvM3.setText("Módulo 3: " + m3 + " de 4");

        if (total <= 4) {
            tvMensaje.setText("Sigue explorando");
        } else if (total <= 8) {
            tvMensaje.setText("¡Vas bien!");
        } else {
            tvMensaje.setText("¡Excelente!");
        }

        int mejor = 0;
        if (m1 > m2 && m1 > m3) {
            mejor = 1;
            tvMejor.setText("Módulo 1: Gestión de Soporte Técnico, Seguridad y Tecnologías de la Información y Comunicación");
        } else if (m2 > m1 && m2 > m3) {
            mejor = 2;
            tvMejor.setText("Módulo 2: Desarrollo de Software y Gestión de Base de Datos");
        } else if (m3 > m1 && m3 > m2) {
            mejor = 3;
            tvMejor.setText("Módulo 3: Gestión de Aplicaciones para Internet y Producción Multimedia");
        } else {
            tvMejor.setText("Aún no hay un módulo destacado");
            tvVerModulo.setVisibility(View.GONE);
        }

        final int moduloMejor = mejor;
        tvVerModulo.setOnClickListener(v -> {
            Intent intent = new Intent(this, DetalleModuloActivity.class);
            intent.putExtra("modulo", moduloMejor);
            startActivity(intent);
        });

        regresar.setOnClickListener(v -> finish());
        inicio.setOnClickListener(v -> irAlInicio());
        btnVolverInicio.setOnClickListener(v -> irAlInicio());

        btnIntereses.setOnClickListener(v -> {
            Intent intent = new Intent(this, InteresesActivity.class);
            startActivity(intent);
        });



    }

    void irAlInicio() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);

    }
}