package dsa.upc.edu.listapp;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.text.NumberFormat;
import java.util.Locale;

import dsa.upc.edu.listapp.github.API;
import dsa.upc.edu.listapp.github.SessionManager;
import dsa.upc.edu.listapp.github.User;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MenuActivity extends AppCompatActivity {

    private String usuario;
    private String nif;

    private SessionManager sessionManager;
    private AvatarManager avatarManager;

    private TextView txtUsuarioMenu;
    private TextView txtMonedasMenu;

    private ImageView imgBase;
    private ImageView imgPantalon;
    private ImageView imgChaqueta;
    private ImageView imgCara;
    private ImageView imgPeloDelantero;
    private ImageView imgPeloTrasero;
    private ImageView imgAccesorio;

    private Button btnJugador;
    private Button btnComunidad;
    private Button btnAyuda;

    private LinearLayout panelJugador;
    private LinearLayout panelComunidad;
    private LinearLayout panelAyuda;

    private int pestanaActual = 0;

    private boolean menuInicializado = false;

    private Call<User> llamadaUsuario;

    private static final int REQUEST_CODE_JUEGO = 1;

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

        sessionManager = new SessionManager(this);

        usuario = sessionManager.getUsername();

        if (usuario == null || usuario.trim().isEmpty()) {

            Intent intent = new Intent(
                    MenuActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
            return;
        }

        nif = usuario;

        avatarManager = new AvatarManager(this, usuario);

        if (!avatarManager.tieneAvatar()) {

            Intent intent = new Intent(
                    MenuActivity.this,
                    SeleccionPersonajeActivity.class
            );

            startActivity(intent);
            finish();
            return;
        }

        setContentView(R.layout.activity_menu);

        inicializarVistas();

        txtUsuarioMenu.setText(usuario);

        if (savedInstanceState != null) {

            pestanaActual = savedInstanceState.getInt(
                    "pestanaActual",
                    0
            );
        }

        configurarBotones();

        mostrarPestana(pestanaActual);

        menuInicializado = true;
    }

    private void inicializarVistas() {

        txtUsuarioMenu = findViewById(R.id.txtUsuarioMenu);
        txtMonedasMenu = findViewById(R.id.txtMonedasMenu);

        imgBase = findViewById(R.id.imgBase);
        imgPantalon = findViewById(R.id.imgPantalon);
        imgChaqueta = findViewById(R.id.imgChaqueta);
        imgCara = findViewById(R.id.imgCara);

        imgPeloDelantero = findViewById(R.id.imgPeloDelantero);
        imgPeloTrasero = findViewById(R.id.imgPeloTrasero);

        imgAccesorio = findViewById(R.id.imgAccesorio);

        btnJugador = findViewById(R.id.btnJugador);
        btnComunidad = findViewById(R.id.btnComunidad);
        btnAyuda = findViewById(R.id.btnAyuda);

        panelJugador = findViewById(R.id.panelJugador);
        panelComunidad = findViewById(R.id.panelComunidad);
        panelAyuda = findViewById(R.id.panelAyuda);
    }

    private void configurarBotones() {

        btnJugador.setOnClickListener(v -> mostrarPestana(0));

        btnComunidad.setOnClickListener(v -> mostrarPestana(1));

        btnAyuda.setOnClickListener(v -> mostrarPestana(2));

        findViewById(R.id.btnJugar)
                .setOnClickListener(v -> iniciarJuego());

        findViewById(R.id.btnPersonalizarAvatar)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            PersonalizarAvatarActivity.class
                    );

                    intent.putExtra(
                            "personaje",
                            avatarManager.getPersonaje()
                    );

                    intent.putExtra("primeraVez", false);

                    startActivity(intent);
                });

        findViewById(R.id.btnAjustes)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            AjustesActivity.class
                    );

                    startActivity(intent);
                });

        findViewById(R.id.btnTienda)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            MainActivity.class
                    );

                    intent.putExtra("usuario", usuario);
                    intent.putExtra("nif", nif);

                    startActivity(intent);
                });

        findViewById(R.id.btnInventario)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            InventarioActivity.class
                    );

                    intent.putExtra("nif", nif);

                    startActivity(intent);
                });

        findViewById(R.id.btnPerfil)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            PerfilActivity.class
                    );

                    intent.putExtra("nif", nif);

                    startActivity(intent);
                });

        findViewById(R.id.btnInsignias)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            InsigniasActivity.class
                    );

                    intent.putExtra("nif", nif);

                    startActivity(intent);
                });

        findViewById(R.id.btnForo)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            ForoActivity.class
                    );

                    startActivity(intent);
                });

        findViewById(R.id.btnRanking)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            RankingActivity.class
                    );

                    startActivity(intent);
                });

        findViewById(R.id.btnVideos)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            MediaActivity.class
                    );

                    startActivity(intent);
                });

        findViewById(R.id.btnPreguntas)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            QuestionActivity.class
                    );

                    intent.putExtra("user", usuario);

                    startActivity(intent);
                });

        findViewById(R.id.btnFaq)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            FaqActivity.class
                    );

                    startActivity(intent);
                });

        findViewById(R.id.btnDenunciar)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            DenunciaActivity.class
                    );

                    startActivity(intent);
                });

        findViewById(R.id.btnDenuncias)
                .setOnClickListener(v -> {

                    Intent intent = new Intent(
                            MenuActivity.this,
                            DenunciasActivity.class
                    );

                    startActivity(intent);
                });
    }

    private void mostrarPestana(int pestana) {

        pestanaActual = pestana;

        btnJugador.setSelected(pestana == 0);
        btnComunidad.setSelected(pestana == 1);
        btnAyuda.setSelected(pestana == 2);

        panelJugador.setVisibility(
                pestana == 0 ? View.VISIBLE : View.GONE
        );

        panelComunidad.setVisibility(
                pestana == 1 ? View.VISIBLE : View.GONE
        );

        panelAyuda.setVisibility(
                pestana == 2 ? View.VISIBLE : View.GONE
        );
    }

    private void cargarAvatar() {

        int personaje = avatarManager.getPersonaje();
        int piel = avatarManager.getPiel();
        int peinado = avatarManager.getPeinado();
        int colorPelo = avatarManager.getColorPelo();
        int chaqueta = avatarManager.getChaqueta();
        int pantalon = avatarManager.getPantalon();
        int accesorio = avatarManager.getAccesorio();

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
    }

    private void cargarMonedas() {

        if (llamadaUsuario != null) {
            llamadaUsuario.cancel();
        }

        llamadaUsuario = API.getUserApi().getUser(usuario);

        llamadaUsuario.enqueue(new Callback<User>() {

            @Override
            public void onResponse(
                    Call<User> call,
                    Response<User> response
            ) {

                if (call != llamadaUsuario || call.isCanceled()) {
                    return;
                }

                if (response.isSuccessful()
                        && response.body() != null) {

                    User user = response.body();

                    double dinero = user.getDinero();

                    NumberFormat formato =
                            NumberFormat.getNumberInstance(
                                    new Locale("es", "ES")
                            );

                    formato.setMinimumFractionDigits(0);
                    formato.setMaximumFractionDigits(2);

                    txtMonedasMenu.setText(
                            formato.format(dinero)
                    );

                } else {

                    txtMonedasMenu.setText("—");
                }
            }

            @Override
            public void onFailure(
                    Call<User> call,
                    Throwable t
            ) {

                if (call != llamadaUsuario || call.isCanceled()) {
                    return;
                }

                txtMonedasMenu.setText("—");

                Toast.makeText(
                        MenuActivity.this,
                        "No se pudo conectar con el servidor",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void iniciarJuego() {

        Intent intent = new Intent();

        intent.setComponent(
                new ComponentName(
                        "dsa2.app",
                        "com.unity3d.player.UnityPlayerGameActivity"
                )
        );

        intent.putExtra("nif", nif);
        intent.putExtra("usuario", usuario);

        try {

            startActivityForResult(
                    intent,
                    REQUEST_CODE_JUEGO
            );

        } catch (ActivityNotFoundException e) {

            Toast.makeText(
                    this,
                    "El juego no está instalado",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    @Override
    protected void onResume() {

        super.onResume();

        if (menuInicializado) {

            cargarAvatar();
            cargarMonedas();
        }
    }

    @Override
    protected void onPause() {

        if (llamadaUsuario != null) {

            llamadaUsuario.cancel();
            llamadaUsuario = null;
        }

        super.onPause();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        super.onSaveInstanceState(outState);

        outState.putInt(
                "pestanaActual",
                pestanaActual
        );
    }
}