package dsa.upc.edu.listapp;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;

import dsa.upc.edu.listapp.github.API;
import dsa.upc.edu.listapp.github.Credentials;
import dsa.upc.edu.listapp.github.SessionManager;
import dsa.upc.edu.listapp.github.Denuncia;
import dsa.upc.edu.listapp.github.UserApi;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// imports para conseguir la fecha:
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class DenunciaActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notificar_denuncia);

        Button BtnEnviar = (Button) findViewById(R.id.ButtonEnviar);
        Button BtnBack = (Button) findViewById(R.id.buttonBack);

        BtnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        BtnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                EditText title = (EditText) findViewById(R.id.title);
                EditText description = (EditText) findViewById(R.id.description);

                final TextView textView = (TextView) findViewById(R.id.FollowersResult);

                if (title.getText().toString().isEmpty() ||
                        description.getText().toString().isEmpty()) {

                    textView.setText("Rellena todos los campos");
                    return;
                }

                String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

                String sender = new SessionManager(DenunciaActivity.this).getUsername();
                Denuncia denuncia = new Denuncia(date, title.getText().toString(),
                        description.getText().toString(), sender);

                Call<Void> call = API.getUserApi().denunciar(denuncia);
                call.enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        if (response.code() == 201) {
                            Intent intent = new Intent(DenunciaActivity.this, MenuActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                        } else {
                            textView.setText("Error en el proceso de denuncia");
                        }
                    }
                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        textView.setText("Algo ha ido mal: " + t.getMessage());
                    }
                });
            }
        });
    }
}