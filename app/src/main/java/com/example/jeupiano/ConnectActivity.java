package com.example.jeupiano;

import android.content.Intent; // Added import for Intent
import android.os.Bundle;
import android.widget.Button;    // Added import for Button
import android.widget.EditText;  // Added import for EditText

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConnectActivity extends AppCompatActivity {

    EditText login, password;
    Button btnConnexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_connect);

        login = findViewById(R.id.login);
        password = findViewById(R.id.password);
        btnConnexion = findViewById(R.id.btnConnexion);

        btnConnexion.setOnClickListener(v -> {
            String nom = login.getText().toString();

            Intent intent = new Intent(ConnectActivity.this,
                    ChoixActivity.class);
            intent.putExtra("login", nom);
            startActivity(intent);

            finish(); // IMPORTANT (bloque retour vers login)
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed(); // Ideally call super first
        moveTaskToBack(true); // va à l'écran Android
    }
}
