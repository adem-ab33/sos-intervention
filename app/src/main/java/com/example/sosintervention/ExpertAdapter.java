// 1) el package mta3 el projet
package com.example.sosintervention;

import android.content.Context;
import android.widget.ArrayAdapter;
import java.util.ArrayList;

// 2) stub moo9tet: Omar howa elli yekmel getView() fil branche mta3o
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // 3) constructeur: context + liste el experts
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }
}