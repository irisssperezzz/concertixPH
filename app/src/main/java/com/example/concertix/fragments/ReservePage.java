package com.example.concertix.fragments;

import static android.content.ContentValues.TAG;

import static androidx.core.content.ContextCompat.getSystemService;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.concertix.R;
import com.example.concertix.models.EventsModel;
import com.example.concertix.models.ReservationsModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

public class ReservePage extends Fragment {

    private FirebaseFirestore db;
    private TextView tv_vip_count, tv_genad_count, tv_genad_price, tv_vip_price, gen_availability, vip_availability;
    private Button btn_vip_decrease, btn_vip_increase, btn_genad_decrease, btn_genad_increase, btn_submit;

    private String ticketEventId, ticketEventTitle, ticketEventArtist, ticketEventDate,
            ticketEventSection, ticketUserId, ticketVipPrice, ticketGenPrice;

    private int vipCount = 0, genCount = 0, eventGenMaxLim, eventVipMaxLim, eventGenCount, eventVipCount, genAvailability, vipAvailability;
    private String eventTitleFromIntent;
    // Price breakdown
    private int vipPriceBreakdown, genPriceBreakdown, totalPriceBreakdown;
    private TextView vip_PriceBreakdown, gen_PriceBreakdown, total_PriceBreakdown;

//    //Dialogue
//    //Confrimation Dialogue
//    Dialog confirmationDialogue;
//    TextView confirmationText;
//    Button confirmationButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.item_ticketpage, container, false);



        // Initialize views

        //main page
        tv_vip_count = view.findViewById(R.id.tv_vip_count);
        tv_genad_count = view.findViewById(R.id.tv_genad_count);
        tv_genad_price = view.findViewById(R.id.tv_genad_price);
        tv_vip_price = view.findViewById(R.id.tv_vip_price);
        btn_vip_decrease = view.findViewById(R.id.btn_vip_decrease);
        btn_vip_increase = view.findViewById(R.id.btn_vip_increase);
        btn_genad_decrease = view.findViewById(R.id.btn_genad_decrease);
        btn_genad_increase = view.findViewById(R.id.btn_genad_increase);
        btn_submit = view.findViewById(R.id.btn_submit);
        gen_availability = view.findViewById(R.id.gen_availability);
        vip_availability = view.findViewById(R.id.vip_availability);
        vip_PriceBreakdown = view.findViewById(R.id.vip_PriceBreakdown);
        gen_PriceBreakdown = view.findViewById(R.id.gen_PriceBreakdown);
        total_PriceBreakdown = view.findViewById(R.id.total_PriceBreakdown);

//        //Dialogue
//        confirmationDialogue = new Dialog(getContext());
//        confirmationDialogue.setContentView(R.layout.popup_confirmreservation);
//        confirmationDialogue.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);


        if (getArguments() != null) {
            eventTitleFromIntent = getArguments().getString("eventTitle");
            Log.d("TAG", "Received Event Title: " + eventTitleFromIntent);
        } else {
            Log.e("TAG", "No event title received in arguments!");
        }

        eventTitleFromIntent= Detailspage.getEventTitleFromIntent();

        db = FirebaseFirestore.getInstance();
        getEventDetails();

        // Set button click listeners
        btn_vip_decrease.setOnClickListener(v -> {
            if (vipCount > 0) {
                vipCount--;
                vipPriceBreakdown -= Integer.parseInt(ticketVipPrice);
                totalPriceBreakdown = vipPriceBreakdown + genPriceBreakdown;
            }
            vip_PriceBreakdown.setText(String.valueOf(vipPriceBreakdown));
            tv_vip_count.setText(String.valueOf(vipCount));
            total_PriceBreakdown.setText(String.valueOf(totalPriceBreakdown));
        });

        btn_vip_increase.setOnClickListener(v -> {
            if (vipCount < 4) {
                vipCount++;
                vipPriceBreakdown += Integer.parseInt(ticketVipPrice);
                vip_PriceBreakdown.setText(String.valueOf(vipPriceBreakdown));
                tv_vip_count.setText(String.valueOf(vipCount));
                totalPriceBreakdown = vipPriceBreakdown + genPriceBreakdown;
                total_PriceBreakdown.setText(String.valueOf(totalPriceBreakdown));
            }else {
                Toast.makeText(getContext(), "You are only allowed to reserve 4 tickets per section.", Toast.LENGTH_SHORT).show();
            }
        });

        btn_genad_decrease.setOnClickListener(v -> {
            if (genCount > 0){
                genCount--;
                genPriceBreakdown -= Integer.parseInt(ticketGenPrice);
                totalPriceBreakdown = vipPriceBreakdown + genPriceBreakdown;
                gen_PriceBreakdown.setText(String.valueOf(genPriceBreakdown));
                total_PriceBreakdown.setText(String.valueOf(totalPriceBreakdown));
            }
            tv_genad_count.setText(String.valueOf(genCount));
        });

