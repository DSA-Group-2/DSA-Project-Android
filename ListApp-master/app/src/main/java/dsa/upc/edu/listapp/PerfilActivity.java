package dsa.upc.edu.listapp;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import dsa.upc.edu.listapp.github.*;
import dsa.upc.edu.listapp.github.User;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import android.content.Intent;

public class PerfilActivity extends AppCompatActivity {

    String nif;
    TextView txtNombre;
    TextView txtMonedas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        nif = getIntent().getStringExtra("nif");

        txtNombre = findViewById(R.id.txtNombre);
        txtMonedas = findViewById(R.id.txtMonedas);

        Button btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(v -> finish());


        Button btnInsignias = findViewById(R.id.btnInsignias);

        btnInsignias.setOnClickListener(v -> {
            Intent intent = new Intent(PerfilActivity.this, InsigniasActivity.class);
            intent.putExtra("nif", nif);
            startActivity(intent);
        });

        cargarPerfil();
    }

    private void cargarPerfil() {

        API.getUserApi().getUser(nif).enqueue(new Callback<User>() {

            @Override
            public void onResponse(Call<User> call, Response<User> response) {

                if (response.isSuccessful() && response.body() != null) {

                    User user = response.body();

                    txtNombre.setText(user.getUsername()); // antes getName()
                    txtMonedas.setText(user.getDinero() + " monedas");

                } else {
                    Toast.makeText(PerfilActivity.this,
                            "Error al cargar el perfil",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                Toast.makeText(PerfilActivity.this,
                        "Error de conexión",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}

