//el package mta3 el projet
package com.example.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

//el écran el theni: fiche d'intervention mta3 el expert
public class DetailActivity extends AppCompatActivity {

    //el signature mta3 el mail (esm elli ya3mel el dépôt: Maamoun)
    private static final String SIGNATURE = "Maamoun Khedher";

    //données el expert elli jawna men MainActivity
    private String nom, specialite, telephone, email;
    private double latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        //bech el contenu ma yet7attech te7t el status bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //rabt el donnees
        ImageView ivIcone = findViewById(R.id.iv_icone_detail);
        TextView tvRang = findViewById(R.id.tv_rang_detail);
        TextView tvNom = findViewById(R.id.tv_nom_detail);
        TextView tvSpecialite = findViewById(R.id.tv_specialite_detail);
        TextView tvTarif = findViewById(R.id.tv_tarif_detail);
        TextView tvDispo = findViewById(R.id.tv_dispo_detail);
        TextView tvTelephone = findViewById(R.id.tv_telephone_detail);
        TextView tvEmail = findViewById(R.id.tv_email_detail);
        Button btnAppeler = findViewById(R.id.btn_appeler);
        Button btnLocaliser = findViewById(R.id.btn_localiser);
        Button btnDevis = findViewById(R.id.btn_devis);

        //ista9bel el données b nafs el clés (men Keys)
        Intent recu = getIntent();
        nom = recu.getStringExtra(Keys.EXPERT_NOM);
        specialite = recu.getStringExtra(Keys.EXPERT_SPECIALITE);
        double tarif = recu.getDoubleExtra(Keys.EXPERT_TARIF, 0);
        telephone = recu.getStringExtra(Keys.EXPERT_TELEPHONE);
        email = recu.getStringExtra(Keys.EXPERT_EMAIL);
        latitude = recu.getDoubleExtra(Keys.EXPERT_LATITUDE, 0);
        longitude = recu.getDoubleExtra(Keys.EXPERT_LONGITUDE, 0);
        boolean dispo = recu.getBooleanExtra(Keys.EXPERT_DISPO, false);
        int icone = recu.getIntExtra(Keys.EXPERT_ICONE, 0);
        int position = recu.getIntExtra(Keys.EXPERT_POSITION, 0);
        int total = recu.getIntExtra(Keys.EXPERT_TOTAL, 0);

        // affich el profil el kemel
        ivIcone.setImageResource(icone);
        tvRang.setText("Intervenant n°" + (position + 1) + " sur " + total);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText("Tarif : " + formaterTarif(tarif));
        tvTelephone.setText("Tél : " + telephone);
        tvEmail.setText("Email : " + email);

        // disponibilité: khadhra ken disponible, 7amra ken la
        if (dispo) {
            tvDispo.setText("Disponible");
            tvDispo.setTextColor(Color.parseColor("#2E7D32"));
        } else {
            tvDispo.setText("Indisponible");
            tvDispo.setTextColor(Color.parseColor("#C62828"));
        }

        //bouton Appeler: ACTION_DIAL yet7al el composeur m3a el ra9m (men ghir permission)
        btnAppeler.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
            lancerIntent(intent, "Impossible d'appeler : aucune application de téléphone disponible");
        });

        //bouton Localiser: geo: yet7al el carte 3la les coordonnées GPS
        btnLocaliser.setOnClickListener(v -> {
            Uri geo = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
            Intent intent = new Intent(Intent.ACTION_VIEW, geo);
            lancerIntent(intent, "Impossible de localiser : aucune application de cartographie disponible");
        });

        //bouton Devis: ACTION_SENDTO m3a mailto (destinataire + objet + corps)
        btnDevis.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            //el message youfa bel signature (esm w prénom el kemel)
            String corps = "Bonjour " + nom + ",\n\n"
                    + "Je souhaite obtenir un devis pour une intervention de " + specialite + ".\n\n"
                    + "Cordialement,\n"
                    + SIGNATURE;
            intent.putExtra(Intent.EXTRA_TEXT, corps);
            lancerIntent(intent, "Impossible d'envoyer un devis : aucune application de messagerie disponible");
        });
    }

    //verif 9bal startActivity: wou9ou3 application compatible (resolveActivity) sinon Toast
    private void lancerIntent(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }

    //tarif b "45 DT/h" (men ghir fasil ken 3adad s7i7)
    private String formaterTarif(double tarif) {
        if (tarif == Math.floor(tarif)) {
            return ((int) tarif) + " DT/h";
        }
        return tarif + " DT/h";
    }
}