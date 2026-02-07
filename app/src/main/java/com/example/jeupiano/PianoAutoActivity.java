package com.example.jeupiano;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class PianoAutoActivity extends AppCompatActivity implements View.OnClickListener {

    Button doBtn, reBtn, miBtn, faBtn, solBtn;
    MediaPlayer mpDo, mpRe, mpMi, mpFa, mpSol;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_piano_auto); // Vérifiez que c'est bien ce fichier XML

        // 1. Liaison avec le XML
        doBtn = findViewById(R.id.doBtn);
        reBtn = findViewById(R.id.reBtn);
        miBtn = findViewById(R.id.miBtn);
        faBtn = findViewById(R.id.faBtn);
        solBtn = findViewById(R.id.solBtn);

        // 2. IMPORTANT : Activer l'écouteur de clics
        // Si ces lignes manquent, les boutons ne feront rien !
        doBtn.setOnClickListener(this);
        reBtn.setOnClickListener(this);
        miBtn.setOnClickListener(this);
        faBtn.setOnClickListener(this);
        solBtn.setOnClickListener(this);

        // 3. Chargement des sons
        mpDo = MediaPlayer.create(this, R.raw.doo);
        mpRe = MediaPlayer.create(this, R.raw.re);
        mpMi = MediaPlayer.create(this, R.raw.mi);
        mpFa = MediaPlayer.create(this, R.raw.fa);
        mpSol = MediaPlayer.create(this, R.raw.sol);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        // Pour debug, vous pouvez ajouter un Toast ici pour vérifier que le clic arrive bien
        // Toast.makeText(this, "Clic reçu !", Toast.LENGTH_SHORT).show();

        if (id == R.id.doBtn) {
            if (mpDo != null) mpDo.start();
        } else if (id == R.id.reBtn) {
            if (mpRe != null) mpRe.start();
        } else if (id == R.id.miBtn) {
            if (mpMi != null) mpMi.start();
        } else if (id == R.id.faBtn) {
            if (mpFa != null) mpFa.start();
        } else if (id == R.id.solBtn) {
            if (mpSol != null) mpSol.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mpDo != null) mpDo.release();
        if (mpRe != null) mpRe.release();
        if (mpMi != null) mpMi.release();
        if (mpFa != null) mpFa.release();
        if (mpSol != null) mpSol.release();
    }
}
