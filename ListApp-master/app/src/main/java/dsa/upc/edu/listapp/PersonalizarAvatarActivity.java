package dsa.upc.edu.listapp;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import dsa.upc.edu.listapp.github.SessionManager;

public class PersonalizarAvatarActivity extends AppCompatActivity {

    private ImageView imgBase;
    private ImageView imgPantalon;
    private ImageView imgChaqueta;
    private ImageView imgCara;
    private ImageView imgPeloDelantero;
    private ImageView imgPeloTrasero;
    private ImageView imgAccesorio;

    private TextView txtPiel;
    private TextView txtPeinado;
    private TextView txtColorPelo;
    private TextView txtChaqueta;
    private TextView txtPantalon;
    private TextView txtAccesorio;

    private Button btnAspecto;
    private Button btnVestuario;
    private Button btnGuardarAvatar;
    private Button btnVolver;

    private LinearLayout panelAspecto;
    private LinearLayout panelVestuario;

    private AvatarManager avatarManager;

    private String usuario;

    private int personaje;
    private int piel = 1;
    private int peinado = 0;
    private int colorPelo = 0;
    private int chaqueta = 0;
    private int pantalon = 0;
    private int accesorio = 0;

    private boolean mostrandoAspecto = true;
    private boolean primeraVez;

    private final String[] nombresPiel = {
            "Clara",
            "Canela",
            "Morena",
            "Oscura"
    };

    private final String[] nombresPeinado = {
            "Corto",
            "Largo",
            "Rizado"
    };

    private final String[] nombresChaqueta = {
            "Amarilla",
            "Táctica",
            "Roja"
    };

    private final String[] nombresPantalon = {
            "Grises",
            "Verdes",
            "Marrones"
    };

    private final String[] nombresAccesorio = {
            "Sin accesorios",
            "Gafas",
            "Auriculares",
            "Gorra EETAC",
            "Máscara"
    };

    private final int[] carasHombre = {
            R.drawable.cara_clara,
            R.drawable.cara_canela,
            R.drawable.cara_morena,
            R.drawable.cara_oscura
    };

    private final int[] carasMujer = {
            R.drawable.cara_mujer_clara,
            R.drawable.cara_mujer_canela,
            R.drawable.cara_mujer_morena,
            R.drawable.cara_mujer_oscura
    };

    private final int[] chaquetas = {
            R.drawable.chaqueta_amarilla,
            R.drawable.chaqueta_tactica,
            R.drawable.chaqueta_roja
    };

    private final int[] pantalones = {
            R.drawable.pantalon_gris,
            R.drawable.pantalon_verde,
            R.drawable.pantalon_marron
    };

    private final int[] accesorios = {
            0,
            R.drawable.accesorio_gafas,
            R.drawable.accesorio_auriculares,
            R.drawable.accesorio_gorra,
            R.drawable.accesorio_mascara
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_personalizar_avatar);

        SessionManager sessionManager = new SessionManager(this);

        usuario = sessionManager.getUsername();

        if (usuario == null || usuario.trim().isEmpty()) {

            Toast.makeText(
                    this,
                    "No hay una sesión iniciada",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }

        avatarManager = new AvatarManager(this, usuario);

        primeraVez = getIntent().getBooleanExtra(
                "primeraVez",
                !avatarManager.tieneAvatar()
        );

        inicializarVistas();

        if (savedInstanceState != null) {

            recuperarEstado(savedInstanceState);

        } else if (avatarManager.tieneAvatar() && !primeraVez) {

            cargarAvatarGuardado();

        } else {

            personaje = getIntent().getIntExtra(
                    "personaje",
                    -1
            );

            if (personaje != 0 && personaje != 1) {
                finish();
                return;
            }

            piel = 1;
            peinado = personaje == 0 ? 0 : 2;
            colorPelo = 0;
            chaqueta = 0;
            pantalon = 0;
            accesorio = 0;
        }

        configurarBotones();
        actualizarAvatar();
        actualizarPestanas();
    }

