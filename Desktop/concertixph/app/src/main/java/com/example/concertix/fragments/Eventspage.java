package com.example.concertix.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertix.adapters.EventsAdapter;
import com.example.concertix.R;
import com.example.concertix.models.EventsModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class Eventspage extends Fragment {

    // Tag for logging purposes
    private static final String TAG = "Eventspage";

    // List to hold the event data models
    private ArrayList<EventsModel> eventsModels = new ArrayList<>();

    // Adapter to bind event data to the RecyclerView
    private EventsAdapter eventsAdapter;

    // Firestore instance for database operations
    private FirebaseFirestore db;
    private Button viewDetails;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_eventspage, container, false);

        viewDetails = view.findViewById(R.id.view_details_button);

        // Initialize Firestore instance
        db = FirebaseFirestore.getInstance();

        // Fetch event data from Firestore
        fetchEventsFromFirestore();

        // Set up RecyclerView to display events
        RecyclerView recyclerView = view.findViewById(R.id.events_recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize the adapter and attach it to the RecyclerView
        eventsAdapter = new EventsAdapter(getContext(), eventsModels);
        recyclerView.setAdapter(eventsAdapter);

        return view;
    }

    /**
     * Fetches the list of events from Firestore and updates the RecyclerView.
     */
    private void fetchEventsFromFirestore() {
        db.collection("events")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            // Iterate through each document in the query result
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                // Convert document data to an EventsModel object
                                EventsModel event = document.toObject(EventsModel.class);

                                // Add the event to the list
                                eventsModels.add(event);
                            }

                            // Notify the adapter that data has changed
                            eventsAdapter.notifyDataSetChanged();
                        } else {
                            // Log an error message if the query fails
                            Log.w(TAG, "Error getting documents.", task.getException());
                        }
                    }
                });
    }
}
