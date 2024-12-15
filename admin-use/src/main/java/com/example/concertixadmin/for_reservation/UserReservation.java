package com.example.concertixadmin.for_reservation;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.R;
import com.example.concertixadmin.for_account.AccountDashboard;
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

    private Button confirm, delete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_reservation); // Set your activity's layout

        db = FirebaseFirestore.getInstance();
        filteredReservations = new HashMap<>();

        // Initialize RecyclerView
        RecyclerView recyclerView = findViewById(R.id.reservations_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this)); // Use 'this' for context

        reservationAdapter = new ReservationAdapter(this, filteredReservations, this::deleteReservation);
        ; // Use 'this' for context
        recyclerView.setAdapter(reservationAdapter);

        String userId = getIntent()
                .getStringExtra("userId"); // Retrieve the user ID from the intent
        if (userId != null) {
            fetchEventsFromFirestore(userId); // Fetch data from Firestore
        }

        confirm = findViewById(R.id.button_confirm_reservations);

        confirm.setOnClickListener((View.OnClickListener) v -> {
            confirm.setEnabled(false);
            confirm.setText("Reservation Confirmed");
            confirm.setBackgroundTintList(ColorStateList.valueOf(Color.GRAY));
            Intent intent = new Intent(UserReservation.this, AccountDashboard.class);
            startActivity(intent);
            finish();
        });
    }

    private void deleteReservation(ReservationsModel reservationsModel) {
        String reservationId = reservationsModel.getTicketEventId(); // Assuming you have an ID for each reservation

        if (reservationId == null || reservationId.isEmpty()) {
            Toast.makeText(this, "Invalid Reservation ID", Toast.LENGTH_SHORT).show();
            return; // Exit if ID is invalid
        }

        db.collection("reservations").document(reservationId).delete()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(UserReservation.this, "Reservation deleted successfully.", Toast.LENGTH_SHORT).show();
                        fetchEventsFromFirestore(getIntent().getStringExtra("userId")); // Refresh reservations after deletion
                    } else {
                        Toast.makeText(UserReservation.this, "Failed to delete reservation.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void fetchEventsFromFirestore(String userId) {
        if (userId == null || userId.isEmpty()) {
            Log.w(TAG, "Invalid user ID: " + userId);
            Toast.makeText(this, "Invalid user ID", Toast.LENGTH_SHORT).show();
            return;
        }

        // Query Firestore for reservations belonging to the current user
        db.collection("reservations")
                .whereEqualTo("ticketUserId", userId) // Filter by user ID
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        reservationModel.clear();
                        userReservations.clear();
                        filteredReservations.clear(); // Clear previous filtered reservations

                        for (QueryDocumentSnapshot document : task.getResult()) {
                            ReservationsModel reservation = document.toObject(ReservationsModel.class);
                            userReservations.add(reservation); // Add only user-specific reservations
                        }

                        // Group all reservations by event title
                        groupReservationsByEventTitle(userReservations);

                        // Notify the adapter to refresh data
                        reservationAdapter.notifyDataSetChanged();
                        Log.d(TAG, "User Reservations: " + userReservations.size());
                    } else {
                        Log.w(TAG, "Error getting documents.", task.getException());
                        Toast.makeText(this, "Failed to load reservations.", Toast.LENGTH_SHORT).show();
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
