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
import dsa.upc.edu.listapp.github.UserApi;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.HashMap;

public class
LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager session = new SessionManager(this);
        if (session.getUsername() != null) {
            startActivity(new Intent(LoginActivity.this, MenuActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_login);

        Button button = (Button) findViewById(R.id.loginButton);
        Button goRegister = (Button) findViewById(R.id.registerButton2);

        goRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                EditText name = (EditText) findViewById(R.id.name);
                EditText password = (EditText) findViewById(R.id.password);

                final TextView textView = (TextView) findViewById(R.id.registerResult);

                if (name.getText().toString().isEmpty() ||
                        password.getText().toString().isEmpty()) {

                    textView.setText("Rellena todos los campos");
                    return;
                }

                Credentials credentials = new Credentials(name.getText().toString(),
                        password.getText().toString()
                );

                UserApi userService = API.getUserApi();
                Call<HashMap<String, String>> call = userService.login(credentials);
                call.enqueue(new Callback<HashMap<String, String>>() {                    @Override
                    public void onResponse(Call<HashMap<String, String>> call, Response<HashMap<String, String>> response){
                        if (response.code() == 200 && response.body() != null) {

                            String username = response.body().get("username");
                            if (username == null) {
                                textView.setText("Respuesta sin username");
                                return;
                            }
                            session.guardar(username);
                            startActivity(new Intent(LoginActivity.this, MenuActivity.class));
                            finish();
                        }
                        else if (response.code() == 401) {
                            textView.setText("Usuario o contraseña incorrectos");
                        }
                        else {
                            textView.setText("Error" + response.code());
                        }
                    }

                    @Override
                    public void onFailure(Call<HashMap<String, String>> call, Throwable t) {
                        textView.setText("Algo ha ido mal: " + t.getMessage());
                    }
                });
            }
        });
    }
}