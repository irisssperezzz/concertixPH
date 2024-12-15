package com.example.concertixadmin.for_reservation;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;

public class UserReservation extends AppCompatActivity {

    private static final String TAG = "ReservationsPage";

    private ArrayList<ReservationsModel> reservationModel = new ArrayList<>();
    private ArrayList<ReservationsModel> userReservations = new ArrayList<>();
    private ReservationAdapter reservationAdapter;

    private FirebaseFirestore db;
    private HashMap<String, ArrayList<ReservationsModel>> filteredReservations;

    private Button confirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_reservation); // Set your activity's layout

        db = FirebaseFirestore.getInstance();
        filteredReservations = new HashMap<>();

        // Initialize RecyclerView
        RecyclerView recyclerView = findViewById(R.id.reservations_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this)); // Use 'this' for context

        reservationAdapter = new ReservationAdapter(this, filteredReservations); // Use 'this' for context
        recyclerView.setAdapter(reservationAdapter);

        fetchEventsFromFirestore(); // Fetch data from Firestore

        confirm = findViewById(R.id.button_confirm_reservations);

        confirm.setOnClickListener((View.OnClickListener) v -> {
            confirm.setEnabled(false);
            confirm.setText("Reservation Confirmed");
            confirm.setBackgroundTintList(ColorStateList.valueOf(Color.GRAY));
        });
    }

    private void fetchEventsFromFirestore() {
        db.collection("reservations")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            reservationModel.clear();
                            userReservations.clear();

                            FirebaseAuth mAuth = FirebaseAuth.getInstance();
                            FirebaseUser currentUser = mAuth.getCurrentUser();

                            if (currentUser != null) {
                                String currentUserId = currentUser.getUid(); // Retrieve the UID of the current user

                                // Process each reservation document
                                for (QueryDocumentSnapshot document : task.getResult()) {
                                    ReservationsModel reservation = document.toObject(ReservationsModel.class);

                                    // Check if the reservation belongs to the current user
                                    if (reservation.getTicketUserId() != null && reservation.getTicketUserId().equals(currentUserId)) {
                                        userReservations.add(reservation);
                                    }

                                    reservationModel.add(reservation); // Add to the list of all reservations
                                }

                                // Group all reservations by event title
                                groupReservationsByEventTitle(userReservations);

                                // Notify the adapter to refresh data
                                reservationAdapter.notifyDataSetChanged();
                                Log.d(TAG, "User Reservations: " + userReservations.size());
                            } else {
                                Log.w(TAG, "No current user signed in.");
                            }
                        } else {
                            Log.w(TAG, "Error getting documents.", task.getException());
                        }
                    }
                });
    }

    private void groupReservationsByEventTitle(ArrayList<ReservationsModel> reservations) {
        for (ReservationsModel reservation : reservations) {
            String eventTitle = reservation.getTicketEventTitle();

            if (!filteredReservations.containsKey(eventTitle)) {
                filteredReservations.put(eventTitle, new ArrayList<>());
            }

            filteredReservations.get(eventTitle).add(reservation);
        }

        Log.d(TAG, "Grouped Reservations: " + filteredReservations.size());
    }
}
