package com.example.villamariaci;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetalleModuloActivity extends AppCompatActivity {

    ImageButton regresar, inicio;
    TextView tvEtiqueta, tvTitulo, tvSemestres, tvDescripcion, tvAreas, tvAprenderas, tvEspecialidades, tvTituloSem1, tvSem1, tvTituloSem2, tvSem2, tvFlecha;
    LinearLayout llDesplegable, llUnidades;
    Button btnPostular;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_modulo);

        regresar=findViewById(R.id.ibtn_regresar);
        inicio=findViewById(R.id.ibtn_casa);
        tvEtiqueta = findViewById(R.id.tvEtiqueta);
        tvTitulo = findViewById(R.id.tvTitulo);
        tvSemestres = findViewById(R.id.tvSemestres);
        tvDescripcion = findViewById(R.id.tvDescripcion);
        tvAreas = findViewById(R.id.tvAreas);
        tvAprenderas = findViewById(R.id.tvAprenderas);
        tvEspecialidades = findViewById(R.id.tvEspecialidades);
        tvTituloSem1 = findViewById(R.id.tvTituloSem1);
        tvSem1 = findViewById(R.id.tvSem1);
        tvTituloSem2 = findViewById(R.id.tvTituloSem2);
        tvSem2 = findViewById(R.id.tvSem2);
        tvFlecha = findViewById(R.id.tvFlecha);
        llDesplegable = findViewById(R.id.llDesplegable);
        llUnidades = findViewById(R.id.llUnidades);
        btnPostular = findViewById(R.id.btnPostular);

        regresar.setOnClickListener(v -> finish());
        inicio.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        llDesplegable.setOnClickListener(v -> {
            if (llUnidades.getVisibility() == View.GONE) {
                llUnidades.setVisibility(View.VISIBLE);
                tvFlecha.setText("▲");
            } else {
                llUnidades.setVisibility(View.GONE);
                tvFlecha.setText("▼");
            }
        });

        int modulo = getIntent().getIntExtra("modulo", 1);

        if (modulo == 1) {
            tvEtiqueta.setText("MÓDULO 1");
            tvTitulo.setText("Gestión de Soporte Técnico, Seguridad y Tecnologías de la Información y Comunicación");
            tvSemestres.setText("SEMESTRES I Y II");
            tvDescripcion.setText("Aprende a brindar soporte técnico, mantener equipos de cómputo, instalar redes y aplicar medidas de seguridad informática.");
            tvAreas.setText("Redes, Hardware, Seguridad, TIC.");
            tvAprenderas.setText("• Mantener y reparar equipos de cómputo\n• Diseñar, instalar y administrar redes\n• Organizar el soporte técnico a usuarios\n• Aplicar medidas de seguridad informática");
            tvEspecialidades.setText("• Soporte técnico y reparación\n• Redes de comunicación\n• Servidores de red\n• Seguridad informática");
            tvTituloSem1.setText("Semestre I");
            tvSem1.setText("• Diseño de redes de comunicación\n• Informática e Internet\n• Integración de las TIC\n• Lógica y Funciones\n• Mantenimiento de equipos de cómputo\n• Organización y administración del soporte técnico\n• Seguridad informática");
            tvTituloSem2.setText("Semestre II");
            tvSem2.setText("• Administración de redes\n• Didáctica en el uso de recursos informáticos\n• Herramientas de gestión de redes de comunicación\n• Instalación y configuración de redes de comunicación\n• Ofimática\n• Reparación de equipos de cómputo\n• Software de servidores de red");
        } else if (modulo == 2) {
            tvEtiqueta.setText("MÓDULO 2");
            tvTitulo.setText("Desarrollo de Software y Gestión de Base de Datos");
            tvSemestres.setText("SEMESTRES III Y IV");
            tvDescripcion.setText("Aprende a analizar, diseñar y desarrollar software, y a administrar bases de datos para guardar y gestionar la información de una organización.");
            tvAreas.setText("Programación, Análisis, Modelamiento, Bases de datos.");
            tvAprenderas.setText("• Analizar y diseñar sistemas\n• Modelar y programar software\n• Aplicar metodologías de desarrollo\n• Crear programas concurrentes y distribuidos\n• Diseñar y administrar bases de datos");
            tvEspecialidades.setText("• Desarrollo de software\n• Análisis y diseño de sistemas\n• Administración de bases de datos\n• Programación concurrente y distribuida");
            tvTituloSem1.setText("Semestre III");
            tvSem1.setText("• Análisis y diseño de sistemas\n• Herramientas de desarrollo de software\n• Lógica de programación\n• Taller de base de datos\n• Taller de modelamiento de software");
            tvTituloSem2.setText("Semestre IV");
            tvSem2.setText("• Administración de base de datos\n• Metodologías de desarrollo de software\n• Taller de programación concurrente\n• Taller de programación distribuida");
        } else {
            tvEtiqueta.setText("MÓDULO 3");
            tvTitulo.setText("Gestión de Aplicaciones para Internet y Producción Multimedia");
            tvSemestres.setText("SEMESTRES V Y VI");
            tvDescripcion.setText("Aprende a crear y administrar sitios web, aplicaciones móviles y contenido multimedia, desde el diseño gráfico hasta la producción audiovisual.");
            tvAreas.setText("Diseño, Web, Apps móviles, Multimedia.");
            tvAprenderas.setText("• Diseñar gráficos y animaciones\n• Diseñar, programar y administrar sitios web\n• Desarrollar aplicaciones móviles\n• Producir contenido audiovisual y multimedia\n• Conocer el comercio electrónico");
            tvEspecialidades.setText("• Diseño gráfico y animación\n• Desarrollo web\n• Desarrollo de aplicaciones móviles\n• Producción audiovisual y multimedia");
            tvTituloSem1.setText("Semestre V");
            tvSem1.setText("• Animación de gráficos\n• Diseño gráfico\n• Diseño web\n• Gestión y administración web\n• Herramientas multimedia");
            tvTituloSem2.setText("Semestre VI");
            tvSem2.setText("• Aplicaciones móviles\n• Comercio electrónico\n• Producción audiovisual\n• Taller de programación web");
        }

        btnPostular.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://iestpvillamaria.edu.pe/"));
            startActivity(intent);
        });

    }
}