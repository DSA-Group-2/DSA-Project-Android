package dsa.upc.edu.listapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class SeleccionPersonajeActivity extends AppCompatActivity {

    private LinearLayout tarjetaHombre;
    private LinearLayout tarjetaMujer;

    private TextView checkHombre;
    private TextView checkMujer;

    private Button btnContinuar;

    private int personajeSeleccionado = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_seleccion_personaje);

        tarjetaHombre = findViewById(R.id.tarjetaHombre);
        tarjetaMujer = findViewById(R.id.tarjetaMujer);

        checkHombre = findViewById(R.id.checkHombre);
        checkMujer = findViewById(R.id.checkMujer);

        btnContinuar = findViewById(R.id.btnContinuar);

        if (savedInstanceState != null) {

            personajeSeleccionado =
                    savedInstanceState.getInt("personaje", -1);
        }

        actualizarSeleccion();

        tarjetaHombre.setOnClickListener(v -> {

            personajeSeleccionado = 0;
            actualizarSeleccion();
            animarSeleccion(tarjetaHombre);

        });

        tarjetaMujer.setOnClickListener(v -> {

            personajeSeleccionado = 1;
            actualizarSeleccion();
            animarSeleccion(tarjetaMujer);

        });

        btnContinuar.setOnClickListener(v -> {

            if (personajeSeleccionado == -1) {
                return;
            }

            Intent intent = new Intent(
                    SeleccionPersonajeActivity.this,
                    PersonalizarAvatarActivity.class
            );

            intent.putExtra("personaje", personajeSeleccionado);
            intent.putExtra("primeraVez", true);

            startActivity(intent);

        });
    }

    private void actualizarSeleccion() {

        boolean hombreSeleccionado = personajeSeleccionado == 0;
        boolean mujerSeleccionada = personajeSeleccionado == 1;

        tarjetaHombre.setSelected(hombreSeleccionado);
        tarjetaMujer.setSelected(mujerSeleccionada);

        checkHombre.setVisibility(
                hombreSeleccionado ? View.VISIBLE : View.INVISIBLE
        );

        checkMujer.setVisibility(
                mujerSeleccionada ? View.VISIBLE : View.INVISIBLE
        );

        tarjetaHombre.setAlpha(
                personajeSeleccionado == -1 || hombreSeleccionado
                        ? 1f : 0.65f
        );

        tarjetaMujer.setAlpha(
                personajeSeleccionado == -1 || mujerSeleccionada
                        ? 1f : 0.65f
        );

        btnContinuar.setEnabled(personajeSeleccionado != -1);

        if (personajeSeleccionado != -1) {

            btnContinuar.setTextColor(
                    Color.parseColor("#101A20")
            );

        } else {

            btnContinuar.setTextColor(Color.WHITE);
        }
    }

    private void animarSeleccion(View tarjeta) {

        tarjeta.animate().cancel();

        tarjeta.setScaleX(0.94f);
        tarjeta.setScaleY(0.94f);

        tarjeta.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(200)
                .start();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        super.onSaveInstanceState(outState);

        outState.putInt(
                "personaje",
                personajeSeleccionado
        );
    }
}