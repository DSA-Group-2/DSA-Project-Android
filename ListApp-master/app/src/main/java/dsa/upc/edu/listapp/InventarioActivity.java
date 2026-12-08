package dsa.upc.edu.listapp;
import dsa.upc.edu.listapp.github.*;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.HashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InventarioActivity extends AppCompatActivity {

    String nif;
    TextView txtInventario;

    HashMap<String, Integer> inventario = new HashMap<>();
    HashMap<String, String> nombresProductos = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventario);

        nif = getIntent().getStringExtra("nif");
        txtInventario = findViewById(R.id.txtInventario);

        Button btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(v -> finish());

        cargarInventario();
        cargarProductos();
    }

    private void cargarInventario() {

        API.getUserApi().getUser(nif).enqueue(new Callback<User>() {

            @Override
            public void onResponse(Call<User> call, Response<User> response) {

                if (response.isSuccessful() && response.body() != null) {

                    inventario = response.body().getInventario();

                    if (inventario == null) {
                        inventario = new HashMap<>();
                    }

                    mostrarInventario();

                } else {
                    Toast.makeText(InventarioActivity.this,
                            "Error al cargar el inventario",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                Toast.makeText(InventarioActivity.this,
                        "Error de conexión",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarProductos() {

        API.getGithub().products().enqueue(new Callback<List<Product>>() {

            @Override
            public void onResponse(Call<List<Product>> call,
                                   Response<List<Product>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    for (Product producto : response.body()) {
                        nombresProductos.put(producto.id, producto.name);
                    }

                    mostrarInventario();
                }
            }

            @Override
            public void onFailure(Call<List<Product>> call, Throwable t) {
                Toast.makeText(InventarioActivity.this,
                        "Error al cargar los productos",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void mostrarInventario() {

        if (inventario.isEmpty()) {
            txtInventario.setText("Todavía no tienes objetos.");
            return;
        }

        String texto = "";

        for (String id : inventario.keySet()) {

            String nombre = nombresProductos.get(id);

            if (nombre == null) {
                nombre = id;
            }

            texto += nombre + " x" + inventario.get(id) + "\n\n";
        }

        txtInventario.setText(texto);
    }
}


