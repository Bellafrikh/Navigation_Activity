package com.example.navigation_activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity : Le point de départ de notre application.
 * C'est ici que l'utilisateur saisit ses informations.
 */
public class MainActivity extends AppCompatActivity {

    // On utilise des noms de variables parlants
    private EditText champNom, champEmail, champPhone, champAdresse, champVille;
    private Button boutonEnvoyer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. On relie le Java au XML (en utilisant les IDs corrigés)
        champNom     = findViewById(R.id.et_nom);
        champEmail   = findViewById(R.id.et_email);
        champPhone   = findViewById(R.id.et_phone);
        champAdresse = findViewById(R.id.et_adresse);
        champVille   = findViewById(R.id.et_ville);
        boutonEnvoyer = findViewById(R.id.btn_envoyer);

        // 2. On écoute le clic sur le bouton
        boutonEnvoyer.setOnClickListener(v -> {

            // Récupération des textes
            String nom   = champNom.getText().toString().trim();
            String email = champEmail.getText().toString().trim();
            String ville = champVille.getText().toString().trim();

            // 3. Validation "Humaine" : on vérifie si les champs importants sont remplis
            if (nom.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "S'il vous plaît, entrez au moins votre nom et votre email ", Toast.LENGTH_SHORT).show();
            } else {
                // 4. Passage à l'écran suivant (Screen3Activity)
                Intent passerEcran = new Intent(MainActivity.this, Screen3Activity.class);

                // On transmet les données
                passerEcran.putExtra("NOM_UTILISATEUR", nom);
                passerEcran.putExtra("EMAIL_UTILISATEUR", email);
                passerEcran.putExtra("VILLE_UTILISATEUR", ville);

                startActivity(passerEcran);
            }
        });
    }
}