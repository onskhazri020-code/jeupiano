package com.example.jeupiano;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button; // Import pour le bouton Déconnexion
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ChoixActivity extends AppCompatActivity {

    // On déclare des View ou LinearLayout pour les gros boutons car ce ne sont plus des balises <Button> simples
    View btnPianoGuide, btnPianoAuto;
    Button btnLogout;
    TextView txtWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choix);

        // 1. Récupération des éléments graphiques
        // Notez que les IDs correspondent à ceux du XML ci-dessus
        btnPianoGuide = findViewById(R.id.btnPianoGuide);
        btnPianoAuto = findViewById(R.id.btnPianoAuto);
        btnLogout = findViewById(R.id.btnLogout);
        txtWelcome = findViewById(R.id.txtWelcome);

        // 2. Récupérer le nom passé depuis l'écran de connexion (Optionnel)
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("login")) {
            String loginName = intent.getStringExtra("login");
            txtWelcome.setText("Salut " + loginName);
        }

        // 3. Gestion des clics
        // Vers Piano Guidé
        btnPianoGuide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChoixActivity.this, PianoGuideActivity.class);
                startActivity(intent);
            }
        });

        // Vers Piano Autonome
        btnPianoAuto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChoixActivity.this, PianoAutoActivity.class);
                startActivity(intent);
            }
        });

        // Déconnexion (Retour à l'accueil)
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Ferme cette activité et retourne à la précédente (ConnectActivity)
            }
        });
    }
}
