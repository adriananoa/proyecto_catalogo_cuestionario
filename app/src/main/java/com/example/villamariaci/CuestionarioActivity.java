package com.example.villamariaci;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CuestionarioActivity extends AppCompatActivity {

    ImageButton regresar, inicio;
    TextView tvProgreso, tvPregunta;
    ProgressBar pbProgreso;
    RadioGroup rgOpciones;
    RadioButton rbA, rbB, rbC, rbD;
    Button btnSiguiente;

    int pregunta = 1;
    int puntosM1 = 0;
    int puntosM2 = 0;
    int puntosM3 = 0;

    int mA, mB, mC, mD;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuestionario);

        regresar = findViewById(R.id.ibtn_regresar);
        inicio = findViewById(R.id.ibtn_casa);
        tvProgreso = findViewById(R.id.tvProgreso);
        tvPregunta = findViewById(R.id.tvPregunta);
        pbProgreso = findViewById(R.id.pbProgreso);
        rgOpciones = findViewById(R.id.rgOpciones);
        rbA = findViewById(R.id.rbA);
        rbB = findViewById(R.id.rbB);
        rbC = findViewById(R.id.rbC);
        rbD = findViewById(R.id.rbD);
        btnSiguiente = findViewById(R.id.btnSiguiente);

        regresar.setOnClickListener(v -> finish());
        inicio.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        mostrarPregunta();

        btnSiguiente.setOnClickListener(v -> {

            int modulo = -1;
            if (rbA.isChecked()) {
                modulo = mA;
            } else if (rbB.isChecked()) {
                modulo = mB;
            } else if (rbC.isChecked()) {
                modulo = mC;
            } else if (rbD.isChecked()) {
                modulo = mD;
            }

            if (modulo == -1) {
                Toast.makeText(this, "Elige una opción", Toast.LENGTH_SHORT).show();
                return;
            }

            if (modulo == 1) {
                puntosM1++;
            } else if (modulo == 2) {
                puntosM2++;
            } else if (modulo == 3) {
                puntosM3++;
            }

            if (pregunta < 12) {
                pregunta++;
                mostrarPregunta();
            } else {
                Intent intent = new Intent(this, ResultadosActivity.class);
                intent.putExtra("puntosM1", puntosM1);
                intent.putExtra("puntosM2", puntosM2);
                intent.putExtra("puntosM3", puntosM3);
                startActivity(intent);
                finish();
            }
        });
    }

    void mostrarPregunta() {
        tvProgreso.setText("PREGUNTA " + pregunta + " DE 12");
        pbProgreso.setProgress(pregunta);
        rgOpciones.clearCheck();

        if (pregunta == 12) {
            btnSiguiente.setText("Ver resultados");
        } else {
            btnSiguiente.setText("Siguiente");
        }

        if (pregunta == 1) {
            tvPregunta.setText("Si tuvieras que elegir una actividad para el fin de semana, ¿cuál preferirías?");
            rbA.setText("Arreglar una computadora o instalar el internet de la casa");
            mA = 1;
            rbB.setText("Preparar un plato nuevo para la familia");
            mB = 0;
            rbC.setText("Diseñar un afiche o dibujar en la computadora");
            mC = 3;
            rbD.setText("Cuidar las plantas del jardín");
            mD = 0;
        } else if (pregunta == 2) {
            tvPregunta.setText("¿Qué te llama más la atención de un celular?");
            rbA.setText("Cómo se crea una aplicación");
            mA = 2;
            rbB.setText("Cómo se conecta al Wi-Fi y a Internet");
            mB = 1;
            rbC.setText("Qué marca está de moda y cuánto cuesta");
            mC = 0;
            rbD.setText("Nada en especial, solo lo uso para llamar");
            mD = 0;
        } else if (pregunta == 3) {
            tvPregunta.setText("¿Qué trabajo te gustaría hacer?");
            rbA.setText("Ayudar a las personas en un hospital");
            mA = 0;
            rbB.setText("Crear páginas web para negocios");
            mB = 3;
            rbC.setText("Guardar y organizar los datos de una empresa");
            mC = 2;
            rbD.setText("Enseñar a niños en una escuela");
            mD = 0;
        } else if (pregunta == 4) {
            tvPregunta.setText("¿Qué área de una empresa te interesaría más?");
            rbA.setText("La que mantiene las computadoras y la red");
            mA = 1;
            rbB.setText("La de ventas y atención al cliente");
            mB = 0;
            rbC.setText("La que crea los sistemas y programas");
            mC = 2;
            rbD.setText("La de contabilidad");
            mD = 0;
        } else if (pregunta == 5) {
            tvPregunta.setText("¿Qué prefieres hacer con una computadora?");
            rbA.setText("Editar fotos y crear diseños");
            mA = 3;
            rbB.setText("Escribir cartas y llevar cuentas");
            mB = 0;
            rbC.setText("Instalar y configurar programas y equipos");
            mC = 1;
            rbD.setText("Solo jugar o ver videos");
            mD = 0;
        } else if (pregunta == 6) {
            tvPregunta.setText("¿Qué reto te gustaría resolver?");
            rbA.setText("Cómo hacer que un sitio web se vea atractivo para vender");
            mA = 3;
            rbB.setText("Cómo evitar que se pierdan los datos de una tienda");
            mB = 2;
            rbC.setText("Cómo construir una casa resistente");
            mC = 0;
            rbD.setText("Cómo curar a un animal enfermo");
            mD = 0;
        } else if (pregunta == 7) {
            tvPregunta.setText("¿Qué herramienta te gustaría aprender a usar?");
            rbA.setText("Un taladro y herramientas de carpintería");
            mA = 0;
            rbB.setText("Un programa para crear animaciones y videos");
            mB = 3;
            rbC.setText("Una máquina de coser");
            mC = 0;
            rbD.setText("Un destornillador y piezas de computadora");
            mD = 1;
        } else if (pregunta == 8) {
            tvPregunta.setText("Si te piden ayuda en una empresa, ¿qué preferirías hacer?");
            rbA.setText("Atender a los clientes en el mostrador");
            mA = 0;
            rbB.setText("Armar un sistema que guarde las ventas del día");
            mB = 2;
            rbC.setText("Dejar lista la red y las computadoras de la oficina");
            mC = 1;
            rbD.setText("Llevar el control del almacén");
            mD = 0;
        } else if (pregunta == 9) {
            tvPregunta.setText("¿Qué curso te animaría más?");
            rbA.setText("Programación básica");
            mA = 2;
            rbB.setText("Primeros auxilios");
            mB = 0;
            rbC.setText("Cocina y repostería");
            mC = 0;
            rbD.setText("Diseño de páginas web y apps móviles");
            mD = 3;
        } else if (pregunta == 10) {
            tvPregunta.setText("¿Qué te da más curiosidad?");
            rbA.setText("Cómo funciona por dentro una computadora");
            mA = 1;
            rbB.setText("Cómo funciona el motor de un auto");
            mB = 0;
            rbC.setText("Cómo una app guarda tus datos y los muestra");
            mC = 2;
            rbD.setText("Cómo se construye un edificio");
            mD = 0;
        } else if (pregunta == 11) {
            tvPregunta.setText("¿Cómo te gustaría trabajar?");
            rbA.setText("Creando contenido: afiches, videos y páginas");
            mA = 3;
            rbB.setText("Viajando como guía de turismo");
            mB = 0;
            rbC.setText("Dando soporte a personas con problemas en sus equipos");
            mC = 1;
            rbD.setText("En el campo, cultivando la tierra");
            mD = 0;
        } else {
            tvPregunta.setText("¿Qué se te da mejor?");
            rbA.setText("Ordenar ideas y resolver problemas lógicos paso a paso");
            mA = 2;
            rbB.setText("Convencer y vender productos");
            mB = 0;
            rbC.setText("Imaginar y dibujar ideas creativas");
            mC = 3;
            rbD.setText("Hacer deporte y ejercicio");
            mD = 0;
        }

    }
}