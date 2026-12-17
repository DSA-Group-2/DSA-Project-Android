package dsa.upc.edu.listapp;
import dsa.upc.edu.listapp.github.*;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ForoActivity extends AppCompatActivity {
    TextView txtForo;
    List<Foro> messages = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_foro);

        txtForo = findViewById(R.id.txtForo);

        Button btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(v -> finish());

        cargarMensajes();
    }

    private void cargarMensajes() {

        API.getForoApi().getMessages().enqueue(new Callback<List<Foro>>() {

            @Override
            public void onResponse(Call<List<Foro>> call, Response<List<Foro>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    messages = response.body();
                    mostrarMensajes();

                } else {
                    txtForo.setText("Error al cargar los mensajes");
                    Toast.makeText(ForoActivity.this,
                            "Error al cargar los mensajes",
                            Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<List<Foro>> call, Throwable t) {

                txtForo.setText("Error de conexión");

                Toast.makeText(ForoActivity.this,
                        "Error de conexión",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void mostrarMensajes() {

        if (messages.isEmpty()) {
            txtForo.setText("Todavía no hay mensajes.");
            return;
        }

        String texto = "";

        for (Foro mensaje : messages) {

            texto += mensaje.user + "\n"
                    + mensaje.date + "\n"
                    + mensaje.message + "\n\n";
        }

        txtForo.setText(texto);
    }
}


