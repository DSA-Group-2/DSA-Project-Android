package dsa.upc.edu.listapp;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.Toast;

import dsa.upc.edu.listapp.github.SessionManager;

public class MenuActivity extends AppCompatActivity {

    String usuario;
    String nif;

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
        Button btnAjustes = findViewById(R.id.btnAjustes);

        btnJugar.setOnClickListener(v ->
                Toast.makeText(this, "Próximamente: Unity", Toast.LENGTH_SHORT).show()
        );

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

        btnAjustes.setOnClickListener(v -> {

            Intent intent = new Intent(MenuActivity.this,
                    AjustesActivity.class
            );

            startActivity(intent);
        });
    }
}
