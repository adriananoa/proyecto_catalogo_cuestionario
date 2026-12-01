package com.example.villamariaci;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PerfilInteresesActivity extends AppCompatActivity {

    ImageButton regresar, inicio;
    TextView tvIntereses;
    Button btnVolverCatalogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_intereses);

        regresar = findViewById(R.id.ibtn_regresar);
        inicio = findViewById(R.id.ibtn_casa);
        tvIntereses = findViewById(R.id.tvIntereses);
        btnVolverCatalogo = findViewById(R.id.btnVolverCatalogo);

        boolean i1 = getIntent().getBooleanExtra("interes1", false);
        boolean i2 = getIntent().getBooleanExtra("interes2", false);
        boolean i3 = getIntent().getBooleanExtra("interes3", false);
        boolean i4 = getIntent().getBooleanExtra("interes4", false);

        String texto = "";
        if (i1) {
            texto = texto + "• Problemas técnicos de computadoras y redes → Módulo 1\n";
        }
        if (i2) {
            texto = texto + "• Programación y bases de datos → Módulo 2\n";
        }
        if (i3) {
            texto = texto + "• Páginas web y multimedia → Módulo 3\n";
        }
        if (i4) {
            texto = texto + "• Aplicaciones móviles → Módulo 3\n";
        }

        if (texto.equals("")) {
            tvIntereses.setText("No marcaste ningún interés. Vuelve atrás y elige los que más te llamen la atención.");
        } else {
            tvIntereses.setText(texto);
        }

        regresar.setOnClickListener(v -> finish());
        inicio.setOnClickListener(v -> irAlInicio());
        btnVolverCatalogo.setOnClickListener(v -> {
            Intent intent = new Intent(this, CatalogoActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }

    void irAlInicio() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);

    }
}