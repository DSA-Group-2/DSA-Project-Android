package dsa.upc.edu.listapp;

import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import android.widget.TextView;

import java.util.List;

import dsa.upc.edu.listapp.github.*;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import android.view.View;
import android.widget.ProgressBar;

public class InsigniasActivity extends AppCompatActivity {

    String usuario;

    private RecyclerView recyclerView;
    private InsigniasAdapter adapter;
    private RecyclerView.LayoutManager layoutManager;
    private SwipeRefreshLayout swipeRefreshLayout;
    private ProgressBar loader;

    private final String TAG = InsigniasActivity.class.getSimpleName();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insignias);

        Button btnVolver = findViewById(R.id.btnVolver);

        btnVolver.setOnClickListener(v -> {
            finish();
        });

        usuario = getIntent().getStringExtra("nif");

        TextView txtUsuario = (TextView) findViewById(R.id.txtUsuario);
        loader = (ProgressBar) findViewById(R.id.loader);

        txtUsuario.setText("Usuario: " + usuario);

        recyclerView = (RecyclerView) findViewById(R.id.my_recycler_view);
        swipeRefreshLayout = findViewById(R.id.my_swipe_refresh);

        recyclerView.setHasFixedSize(true);

        // use a linear layout manager
        layoutManager = new LinearLayoutManager(InsigniasActivity.this);
        recyclerView.setLayoutManager(layoutManager);

        // Set the adapter
        adapter = new InsigniasAdapter();
        recyclerView.setAdapter(adapter);

        doApiCall(null);

        swipeRefreshLayout.setOnRefreshListener(
                new SwipeRefreshLayout.OnRefreshListener() {
                    @Override
                    public void onRefresh() {
                        doApiCall(swipeRefreshLayout);
                    }
                }
        );

    }

    private void doApiCall(final SwipeRefreshLayout mySwipeRefreshLayout) {
        loader.setVisibility(View.VISIBLE);           // show bar (waiting starts)
        InsigniaApi insigniaService = API.getInsigniaApi();
        Call<List<Insignia>> call = insigniaService.insignias(usuario);

        call.enqueue(new Callback<List<Insignia>>() {
            @Override
            public void onResponse(Call<List<Insignia>> call, Response<List<Insignia>> response) {
                loader.setVisibility(View.GONE);
                if (response.body() != null) {
                    adapter.setData(response.body());
                }

                if(mySwipeRefreshLayout!=null) mySwipeRefreshLayout.setRefreshing(false);
            }
            @Override
            public void onFailure(Call<List<Insignia>> call, Throwable t) {
                loader.setVisibility(View.GONE);
                if(mySwipeRefreshLayout!=null) mySwipeRefreshLayout.setRefreshing(false);

                String msg = "Error in retrofit: "+t.toString();
                Log.d(TAG,msg);
                Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_LONG).show();
            }
        });
    }

}