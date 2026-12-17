package dsa.upc.edu.listapp;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.widget.Button;
import android.widget.Toast;

import dsa.upc.edu.listapp.github.*;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MediaActivity extends AppCompatActivity {

    RecyclerView recyclerVideos;
    MediaAdapter adapter;
    List<Media> videos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media);

        Button btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(v -> finish());

        recyclerVideos = findViewById(R.id.recyclerVideos);

        recyclerVideos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new MediaAdapter(videos);
        recyclerVideos.setAdapter(adapter);

        cargarVideos();
    }

    private void cargarVideos() {

        API.getMediaApi().getVideos().enqueue(new Callback<List<Media>>() {

            @Override
            public void onResponse(Call<List<Media>> call,
                                   Response<List<Media>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    videos.clear();
                    videos.addAll(response.body());
                    adapter.notifyDataSetChanged();

                } else {
                    Toast.makeText(MediaActivity.this,
                            "Error al cargar videos: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Media>> call, Throwable t) {

                Toast.makeText(MediaActivity.this,
                        "Error de conexion",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}

