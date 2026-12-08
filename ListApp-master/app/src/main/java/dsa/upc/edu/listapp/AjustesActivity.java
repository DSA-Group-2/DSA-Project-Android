package dsa.upc.edu.listapp;


import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;

import dsa.upc.edu.listapp.github.SessionManager;

public class AjustesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajustes);

        Button btnVolver = findViewById(R.id.btnVolver);
        Button btnLogout = findViewById(R.id.btnLogout);

        btnVolver.setOnClickListener(v -> finish());

        btnLogout.setOnClickListener(v -> {
            new SessionManager(this).cerrar();

            Intent intent = new Intent(
                    AjustesActivity.this,
                    LoginActivity.class
            );

            //evitar q el usuario vuelva a la sesion con el botón atras móvil.
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();
        });
    }
}