        btn_genad_increase.setOnClickListener(v -> {
            if (genCount < 4) {
                genCount++;
                genPriceBreakdown += Integer.parseInt(ticketGenPrice);
                totalPriceBreakdown = vipPriceBreakdown + genPriceBreakdown;
                gen_PriceBreakdown.setText(String.valueOf(genPriceBreakdown));
                total_PriceBreakdown.setText(String.valueOf(totalPriceBreakdown));
                tv_genad_count.setText(String.valueOf(genCount));
            }else{
                Toast.makeText(getContext(), "You are only allowed to reserve 4 tickets per section.", Toast.LENGTH_SHORT).show();
            }
        });

        btn_submit.setOnClickListener(v -> {
          showConfirmationDialog();
        });

        // Retrieve eventTitle from Intent or provide a default value
//        if (getArguments() != null && getArguments().containsKey("eventTitle")) {
//            eventTitleFromIntent = getArguments().getString("eventTitle");
//        } else {
//            // Provide a default title for testing or fallback
//            eventTitleFromIntent = "Default Event Title";
//        }



        return view;
    }

    public void confirmReservation() {
        // Parse input values
        int genQuantity = genCount;
        int vipQuantity = vipCount;

        // Save General Admission tickets
        for (int i = 0; i < genQuantity; i++) {
            saveReservation(ticketGenPrice, "General");
        }

        // Save VIP tickets
        for (int i = 0; i < vipQuantity; i++) {
            saveReservation(ticketVipPrice, "VIP");
        }

        Toast.makeText(getContext(), "Reservations confirmed!", Toast.LENGTH_SHORT).show();
    }


    private void showConfirmationDialog() {
        // Inflate the custom layout
        View dialogView = getLayoutInflater().inflate(R.layout.popup_confirmreservation, null);

        // Initialize the dialog builder
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setView(dialogView);

        // Create the dialog
        AlertDialog dialog = builder.create();

        // Set up button click actions
        Button btnConfirm = dialogView.findViewById(R.id.btn_confirm);
        Button btnCancel = dialogView.findViewById(R.id.btn_cancel);
        TextView reservationList_EventTitle = dialogView.findViewById(R.id.reservationList_EventTitle);
        TextView reservationList_EventDate = dialogView.findViewById(R.id.reservationList_EventDate);
        TextView reservationList_VipCount = dialogView.findViewById(R.id.reservationList_VipCount);
        TextView reservationList_VipPrice = dialogView.findViewById(R.id.reservationList_VipPrice);
        TextView reservationList_GenCount = dialogView.findViewById(R.id.reservationList_GenCount);
        TextView reservationList_GeneralPrice = dialogView.findViewById(R.id.reservationList_GeneralPrice);
        TextView reservationList_TotalPrice = dialogView.findViewById(R.id.reservationList_TotalPrice);

        reservationList_EventTitle.setText(ticketEventTitle);
        reservationList_EventDate.setText(ticketEventDate);
        reservationList_VipCount.setText(vipCount + " x VIP " + ticketVipPrice);
        reservationList_VipPrice.setText(ticketVipPrice);
        reservationList_GenCount.setText(genCount + " x GenAd " + ticketGenPrice);
        reservationList_GeneralPrice.setText(String.valueOf(genPriceBreakdown));
        reservationList_VipPrice.setText(String.valueOf(vipPriceBreakdown));
        reservationList_TotalPrice.setText(String.valueOf(totalPriceBreakdown));


        // Handle button actions
        btnConfirm.setOnClickListener(v -> {
            // Perform the confirm action here
            confirmReservation();
            Toast.makeText(getContext(), "Reservation Confirmed", Toast.LENGTH_SHORT).show();
            dialog.dismiss();  // Close the dialog
        });

        btnCancel.setOnClickListener(v -> {
            // Perform the cancel action here
            Toast.makeText(getContext(), "Reservation Canceled", Toast.LENGTH_SHORT).show();
            dialog.dismiss();  // Close the dialog
        });

        // Show the dialog
        dialog.show();
    }

    private void getEventDetails() {

        if (eventTitleFromIntent == null || eventTitleFromIntent.isEmpty()) {
            Log.d(TAG, "No event title provided to fetch event details.");
            return;
        }

        db.collection("events")
                .whereEqualTo("eventTitle", eventTitleFromIntent)  // Use the eventTitle or other unique identifier
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        QuerySnapshot querySnapshot = task.getResult();
                        if (!querySnapshot.isEmpty()) {
                            QueryDocumentSnapshot document = (QueryDocumentSnapshot) querySnapshot.getDocuments().get(0);
                            ticketEventId = document.getId();
                            ticketEventTitle = document.getString("eventTitle");
                            ticketEventArtist = document.getString("eventArtist");
                            ticketEventDate = document.getString("eventDate");
                            ticketVipPrice = document.getString("eventVipPrice");
                            ticketGenPrice = document.getString("eventGenPrice");
                            eventGenMaxLim = document.getLong("eventGenMaxLim").intValue();
                            eventVipMaxLim = document.getLong("eventVipMaxLim").intValue();
                            eventGenCount = document.getLong("eventGenCount").intValue();
                            eventVipCount = document.getLong("eventVipCount").intValue();
                            genAvailability = (eventGenMaxLim - eventGenCount);
                            vipAvailability =(eventVipMaxLim - eventVipCount);

                            vip_availability.setText("Availability: " + vipAvailability);
                            gen_availability.setText( "Availability: " + genAvailability);
                            tv_vip_price.setText(ticketVipPrice);
                            tv_genad_price.setText(ticketGenPrice);



                        } else {
                            Log.d(TAG, "No event found with the title: " + eventTitleFromIntent);
                        }
                    } else {
                        Log.d(TAG, "Error fetching event details: ", task.getException());
                    }
                });
    }

