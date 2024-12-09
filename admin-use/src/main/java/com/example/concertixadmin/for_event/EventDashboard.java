package com.example.concertixadmin.for_event;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.R;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class EventDashboard extends AppCompatActivity {

    private ArrayList<EventsReference> event_ref;
    private EventsAdapter eventsAdapter;
    private SearchView searchbar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.event_dashboard);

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
                            EventsReference user_acc = dsnaps.toObject(EventsReference.class);

                            /*
                             * pass the document id inside the modal class (UserReference)
                             * or known as a reference class
                             *
                             * sets the document id with the dsnaps.getId() method
                             * */
                            user_acc.setId(dsnaps.getId());

                            /*
                             * pass this object class inside the arraylist
                             * which is created for the recycler view
                             * */
                            event_ref.add(user_acc);
                        }
                        eventsAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(EventDashboard.this, "Data Missing", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(EventDashboard.this, "Failed to fetch Data Online", Toast.LENGTH_SHORT).show());
    }

    /*
     * FILTER SEARCH FUNCTION IMPLEMENTATION
     * */
    private void filterList(String searched) {

        ArrayList<EventsReference> lists = new ArrayList<>();

        for (EventsReference account:
                event_ref) {
            if (account.getEventTitle().toLowerCase().contains(searched.toLowerCase())){
                lists.add(account);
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