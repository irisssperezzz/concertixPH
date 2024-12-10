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

        db.collection("events").get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            EventsReference event = document.toObject(EventsReference.class);
                            event.setId(document.getId());
                            event_ref.add(event);
                        }
                        eventsAdapter.notifyDataSetChanged();
                    }
                });
    }
}