//    public void updateEventsDatabase() {
//
//        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
//        if (currentUser == null) {
//            Toast.makeText(getContext(), "User not logged in! Please log in to continue.", Toast.LENGTH_SHORT).show();
//            Log.d(TAG, "No user logged in.");
//            return;
//        }
//
//        eventGenCount = eventGenCount + genCount;
//        eventVipCount = eventVipCount + vipCount;
//
//        EventsModel eventsUpdated = new EventsModel(ticketEventTitle, ticketEventDate,
//                ticketEventArtist, ticketEventId, eventGenCount, eventVipCount);
//
//        db.collection("events")
//                .add(eventsUpdated)
//                .addOnSuccessListener(documentReference -> Log.d(TAG, "Reservation added with ID: " + documentReference.getId()))
//                .addOnFailureListener(e -> Log.d(TAG, "Error adding reservation", e));
//
//
//    }


    public void updateEventsDatabase() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            Toast.makeText(getContext(), "User not logged in! Please log in to continue.", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "No user logged in.");
            return;
        }

        // Get the current event document
        db.collection("events")
                .whereEqualTo("eventTitle", eventTitleFromIntent)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        QuerySnapshot querySnapshot = task.getResult();
                        if (!querySnapshot.isEmpty()) {
                            DocumentSnapshot document = querySnapshot.getDocuments().get(0);

                            // Get the current counts
                            int currentGenCount = document.getLong("eventGenCount").intValue();
                            int currentVipCount = document.getLong("eventVipCount").intValue();

                            // Update the counts
                            int updatedGenCount = currentGenCount + genCount;
                            int updatedVipCount = currentVipCount + vipCount;

                            // Update the document in the database
                            document.getReference().update(
                                    "eventGenCount", updatedGenCount,
                                    "eventVipCount", updatedVipCount
                            ).addOnSuccessListener(aVoid -> {
                                // Update successful
                                Log.d(TAG, "Event counts updated successfully");
                            }).addOnFailureListener(e -> {
                                // Handle update failure
                                Log.d(TAG, "Error updating event counts", e);
                            });
                        } else {
                            Log.d(TAG, "No event found with the title: " + eventTitleFromIntent);
                        }
                    } else {
                        Log.d(TAG, "Error fetching event details: ", task.getException());
                    }
                });

        getEventDetails();
    }


    private void saveReservation(String price, String section) {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            Toast.makeText(getContext(), "User not logged in! Please log in to continue.", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "No user logged in.");
            return;
        }

        if (vipAvailability <= 0 || genAvailability <= 0) {
            Toast.makeText(getContext(), "Out of Tickets!!!", Toast.LENGTH_SHORT).show();
        } else if (vipCount > 4 || genCount > 4) {
            Toast.makeText(getContext(), "You are only allowed to reserve 4 tickets per section.", Toast.LENGTH_SHORT).show();
        }else {
            ticketUserId = currentUser.getUid(); // Safe to access UID here
            ReservationsModel reservation = new ReservationsModel(
                    ticketEventId, ticketEventTitle, ticketEventArtist, ticketEventDate,
                    section, ticketUserId, price
            );

            db.collection("reservations")
                    .add(reservation)
                    .addOnSuccessListener(documentReference -> Log.d(TAG, "Reservation added with ID: " + documentReference.getId()))
                    .addOnFailureListener(e -> Log.d(TAG, "Error adding reservation", e));
        }

        updateEventsDatabase();

        getEventDetails();

        }


}
