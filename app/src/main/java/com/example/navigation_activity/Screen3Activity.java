package com.example.navigation_activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen3Activity : L'écran de récapitulatif.
 * Il reçoit les informations de l'utilisateur et les affiche proprement.
 */
public class Screen3Activity extends AppCompatActivity {

    // Variables pour nos composants graphiques
    private TextView affichageRecap;
    private Button boutonRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // On lie cet écran à son interface visuelle
        setContentView(R.layout.activity_screen3);

        // 1. Initialisation des composants par leurs IDs
        affichageRecap = findViewById(R.id.tv_recap_contenu);
        boutonRetour   = findViewById(R.id.btn_retour);

        // 2. On récupère le "colis" (Intent) envoyé par l'écran précédent
        Intent intentionRecue = getIntent();
        
        if (intentionRecue != null) {
            // Extraction des données avec les mêmes noms de clés que dans MainActivity
            String nom   = intentionRecue.getStringExtra("NOM_UTILISATEUR");
            String email = intentionRecue.getStringExtra("EMAIL_UTILISATEUR");
            String ville = intentionRecue.getStringExtra("VILLE_UTILISATEUR");

            // 3. On prépare un message de bienvenue personnalisé et humain
            String messageBienvenue = "Merci de votre inscription !\n\n" +
                                     "Nom : " + verifier(nom) + "\n" +
                                     "Email : " + verifier(email) + "\n" +
                                     "Ville : " + verifier(ville) + "\n\n" +
                                     "Nous sommes ravis de vous compter parmi nous.";

            // On affiche le message final
            affichageRecap.setText(messageBienvenue);
        }

        // 4. Action pour fermer cet écran et revenir en arrière
        boutonRetour.setOnClickListener(v -> {
            finish(); // Ferme simplement l'activité actuelle
        });
    }

    /**
     * Une petite méthode utilitaire pour éviter d'afficher "null" 
     * si l'utilisateur a oublié de remplir un champ.
     */
    private String verifier(String texte) {
        if (texte == null || texte.isEmpty()) {
            return "Non renseigné";
        }
        return texte;
    }
}
