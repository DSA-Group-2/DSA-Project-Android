package dsa.upc.edu.listapp;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import dsa.upc.edu.listapp.github.API;
import dsa.upc.edu.listapp.github.SessionManager;
import dsa.upc.edu.listapp.github.User;
import dsa.upc.edu.listapp.github.UserApi;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class
RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        Button button = (Button) findViewById(R.id.loginButton);
        Button btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(v -> finish());

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = ((EditText) findViewById(R.id.username)).getText().toString().trim();
                String email = ((EditText) findViewById(R.id.mail)).getText().toString().trim();
                String password = ((EditText) findViewById(R.id.password)).getText().toString();
                final TextView textView = (TextView) findViewById(R.id.registerResult);

                if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    textView.setText("Rellena todos los campos");
                    return;
                }

                if (!email.contains("@") || !email.contains(".")) {
                    textView.setText("El correo electrónico no es válido");
                    return;
                }


                User user = new User(username, email, password);
                Call<Void> call = API.getUserApi().register(user);
                call.enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        Log.d("REGISTER", "Código HTTP: " + response.code());
                        if (response.code() == 201) {
                            new SessionManager(RegisterActivity.this).guardar(username);
                            Intent intent = new Intent(RegisterActivity.this, MenuActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                        } else if (response.code() == 409) {
                            textView.setText("El usuario ya existe");
                        } else {
                            textView.setText("Error en el registro");
                        }
                    }
                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        textView.setText("Algo ha ido mal: " + t.getMessage());
                        Log.e("REGISTER", "Error de conexión", t);
                    }
                });
            }
        });
    }
}