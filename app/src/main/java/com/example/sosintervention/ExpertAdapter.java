// el package mta3 el projet
package com.example.sosintervention;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

// el adapter el moo5ssas: yarsem kol ligne mta3 el liste (ArrayAdapter<Expert> 7asb el consigne)
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // loun el kteba el 3adi: nektbouh mara bark bech nraj3oulou ba3d el style el 5ass
    private ColorStateList couleurTexteDefaut;

    // constructeur: context + liste el experts
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // 5) ken el ligne mazel ma tsna3etch, n3amlou inflate lel item_expert
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
        }

        // el expert mta3 el position hedhi (fil liste el thahra)
        Expert e = getItem(position);

        // rabt el 3anaser
        ImageView ivIcone = convertView.findViewById(R.id.iv_icone);
        TextView tvNom = convertView.findViewById(R.id.tv_nom);
        TextView tvSpecialite = convertView.findViewById(R.id.tv_specialite);
        TextView tvTarif = convertView.findViewById(R.id.tv_tarif);
        View vPastille = convertView.findViewById(R.id.v_pastille);

        // n7afdhou lawn el kteba el asli mara wa7da (9bal ma nbaddlouh)
        if (couleurTexteDefaut == null) {
            couleurTexteDefaut = tvNom.getTextColors();
        }

        // ta3mir el données
        ivIcone.setImageResource(e.getIconeResId());
        tvNom.setText(e.getNom());
        tvSpecialite.setText(e.getSpecialite());
        tvTarif.setText(formaterTarif(e.getTarifHoraire()));

        // pastille: khadhra ken disponible, 7amra ken la
        if (e.isEstDisponible()) {
            vPastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            vPastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // el 9a3da: indisponible ET tarif > 50 (strictement) => fond gris + tarif a7mar mchateb
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            // el kteba kolha ka7la 3la el fond el gris (7atta fil dark mode)
            tvNom.setTextColor(Color.BLACK);
            tvSpecialite.setTextColor(Color.BLACK);
            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // kol 7aja o5ra: nraj3ou el style el 3adi (daroury 5ater el lignes yetsta3mlou men jdid)
            convertView.setBackgroundColor(Color.TRANSPARENT);
            tvNom.setTextColor(couleurTexteDefaut);
            tvSpecialite.setTextColor(couleurTexteDefaut);
            tvTarif.setTextColor(couleurTexteDefaut);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }

    // tarif b "45 DT/h" (men ghir fasila ken 3adad s7i7)
    private String formaterTarif(double tarif) {
        if (tarif == Math.floor(tarif)) {
            return ((int) tarif) + " DT/h";
        }
        return tarif + " DT/h";
    }
}