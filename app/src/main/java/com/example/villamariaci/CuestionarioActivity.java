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
    TextView tvProgreso, tvModulo, tvPregunta;
    ProgressBar pbProgreso;
    RadioGroup rgOpciones;
    RadioButton rbA, rbB, rbC, rbD;
    Button btnSiguiente;

    int pregunta = 1;
    int aciertosM1 = 0;
    int aciertosM2 = 0;
    int aciertosM3 = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuestionario);

        regresar = findViewById(R.id.ibtn_regresar);
        inicio = findViewById(R.id.ibtn_casa);
        tvProgreso = findViewById(R.id.tvProgreso);
        tvModulo = findViewById(R.id.tvModulo);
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
            int elegida = 0;
            if (rbA.isChecked()) {
                elegida = 1;
            } else if (rbB.isChecked()) {
                elegida = 2;
            } else if (rbC.isChecked()) {
                elegida = 3;
            } else if (rbD.isChecked()) {
                elegida = 4;
            }

            if (elegida == 0) {
                Toast.makeText(this, "Elige una opción", Toast.LENGTH_SHORT).show();
                return;
            }

            if (elegida == respuestaCorrecta()) {
                if (pregunta <= 4) {
                    aciertosM1++;
                } else if (pregunta <= 8) {
                    aciertosM2++;
                } else {
                    aciertosM3++;
                }
            }

            if (pregunta < 12) {
                pregunta++;
                mostrarPregunta();
            } else {
                Intent intent = new Intent(this, ResultadosActivity.class);
                intent.putExtra("aciertosM1", aciertosM1);
                intent.putExtra("aciertosM2", aciertosM2);
                intent.putExtra("aciertosM3", aciertosM3);
                startActivity(intent);
                finish();
            }
        });
    }

    int respuestaCorrecta() {
        if (pregunta == 1) {
            return 2;
        } else if (pregunta == 2) {
            return 3;
        } else if (pregunta == 3) {
            return 4;
        } else if (pregunta == 4) {
            return 1;
        } else if (pregunta == 5) {
            return 2;
        } else if (pregunta == 6) {
            return 3;
        } else if (pregunta == 7) {
            return 1;
        } else if (pregunta == 8) {
            return 4;
        } else if (pregunta == 9) {
            return 2;
        } else if (pregunta == 10) {
            return 3;
        } else if (pregunta == 11) {
            return 4;
        } else {
            return 1;
        }
    }

    void mostrarPregunta() {
        tvProgreso.setText("PREGUNTA " + pregunta + " DE 12");
        pbProgreso.setProgress(pregunta);
        rgOpciones.clearCheck();

        if (pregunta <= 4) {
            tvModulo.setText("MÓDULO 1");
        } else if (pregunta <= 8) {
            tvModulo.setText("MÓDULO 2");
        } else {
            tvModulo.setText("MÓDULO 3");
        }

        if (pregunta == 12) {
            btnSiguiente.setText("Ver resultados");
        } else {
            btnSiguiente.setText("Siguiente");
        }

        if (pregunta == 1) {
            tvPregunta.setText("¿Qué función cumple un router en una red?");
            rbA.setText("Almacenar los archivos de los usuarios");
            rbB.setText("Conectar redes y dirigir el tráfico entre ellas");
            rbC.setText("Proteger la computadora de virus");
            rbD.setText("Aumentar la memoria de la computadora");
        } else if (pregunta == 2) {
            tvPregunta.setText("¿Cuál es una buena medida de seguridad informática?");
            rbA.setText("Usar la misma contraseña en todas las cuentas");
            rbB.setText("Compartir tu clave con tus amigos");
            rbC.setText("Usar contraseñas largas y distintas");
            rbD.setText("Desactivar el antivirus");
        } else if (pregunta == 3) {
            tvPregunta.setText("¿Qué componente se considera el \"cerebro\" de una computadora?");
            rbA.setText("El monitor");
            rbB.setText("El disco duro");
            rbC.setText("La fuente de poder");
            rbD.setText("El procesador (CPU)");
        } else if (pregunta == 4) {
            tvPregunta.setText("¿Qué hace un técnico de soporte?");
            rbA.setText("Atiende y soluciona problemas de equipos y sistemas");
            rbB.setText("Diseña logotipos para empresas");
            rbC.setText("Edita videos para redes sociales");
            rbD.setText("Escribe manuales de cocina");
        } else if (pregunta == 5) {
            tvPregunta.setText("¿Para qué se utiliza una clave primaria en una tabla?");
            rbA.setText("Para cambiar el color de la tabla");
            rbB.setText("Para identificar de forma única cada registro");
            rbC.setText("Para borrar los datos repetidos");
            rbD.setText("Para conectar la tabla a Internet");
        } else if (pregunta == 6) {
            tvPregunta.setText("¿Qué es un algoritmo?");
            rbA.setText("Un tipo de monitor");
            rbB.setText("Un virus informático");
            rbC.setText("Una secuencia ordenada de pasos para resolver un problema");
            rbD.setText("Un cable de red");
        } else if (pregunta == 7) {
            tvPregunta.setText("¿Qué lenguaje se usa para consultar bases de datos?");
            rbA.setText("SQL");
            rbB.setText("HTML");
            rbC.setText("CSS");
            rbD.setText("JPG");
        } else if (pregunta == 8) {
            tvPregunta.setText("¿Cuál de estas opciones es un lenguaje de programación?");
            rbA.setText("Excel");
            rbB.setText("Wi-Fi");
            rbC.setText("Windows");
            rbD.setText("Java");
        } else if (pregunta == 9) {
            tvPregunta.setText("¿Qué lenguaje se usa para estructurar el contenido de una página web?");
            rbA.setText("SQL");
            rbB.setText("HTML");
            rbC.setText("MP3");
            rbD.setText("HDMI");
        } else if (pregunta == 10) {
            tvPregunta.setText("¿Cuál de estas es una herramienta de diseño gráfico?");
            rbA.setText("Excel");
            rbB.setText("Un antivirus");
            rbC.setText("Photoshop");
            rbD.setText("Un router");
        } else if (pregunta == 11) {
            tvPregunta.setText("¿Qué es una aplicación móvil?");
            rbA.setText("Un cable para cargar el celular");
            rbB.setText("Un tipo de chip de Internet");
            rbC.setText("Un navegador que solo funciona en PC");
            rbD.setText("Un programa que se ejecuta en celulares o tabletas");
        } else {
            tvPregunta.setText("¿Qué es el comercio electrónico?");
            rbA.setText("La compra y venta de productos o servicios por Internet");
            rbB.setText("La reparación de equipos electrónicos");
            rbC.setText("La instalación de cables de red");
            rbD.setText("El diseño de circuitos eléctricos");
        }

    }
}