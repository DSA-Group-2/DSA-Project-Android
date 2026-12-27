package dsa.upc.edu.listapp;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import dsa.upc.edu.listapp.github.API;
import dsa.upc.edu.listapp.github.Question;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class QuestionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        Button btnEnviar = findViewById(R.id.ButtonEnviar);
        Button btnBack = findViewById(R.id.buttonBack);

        EditText title = findViewById(R.id.title);
        EditText description = findViewById(R.id.description);
        TextView textView = findViewById(R.id.FollowersResult);

        btnBack.setOnClickListener(v -> {
            finish();
        });

        btnEnviar.setOnClickListener(v -> {

            if (title.getText().toString().trim().isEmpty() ||
                    description.getText().toString().trim().isEmpty()) {

                textView.setText("Rellena todos los campos");
                return;
            }

            String date = new SimpleDateFormat("dd/MM/yyyy",
                    Locale.getDefault()).format(new Date());

            String sender = getIntent().getStringExtra("user");

            if (sender == null || sender.isEmpty()) {
                sender = "ElChavalPeca";
            }

            Question question = new Question(
                    date,
                    title.getText().toString(),
                    description.getText().toString(),
                    sender
            );

            Call<Question> call = API.getQuestionApi().enviarPregunta(question);

            call.enqueue(new Callback<Question>() {
                @Override
                public void onResponse(Call<Question> call,
                                       Response<Question> response) {

                    if (response.code() == 201) {

                        Toast.makeText(QuestionActivity.this,
                                "Pregunta enviada correctamente",
                                Toast.LENGTH_SHORT).show();

                        finish();

                    } else {
                        textView.setText("Error al enviar la pregunta");
                    }
                }

                @Override
                public void onFailure(Call<Question> call, Throwable t) {
                    textView.setText("Error de conexión");
                }
            });
        });
    }
}