    private void inicializarVistas() {

        imgBase = findViewById(R.id.imgBase);
        imgPantalon = findViewById(R.id.imgPantalon);
        imgChaqueta = findViewById(R.id.imgChaqueta);
        imgCara = findViewById(R.id.imgCara);

        imgPeloDelantero = findViewById(R.id.imgPeloDelantero);
        imgPeloTrasero = findViewById(R.id.imgPeloTrasero);

        imgAccesorio = findViewById(R.id.imgAccesorio);

        txtPiel = findViewById(R.id.txtPiel);
        txtPeinado = findViewById(R.id.txtPeinado);
        txtColorPelo = findViewById(R.id.txtColorPelo);
        txtChaqueta = findViewById(R.id.txtChaqueta);
        txtPantalon = findViewById(R.id.txtPantalon);
        txtAccesorio = findViewById(R.id.txtAccesorio);

        btnAspecto = findViewById(R.id.btnAspecto);
        btnVestuario = findViewById(R.id.btnVestuario);
        btnGuardarAvatar = findViewById(R.id.btnGuardarAvatar);
        btnVolver = findViewById(R.id.btnVolver);

        panelAspecto = findViewById(R.id.panelAspecto);
        panelVestuario = findViewById(R.id.panelVestuario);
    }

    private void cargarAvatarGuardado() {

        personaje = avatarManager.getPersonaje();
        piel = avatarManager.getPiel();
        peinado = avatarManager.getPeinado();
        colorPelo = avatarManager.getColorPelo();
        chaqueta = avatarManager.getChaqueta();
        pantalon = avatarManager.getPantalon();
        accesorio = avatarManager.getAccesorio();
    }

