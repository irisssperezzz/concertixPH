package com.example.concertixadmin.for_event;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class EventDashboard extends AppCompatActivity {

    private static final String TAG = "EventDashboard";
    private ArrayList<EventsReference> event_ref = new ArrayList<>();
    private EventAdapter eventsAdapter;
    FirebaseFirestore db;
    private Button add_eve;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.event_dashboard);

        db = FirebaseFirestore.getInstance();
        fetchEventsFromFirestore();

        // button for events
        add_eve = findViewById(R.id.add_event);

        RecyclerView recyclerView = findViewById(R.id.recycle_events_viewer);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        eventsAdapter = new EventAdapter(this, event_ref);
        recyclerView.setAdapter(eventsAdapter);

        add_eve.setOnClickListener(v -> {
            startActivity(new Intent(EventDashboard.this, AddEvent.class));
        });

    }

    /**
     * Fetches the list of events from Firestore and updates the RecyclerView.
     */
    private void fetchEventsFromFirestore() {
        db.collection("eventstest")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {

                            // clear list
                            event_ref.clear();

                            // Iterate through each document in the query result
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                // Convert document data to an EventsModel object
                                EventsReference event = document.toObject(EventsReference.class);

                                // Add the event to the list
                                event_ref.add(event);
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