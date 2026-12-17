package dsa.upc.edu.listapp;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.HashMap;
import java.util.List;

import dsa.upc.edu.listapp.github.API;
import dsa.upc.edu.listapp.github.Product;
import dsa.upc.edu.listapp.github.Denuncia;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DenunciasActivity extends AppCompatActivity {

    String nif;
    TextView txtDenuncia;

    HashMap<String, Integer> denuncia = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_denuncias);

        nif = getIntent().getStringExtra("nif");
        txtDenuncia = findViewById(R.id.txtDenuncias);

        Button btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(v -> finish());

    }

    private void cargarDenuncias() {

        API.getUserApi().getDenuncias().enqueue(new Callback<List<Denuncia>>() {

            @Override
            public void onResponse(Call<List<Denuncia>> call,
                                   Response<List<Denuncia>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    String texto = "";

                    for (Denuncia denuncia : response.body()) {
                        texto += denuncia.getTitle() + "\n"
                                + denuncia.getMessage() + "\n"
                                + denuncia.getSender() + " - " + denuncia.getDate() + "\n\n";
                    }

                    txtDenuncia.setText(texto);

                } else {
                    Toast.makeText(DenunciasActivity.this,
                            "Error al cargar las denuncias",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Denuncia>> call, Throwable t) {
                Toast.makeText(DenunciasActivity.this,
                        "Error de conexión",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

}


