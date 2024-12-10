package com.example.concertix.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;

import com.example.concertix.R;
import com.google.firebase.firestore.FirebaseFirestore;

public class Detailspage extends Fragment {

    private static final String TAG = "Detailspage";
<<<<<<< HEAD
    private TextView eventTitle, eventDate, eventTime, eventPlace, aboutArtist, descArtist;
=======
    private TextView eventTitle, eventDate, eventTime, eventPlace, aboutArtist, descArtist, ticketsTitle;
>>>>>>> parent of 13f3213 (feat: Details page)
    private ImageView eventImage;
    private ScrollView scrollView;
    private FirebaseFirestore db;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_detailspage, container, false);

        eventTitle = view.findViewById(R.id.event_title);
        eventImage = view.findViewById(R.id.event_image);
        eventDate = view.findViewById(R.id.event_date);
        eventTime = view.findViewById(R.id.event_time);
        eventPlace = view.findViewById(R.id.event_place);
        aboutArtist = view.findViewById(R.id.about_artist);
        descArtist = view.findViewById(R.id.desc_artist);
<<<<<<< HEAD

        // Initialize Firestore
=======
        ticketsTitle = view.findViewById(R.id.tickets_title);
        scrollView = view.findViewById(R.id.scrollView);
>>>>>>> parent of 13f3213 (feat: Details page)
        db = FirebaseFirestore.getInstance();

        return view;
    }
}