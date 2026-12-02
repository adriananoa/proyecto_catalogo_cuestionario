package com.example.villamariaci;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultadosActivity extends AppCompatActivity {

    ImageButton regresar, inicio;
    TextView tvPuntaje, tvMensaje, tvM1, tvM2, tvM3, tvMejor, tvVerModulo, txt_msj;
    Button btnContactanos, btnVolverInicio, btn_catalogo;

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
        txt_msj = findViewById(R.id.txt_msj);
        btnContactanos = findViewById(R.id.btnContactanos);
        btnVolverInicio = findViewById(R.id.btnVolverInicio);
        btn_catalogo = findViewById(R.id.btncatalogo);

        int m1 = getIntent().getIntExtra("puntosM1", 0);
        int m2 = getIntent().getIntExtra("puntosM2", 0);
        int m3 = getIntent().getIntExtra("puntosM3", 0);
        int total = m1 + m2 + m3;

        tvPuntaje.setText(total + " / 12");
        tvM1.setText("Módulo 1: " + m1 + (m1 == 1 ? " respuesta" : " respuestas"));
        tvM2.setText("Módulo 2: " + m2 + (m2 == 1 ? " respuesta" : " respuestas"));
        tvM3.setText("Módulo 3: " + m3 + (m3 == 1 ? " respuesta" : " respuestas"));

        if (total <= 4) {
            tvMensaje.setText("Sigue explorando");
            txt_msj.setText("Tus gustos apuntan a otras áreas, y está bien. Aun así, conocer la carrera no te cuesta nada.");
            btn_catalogo.setVisibility(View.VISIBLE);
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

        btnContactanos.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://wa.me/51965409306?text=Hola, quiero información sobre la carrera de Computación e Informática"));
            startActivity(intent);
        });

        btn_catalogo.setOnClickListener(view -> {
            Intent intent = new Intent(this, CatalogoActivity.class);
            startActivity(intent);
        });
    }

    void irAlInicio() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
    }
}