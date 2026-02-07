package com.example.jeupiano;

import android.app.AlertDialog;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Random;

public class PianoGuideActivity extends AppCompatActivity implements View.OnClickListener {

    // UI Components (Les touches)
    private Button doBtn, reBtn, miBtn, faBtn, solBtn;

    // Lecteurs audio pour les sons
    private MediaPlayer mpDo, mpRe, mpMi, mpFa, mpSol;

    // Variables pour la logique du jeu
    private ArrayList<String> sequence; // La séquence de notes à suivre
    private int currentIndex = 0;       // Position actuelle dans la séquence
    private final int SEQUENCE_LENGTH = 5; // Longueur de la séquence

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_piano_guide);

        // 1. Initialisation des boutons
        doBtn = findViewById(R.id.doBtn);
        reBtn = findViewById(R.id.reBtn);
        miBtn = findViewById(R.id.miBtn);
        faBtn = findViewById(R.id.faBtn);
        solBtn = findViewById(R.id.solBtn);

        // 2. Ajout des écouteurs de clics
        doBtn.setOnClickListener(this);
        reBtn.setOnClickListener(this);
        miBtn.setOnClickListener(this);
        faBtn.setOnClickListener(this);
        solBtn.setOnClickListener(this);

        // 3. Initialisation des sons (Assurez-vous d'avoir les fichiers doo, re, mi, fa, sol dans res/raw)
        mpDo = MediaPlayer.create(this, R.raw.doo);
        mpRe = MediaPlayer.create(this, R.raw.re);
        mpMi = MediaPlayer.create(this, R.raw.mi);
        mpFa = MediaPlayer.create(this, R.raw.fa);
        mpSol = MediaPlayer.create(this, R.raw.sol);

        // 4. Démarrer le jeu
        startNewGame();
    }

    private void startNewGame() {
        // Générer une nouvelle séquence aléatoire
        sequence = generateRandomSequence(SEQUENCE_LENGTH);
        currentIndex = 0;

        // Montrer la première note à jouer
        highlightNextNote();
    }

    // Génère une séquence aléatoire de notes comme ["DO", "RE", "MI"...]
    private ArrayList<String> generateRandomSequence(int length) {
        ArrayList<String> newSeq = new ArrayList<>();
        String[] notes = {"DO", "RE", "MI", "FA", "SOL"};
        Random rand = new Random();
        for (int i = 0; i < length; i++) {
            newSeq.add(notes[rand.nextInt(notes.length)]);
        }
        return newSeq;
    }

    // Met en évidence (Orange) le bouton que l'utilisateur doit presser
    private void highlightNextNote() {
        // D'abord, on remet toutes les touches en blanc
        resetButtonColors();

        if (currentIndex < sequence.size()) {
            String nextNote = sequence.get(currentIndex);

            // Couleur Orange pour la note active
            int orangeColor = Color.parseColor("#FF9800");

            switch (nextNote) {
                case "DO": doBtn.setBackgroundColor(orangeColor); break;
                case "RE": reBtn.setBackgroundColor(orangeColor); break;
                case "MI": miBtn.setBackgroundColor(orangeColor); break;
                case "FA": faBtn.setBackgroundColor(orangeColor); break;
                case "SOL": solBtn.setBackgroundColor(orangeColor); break;
            }

            // Petit message d'aide
            Toast.makeText(this, "Joue la note : " + nextNote, Toast.LENGTH_SHORT).show();
        } else {
            // Jeu Gagné
            showVictoryDialog();
        }
    }

    // Réinitialise toutes les touches en BLANC (Correction ici pour éviter le bleu)
    private void resetButtonColors() {
        int whiteColor = Color.WHITE;
        int blackTextColor = Color.BLACK;

        // On force le fond blanc et le texte noir pour chaque bouton
        doBtn.setBackgroundColor(whiteColor);
        doBtn.setTextColor(blackTextColor);

        reBtn.setBackgroundColor(whiteColor);
        reBtn.setTextColor(blackTextColor);

        miBtn.setBackgroundColor(whiteColor);
        miBtn.setTextColor(blackTextColor);

        faBtn.setBackgroundColor(whiteColor);
        faBtn.setTextColor(blackTextColor);

        solBtn.setBackgroundColor(whiteColor);
        solBtn.setTextColor(blackTextColor);
    }

    @Override
    public void onClick(View v) {
        String playedNote = "";

        // Identifier quel bouton a été cliqué et jouer le son
        int id = v.getId();
        if (id == R.id.doBtn) {
            if (mpDo != null) mpDo.start();
            playedNote = "DO";
        } else if (id == R.id.reBtn) {
            if (mpRe != null) mpRe.start();
            playedNote = "RE";
        } else if (id == R.id.miBtn) {
            if (mpMi != null) mpMi.start();
            playedNote = "MI";
        } else if (id == R.id.faBtn) {
            if (mpFa != null) mpFa.start();
            playedNote = "FA";
        } else if (id == R.id.solBtn) {
            if (mpSol != null) mpSol.start();
            playedNote = "SOL";
        }

        // Vérifier si la note jouée est la bonne
        checkNote(playedNote);
    }

    private void checkNote(String playedNote) {
        if (currentIndex < sequence.size()) {
            String expectedNote = sequence.get(currentIndex);

            if (playedNote.equals(expectedNote)) {
                // Correct ! On passe à la note suivante
                currentIndex++;
                highlightNextNote();
            } else {
                // Faux ! On prévient l'utilisateur
                Toast.makeText(this, "Mauvaise note ! Essaie encore : " + expectedNote, Toast.LENGTH_SHORT).show();
                // On ne change pas l'index, l'utilisateur doit réessayer
            }
        }
    }

    private void showVictoryDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Bravo !")
                .setMessage("Tu as terminé la séquence avec succès !")
                .setPositiveButton("Rejouer", (dialog, which) -> startNewGame())
                .setNegativeButton("Quitter", (dialog, which) -> finish())
                .setCancelable(false)
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Libérer les ressources audio
        if (mpDo != null) mpDo.release();
        if (mpRe != null) mpRe.release();
        if (mpMi != null) mpMi.release();
        if (mpFa != null) mpFa.release();
        if (mpSol != null) mpSol.release();
    }
}
