// 1) el package mta3 el projet
package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

// 2) el écran el awel: l'annuaire mta3 el experts
public class MainActivity extends AppCompatActivity {

    // 3) icônes mou2a99ta (system icons)، Omar wala ay wa7ed yenjem ybaddelhom men Vector Asset
    private static final int ICO_CAFE = android.R.drawable.ic_menu_manage;
    private static final int ICO_SERRURIER = android.R.drawable.ic_lock_lock;
    private static final int ICO_PLOMBIER = android.R.drawable.ic_menu_preferences;
    private static final int ICO_TELECOM = android.R.drawable.ic_menu_call;
    private static final int ICO_ELECTRICIEN = android.R.drawable.ic_menu_compass;
    private static final int ICO_CLIM = android.R.drawable.ic_menu_mylocation;

    // 4) el liste el kemla (12 experts) ma tetbaddelch abadan
    private ArrayList<Expert> tousLesExperts = new ArrayList<>();

    // 5) el liste el mar2iya (ba3d el filtre): hiya elli 3and el adapter
    private ArrayList<Expert> expertsAffiches = new ArrayList<>();

    // 6) adapter wa7ed bark: nasn3ouh mara w na3awnou bih toul el wa9t
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 7) bech el contenu ma yeta7ach te7t el status bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 8) rabt el 3anaser bel ids
        CheckBox cbDisponibles = findViewById(R.id.cb_disponibles);
        ListView lvExperts = findViewById(R.id.lv_experts);

        // 9) ta7mil el 12 experts fil mémoire w nabdaou nl3abou bel liste el kemla
        chargerExperts();
        expertsAffiches.addAll(tousLesExperts);

        // 10) création el adapter mara wa7da
        adapter = new ExpertAdapter(this, expertsAffiches);
        lvExperts.setAdapter(adapter);

        // 11) kol ma el CheckBox tet3adel: nfiltriw bnafs el adapter (bidoun new ExpertAdapter)
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> filtrer(isChecked));

        // 12) clic 3la ligne: nefta7 DetailActivity
        lvExperts.setOnItemClickListener((parent, view, position, id) -> ouvrirDetail(position));
    }

    // 13) filtre: nbaddlou contenu el adapter el mawjoud (clear + addAll + notify)
    private void filtrer(boolean seulementDisponibles) {
        // 14) liste mou2a99ta men tousLesExperts (mouch men expertsAffiches!)
        ArrayList<Expert> resultat = new ArrayList<>();
        for (Expert e : tousLesExperts) {
            if (!seulementDisponibles || e.isEstDisponible()) {
                resultat.add(e);
            }
        }
        adapter.clear();
        adapter.addAll(resultat);
        adapter.notifyDataSetChanged();
    }

    // 15) ba3th kol les infos mta3 el expert + position + total lel DetailActivity
    private void ouvrirDetail(int position) {
        Expert e = adapter.getItem(position);
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(Keys.EXPERT_NOM, e.getNom());
        intent.putExtra(Keys.EXPERT_SPECIALITE, e.getSpecialite());
        intent.putExtra(Keys.EXPERT_TARIF, e.getTarifHoraire());
        intent.putExtra(Keys.EXPERT_TELEPHONE, e.getTelephone());
        intent.putExtra(Keys.EXPERT_EMAIL, e.getEmail());
        intent.putExtra(Keys.EXPERT_LATITUDE, e.getLatitude());
        intent.putExtra(Keys.EXPERT_LONGITUDE, e.getLongitude());
        intent.putExtra(Keys.EXPERT_DISPO, e.isEstDisponible());
        intent.putExtra(Keys.EXPERT_ICONE, e.getIconeResId());
        // 16) position 0-based fil liste el mar2iya (DetailActivity ta3mel +1 bech tel3a "n°4")
        intent.putExtra(Keys.EXPERT_POSITION, position);
        // 17) 3adad el experts el mar2iyin 7ata houma (mouch dima 12)
        intent.putExtra(Keys.EXPERT_TOTAL, adapter.getCount());
        startActivity(intent);
    }

    // 18) ta7mil 12 expert (disponibles w indisponibles, b tarifs mo5talfa)
    private void chargerExperts() {
        // 19) cas test: tarif 50 bel dhabt + indisponible = style normal (strictement > 50 seulement)
        tousLesExperts.add(new Expert("Ali Ben Salah", "Serrurier", 40, "+21620100101", "ali.bensalah@example.com", 36.8065, 10.1815, true, ICO_SERRURIER));
        tousLesExperts.add(new Expert("Sami Trabelsi", "Plombier", 55, "+21620100102", "sami.trabelsi@example.com", 36.8665, 10.1647, false, ICO_PLOMBIER));
        tousLesExperts.add(new Expert("Mohamed Gharbi", "Réparateur machine à café", 35, "+21620100103", "mohamed.gharbi@example.com", 34.7406, 10.7603, true, ICO_CAFE));
        tousLesExperts.add(new Expert("Karim Jlassi", "Réparateur Telecom", 60, "+21620100104", "karim.jlassi@example.com", 35.8256, 10.6369, true, ICO_TELECOM));
        tousLesExperts.add(new Expert("Walid Mejri", "Électricien", 45, "+21620100105", "walid.mejri@example.com", 36.7531, 10.2189, false, ICO_ELECTRICIEN));
        tousLesExperts.add(new Expert("Hichem Bouzid", "Technicien climatisation", 70, "+21620100106", "hichem.bouzid@example.com", 36.4561, 10.7376, false, ICO_CLIM));
        tousLesExperts.add(new Expert("Nizar Hamdi", "Plombier", 30, "+21620100107", "nizar.hamdi@example.com", 37.2744, 9.8739, true, ICO_PLOMBIER));
        tousLesExperts.add(new Expert("Fares Chebbi", "Serrurier", 50, "+21620100108", "fares.chebbi@example.com", 35.7643, 10.8113, false, ICO_SERRURIER));
        tousLesExperts.add(new Expert("Slim Dridi", "Électricien", 65, "+21620100109", "slim.dridi@example.com", 36.8782, 10.3247, true, ICO_ELECTRICIEN));
        tousLesExperts.add(new Expert("Anis Rezgui", "Réparateur machine à café", 52.5, "+21620100110", "anis.rezgui@example.com", 36.8065, 10.1815, false, ICO_CAFE));
        tousLesExperts.add(new Expert("Mehdi Souissi", "Réparateur Telecom", 38, "+21620100111", "mehdi.souissi@example.com", 34.7406, 10.7603, true, ICO_TELECOM));
        tousLesExperts.add(new Expert("Rami Khlifi", "Technicien climatisation", 48, "+21620100112", "rami.khlifi@example.com", 35.8256, 10.6369, false, ICO_CLIM));
    }
}