package dsa.upc.edu.listapp;

import android.os.Bundle;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import java.util.List;

import dsa.upc.edu.listapp.github.API;
import dsa.upc.edu.listapp.github.ForoMensaje;
import dsa.upc.edu.listapp.github.SessionManager;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ForoActivity extends AppCompatActivity {

    private static final String TAG = ForoActivity.class.getSimpleName();

    private String usuario;
    private ForoAdapter adapter;
    private SwipeRefreshLayout swipeRefreshLayout;
    private ProgressBar loader;
    private EditText etMensaje;
    private Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_foro);

        usuario = new SessionManager(this).getUsername();

        loader = findViewById(R.id.loader);
        etMensaje = findViewById(R.id.etMensaje);
        btnEnviar = findViewById(R.id.btnEnviar);
        swipeRefreshLayout = findViewById(R.id.my_swipe_refresh);
        RecyclerView recyclerView = findViewById(R.id.my_recycler_view);

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ForoAdapter();
        recyclerView.setAdapter(adapter);

        swipeRefreshLayout.setOnRefreshListener(this::cargarMensajes);

        btnEnviar.setOnClickListener(v -> enviarMensaje());

        cargarMensajes();
    }

    private void cargarMensajes() {
        loader.setVisibility(View.VISIBLE);
        API.getForoApi().getMensajes().enqueue(new Callback<List<ForoMensaje>>() {
            @Override
            public void onResponse(Call<List<ForoMensaje>> call, Response<List<ForoMensaje>> response) {
                loader.setVisibility(View.GONE);
                swipeRefreshLayout.setRefreshing(false);
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setData(response.body());
                } else {
                    Toast.makeText(ForoActivity.this,
                            "Error al cargar el foro: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ForoMensaje>> call, Throwable t) {
                loader.setVisibility(View.GONE);
                swipeRefreshLayout.setRefreshing(false);
                Log.d(TAG, "Error: " + t);
                Toast.makeText(ForoActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void enviarMensaje() {
        String texto = etMensaje.getText().toString().trim();
        if (texto.isEmpty()) {
            Toast.makeText(this, "Escribe algo primero", Toast.LENGTH_SHORT).show();
            return;
        }

        btnEnviar.setEnabled(false);
        API.getForoApi().publicar(new ForoMensaje(usuario, texto)).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                btnEnviar.setEnabled(true);
                if (response.code() == 201) {
                    etMensaje.setText("");
                    cargarMensajes();
                } else {
                    Toast.makeText(ForoActivity.this,
                            "No se pudo publicar: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                btnEnviar.setEnabled(true);
                Toast.makeText(ForoActivity.this, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }
}