package com.example.concertix.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertix.R;
import com.example.concertix.adapters.ReservationAdapter;
import com.example.concertix.models.ReservationsModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.HashMap;

public class Reservationspage extends Fragment {

    private static final String TAG = "Reservationspage";

    private ArrayList<ReservationsModel> reservationModel = new ArrayList<>();
    private ArrayList<ReservationsModel> userReservations = new ArrayList<>();
    private ReservationAdapter reservationAdapter;

    private FirebaseFirestore db;
    private HashMap<String, ArrayList<ReservationsModel>> filteredReservations;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_reservationspage, container, false);

        db = FirebaseFirestore.getInstance();
        filteredReservations = new HashMap<>();

        fetchEventsFromFirestore(); // Fetch data from Firestore

        RecyclerView recyclerView = view.findViewById(R.id.reservations_recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        reservationAdapter = new ReservationAdapter(getContext(), filteredReservations);
        recyclerView.setAdapter(reservationAdapter);

        return view;
    }

    public Reservationspage() {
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
