package dsa.upc.edu.listapp;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.Toast;

import dsa.upc.edu.listapp.github.SessionManager;

public class MenuActivity extends AppCompatActivity {

    String usuario;
    String nif;

    private static final int REQUEST_CODE_JUEGO = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        usuario = new SessionManager(this).getUsername();
        nif = usuario;

        Button btnJugar = findViewById(R.id.btnJugar);
        Button btnTienda = findViewById(R.id.btnTienda);
        Button btnInventario = findViewById(R.id.btnInventario);
        Button btnPerfil = findViewById(R.id.btnPerfil);
        Button btnRanking = findViewById(R.id.btnRanking);
        Button btnDenunciar = findViewById(R.id.btnDenunciar);
        Button btnDenuncias = findViewById(R.id.btnDenuncias);
        Button btnAjustes = findViewById(R.id.btnAjustes);
        Button btnVideos = findViewById(R.id.btnVideos);
        Button btnForo = findViewById(R.id.btnForo);
        Button btnFaq = findViewById(R.id.btnFaq);
        Button btnPreguntas = findViewById(R.id.btnPreguntas);
        btnJugar.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("dsa.app3","com.company.product.OverrideExample"));
            intent.putExtra("nif", nif);
            intent.putExtra("usuario", usuario);


            try
            {
                startActivityForResult(intent, REQUEST_CODE_JUEGO);
            }


            catch (ActivityNotFoundException e)


            {
                Toast.makeText(this, "El juego no está instalado", Toast.LENGTH_SHORT).show();
            }


        });

        btnTienda.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, MainActivity.class);
            intent.putExtra("usuario", usuario);
            intent.putExtra("nif", nif);
            startActivity(intent);
        });

        btnInventario.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, InventarioActivity.class);
            intent.putExtra("nif", nif);
            startActivity(intent);
        });

        btnPerfil.setOnClickListener(v -> {

            Intent intent = new Intent(MenuActivity.this, PerfilActivity.class);
            intent.putExtra("nif", nif);
            startActivity(intent);

        });

        btnRanking.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, RankingActivity.class);
            startActivity(intent);
        });

        btnFaq.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, FaqActivity.class);
            startActivity(intent);
        });

        btnDenunciar.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, DenunciaActivity.class);
            startActivity(intent);
        });

        btnDenuncias.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, DenunciasActivity.class);
            startActivity(intent);
        });

        btnAjustes.setOnClickListener(v -> {

            Intent intent = new Intent(MenuActivity.this,
                    AjustesActivity.class
            );
            startActivity(intent);
        });
        btnForo.setOnClickListener(v -> {

            Intent intent = new Intent(MenuActivity.this,
                    ForoActivity.class);

            startActivity(intent);
        });

        btnVideos.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, MediaActivity.class);
            startActivity(intent);
        });

        btnPreguntas.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, QuestionActivity.class);
            intent.putExtra("user", usuario);
            startActivity(intent);
        });
    }
}
