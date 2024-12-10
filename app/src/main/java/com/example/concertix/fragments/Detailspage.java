package com.example.concertix.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.concertix.R;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

public class Detailspage extends Fragment {

    private static final String TAG = "Detailspage";
    private TextView eventTitle, eventDate, eventTime, eventPlace, aboutArtist, descArtist, titleArtist;
    private ImageView eventImage;
    private FirebaseFirestore db;

    private String eventTitleFromIntent;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detailspage, container, false);

        // Initialize views
        eventTitle = view.findViewById(R.id.event_title);
        eventImage = view.findViewById(R.id.event_image);
        eventDate = view.findViewById(R.id.event_date);
        eventTime = view.findViewById(R.id.event_time);
        eventPlace = view.findViewById(R.id.event_place);
        aboutArtist = view.findViewById(R.id.about_artist);
        descArtist = view.findViewById(R.id.desc_artist);
        titleArtist = view.findViewById(R.id.about_artist);

        // Initialize Firestore
        db = FirebaseFirestore.getInstance();

        // Retrieve eventTitle from Intent
        if (getArguments() != null) {
            eventTitleFromIntent = getArguments().getString("eventTitle");
        }

        // Fetch event data based on eventTitle
        getEventDetails();

        return view;
    }

    private void getEventDetails() {
        // Query Firestore to get the event details by eventTitle
        db.collection("events")
                .whereEqualTo("eventTitle", eventTitleFromIntent)  // Use the eventTitle or other unique identifier
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        QuerySnapshot querySnapshot = task.getResult();
                        if (!querySnapshot.isEmpty()) {
                            // Assuming there is only one document with the same eventTitle
                            QueryDocumentSnapshot document = (QueryDocumentSnapshot) querySnapshot.getDocuments().get(0);
                            updateUI(document);
                        } else {
                            Log.d(TAG, "No event found with the title: " + eventTitleFromIntent);
                        }
                    } else {
                        Log.d(TAG, "Error fetching event details: ", task.getException());
                    }
                });
    }

    private void updateUI(QueryDocumentSnapshot document) {
        eventTitle.setText(document.getString("eventTitle"));
        eventDate.setText("Date: " + document.getString("eventDate"));
        eventTime.setText("Time: " + document.getString("eventTime"));
        eventPlace.setText("Venue: " + document.getString("eventPlace"));
        aboutArtist.setText(document.getString("aboutArtist"));
        descArtist.setText(document.getString("eventDescription"));
        aboutArtist.setText("About " + document.getString("eventArtist"));

        String imageUrl = document.getString("eventImg");
        if (imageUrl != null) {
            Glide.with(this).load(imageUrl).into(eventImage);
        }
    }
}