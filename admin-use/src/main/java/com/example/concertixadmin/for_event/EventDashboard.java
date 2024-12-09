package com.example.concertixadmin.for_event;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.MainDashboard;
import com.example.concertixadmin.R;
import com.example.concertixadmin.for_account.UpdateDeleteUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class EventDashboard extends AppCompatActivity {

    private ArrayList<EventsReference> event_ref;
    private EventsAdapter eventsAdapter;
    private SearchView searchbar;
    private Button add_eve;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.event_dashboard);

        // button for events
        add_eve = findViewById(R.id.add_event);

        // search attributes
        searchbar = findViewById(R.id.search_for_events);
        searchbar.clearFocus();

        searchbar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return true;
            }
        });

        // initialize the variables
        RecyclerView events = findViewById(R.id.recycle_events_viewer);
        FirebaseFirestore data = FirebaseFirestore.getInstance();

        // new arraylist
        event_ref = new ArrayList<>();
        events.setHasFixedSize(true);
        events.setLayoutManager(new LinearLayoutManager(this));

        // add arraylist to the recycler view adapter class
        eventsAdapter = new EventsAdapter(this, event_ref);

        // set the adapter to the recycler viewer
        events.setAdapter(eventsAdapter);

        /*
         * Retrieving data from the FireStore
         * */
        data.collection("events").get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {
                        List<DocumentSnapshot> list = queryDocumentSnapshots.getDocuments();

                        for (DocumentSnapshot dsnaps : list) {
                            // passing the list unto the object class
                            EventsReference event_manage = dsnaps.toObject(EventsReference.class);

                            /*
                             * pass the document id inside the modal class (EventsReference)
                             *
                             * sets the document id with the dsnaps.getId() method
                             * */
                            event_manage.setId(dsnaps.getId());

                            /*
                             * pass this object class inside the arraylist
                             * which is created for the recycler view
                             * */
                            event_ref.add(event_manage);
                        }
                        eventsAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(EventDashboard.this, "Data Missing", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(EventDashboard.this, "Failed to fetch Data Online", Toast.LENGTH_SHORT).show());

        add_eve.setOnClickListener(view -> {
            Intent intent = new Intent(EventDashboard.this, AddEvent.class);
            startActivity(intent);
            finish();
        });
    }

    /*
     * FILTER SEARCH FUNCTION IMPLEMENTATION
     * */
    private void filterList(String searched) {

        ArrayList<EventsReference> lists = new ArrayList<>();

        for (EventsReference art:
                event_ref) {
            if (art.getEventTitle().toLowerCase().contains(searched.toLowerCase())){
                lists.add(art);
            }
        }

        if (lists.isEmpty()){
            Toast.makeText(this, "Database empty", Toast.LENGTH_SHORT);
            eventsAdapter.setFilteredSearch(new ArrayList<>());
        }else{
            eventsAdapter.setFilteredSearch(lists);
        }

    }
}