    private void configurarBotones() {

        btnVolver.setOnClickListener(v -> finish());

        btnAspecto.setOnClickListener(v -> {

            mostrandoAspecto = true;
            actualizarPestanas();

        });

        btnVestuario.setOnClickListener(v -> {

            mostrandoAspecto = false;
            actualizarPestanas();

        });

        findViewById(R.id.btnPielAnterior)
                .setOnClickListener(v -> {

                    piel = anterior(piel, nombresPiel.length);
                    actualizarAvatar();

                });

        findViewById(R.id.btnPielSiguiente)
                .setOnClickListener(v -> {

                    piel = siguiente(piel, nombresPiel.length);
                    actualizarAvatar();

                });

        findViewById(R.id.btnPeinadoAnterior)
                .setOnClickListener(v -> {

                    peinado = anterior(
                            peinado,
                            nombresPeinado.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnPeinadoSiguiente)
                .setOnClickListener(v -> {

                    peinado = siguiente(
                            peinado,
                            nombresPeinado.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnColorAnterior)
                .setOnClickListener(v -> {

                    colorPelo = anterior(
                            colorPelo,
                            ColorPelo.NOMBRES.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnColorSiguiente)
                .setOnClickListener(v -> {

                    colorPelo = siguiente(
                            colorPelo,
                            ColorPelo.NOMBRES.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnChaquetaAnterior)
                .setOnClickListener(v -> {

                    chaqueta = anterior(
                            chaqueta,
                            chaquetas.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnChaquetaSiguiente)
                .setOnClickListener(v -> {

                    chaqueta = siguiente(
                            chaqueta,
                            chaquetas.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnPantalonAnterior)
                .setOnClickListener(v -> {

                    pantalon = anterior(
                            pantalon,
                            pantalones.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnPantalonSiguiente)
                .setOnClickListener(v -> {

                    pantalon = siguiente(
                            pantalon,
                            pantalones.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnAccesorioAnterior)
                .setOnClickListener(v -> {

                    accesorio = anterior(
                            accesorio,
                            accesorios.length
                    );

                    actualizarAvatar();

                });

        findViewById(R.id.btnAccesorioSiguiente)
                .setOnClickListener(v -> {

                    accesorio = siguiente(
                            accesorio,
                            accesorios.length
                    );

                    actualizarAvatar();

                });

        btnGuardarAvatar.setOnClickListener(v -> guardarAvatar());
    }

    private void actualizarPestanas() {

        btnAspecto.setSelected(mostrandoAspecto);

        btnVestuario.setSelected(!mostrandoAspecto);

        panelAspecto.setVisibility(
                mostrandoAspecto ? View.VISIBLE : View.GONE
        );

        panelVestuario.setVisibility(
                mostrandoAspecto ? View.GONE : View.VISIBLE
        );
    }

    private void actualizarAvatar() {

        imgBase.setImageResource(
                R.drawable.personaje_base
        );

        imgPantalon.setImageResource(
                pantalones[pantalon]
        );

        imgChaqueta.setImageResource(
                chaquetas[chaqueta]
        );

        if (personaje == 0) {

            imgCara.setImageResource(
                    carasHombre[piel]
            );

        } else {

            imgCara.setImageResource(
                    carasMujer[piel]
            );
        }

        actualizarPeinado();

        ColorPelo.aplicarColorCompleto(
                imgPeloDelantero,
                imgPeloTrasero,
                colorPelo
        );

        if (accesorio == 0) {

            imgAccesorio.setImageDrawable(null);

        } else {

            imgAccesorio.setImageResource(
                    accesorios[accesorio]
            );
        }

        txtPiel.setText(nombresPiel[piel]);

        txtPeinado.setText(nombresPeinado[peinado]);

        txtColorPelo.setText(
                ColorPelo.NOMBRES[colorPelo]
        );

        txtChaqueta.setText(
                nombresChaqueta[chaqueta]
        );

        txtPantalon.setText(
                nombresPantalon[pantalon]
        );

        txtAccesorio.setText(
                nombresAccesorio[accesorio]
        );
    }

    private void actualizarPeinado() {

        switch (peinado) {

            case 0:

                imgPeloTrasero.setImageDrawable(null);

                imgPeloDelantero.setImageResource(
                        R.drawable.pelo_castano
                );

                break;

            case 1:

                imgPeloTrasero.setImageResource(
                        R.drawable.pelo_largo_trasero
                );

                imgPeloDelantero.setImageResource(
                        R.drawable.pelo_largo_delantero
                );

                break;

            case 2:

                imgPeloTrasero.setImageResource(
                        R.drawable.pelo_rizado_trasero
                );

                imgPeloDelantero.setImageResource(
                        R.drawable.pelo_rizado_delantero
                );

                break;
        }
    }

    private void guardarAvatar() {

        avatarManager.guardarAvatar(
                personaje,
                piel,
                peinado,
                colorPelo,
                chaqueta,
                pantalon,
                accesorio
        );

        Toast.makeText(
                this,
                "Avatar guardado correctamente",
                Toast.LENGTH_SHORT
        ).show();

        if (primeraVez) {

            Intent intent = new Intent(
                    PersonalizarAvatarActivity.this,
                    MenuActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);

        } else {

            setResult(RESULT_OK);
        }

        finish();
    }

    private int siguiente(int actual, int total) {

        return (actual + 1) % total;
    }

    private int anterior(int actual, int total) {

        return (actual - 1 + total) % total;
    }

    private void recuperarEstado(Bundle estado) {

        personaje = estado.getInt("personaje", 0);
        piel = estado.getInt("piel", 1);

        peinado = estado.getInt(
                "peinado",
                personaje == 0 ? 0 : 2
        );

        colorPelo = estado.getInt("colorPelo", 0);
        chaqueta = estado.getInt("chaqueta", 0);
        pantalon = estado.getInt("pantalon", 0);
        accesorio = estado.getInt("accesorio", 0);

        mostrandoAspecto = estado.getBoolean(
                "mostrandoAspecto",
                true
        );
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        super.onSaveInstanceState(outState);

        outState.putInt("personaje", personaje);
        outState.putInt("piel", piel);
        outState.putInt("peinado", peinado);
        outState.putInt("colorPelo", colorPelo);
        outState.putInt("chaqueta", chaqueta);
        outState.putInt("pantalon", pantalon);
        outState.putInt("accesorio", accesorio);

        outState.putBoolean(
                "mostrandoAspecto",
                mostrandoAspecto
        );
    }
}