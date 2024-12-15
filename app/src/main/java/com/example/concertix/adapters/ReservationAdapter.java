package com.example.concertix.adapters;

import static android.content.ContentValues.TAG;

import android.app.AlertDialog;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertix.R;
import com.example.concertix.activities.MainActivity;
import com.example.concertix.fragments.Reservationspage;
import com.example.concertix.fragments.ReservePage;
import com.example.concertix.models.ReservationsModel;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.google.firebase.Firebase;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

public class ReservationAdapter extends RecyclerView.Adapter<ReservationAdapter.MyViewHolder> {

    private Context context;
    private HashMap<String, ArrayList<ReservationsModel>> reservationsByTitle;

    // count
    int vipCount;
    int genCount;

    FirebaseFirestore firestore = FirebaseFirestore.getInstance();

    public ReservationAdapter(Context context, HashMap<String, ArrayList<ReservationsModel>> reservationsByTitle) {
        this.context = context;
        this.reservationsByTitle = reservationsByTitle;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_reservation, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ArrayList<ReservationsModel> reservations = new ArrayList<>(reservationsByTitle.values()).get(position);

        if (reservations.isEmpty()) {
            return; // Skip empty reservations
        }

        vipCount = 0;
        genCount = 0;
        int vipPrice = 0, genPrice = 0;
        boolean vipPriceFlag = false, genPriceFlag = false;
        int price;
        String fixedVipPrice = "";
        String fixedGenPrice = "";

        for (ReservationsModel reservation : reservations) {
            String section = reservation.getTicketEventSection();
            price = Integer.parseInt(reservation.getTicketPrice());

            if ("VIP".equals(section) && !vipPriceFlag) {
                fixedVipPrice = reservation.getTicketPrice();
                vipPriceFlag = true;
            }

            if ("General".equals(section) && !genPriceFlag) {
                fixedGenPrice = reservation.getTicketPrice();
                genPriceFlag = true;
            }

            if ("VIP".equals(section)) {
                vipCount++;
                vipPrice += price;
            } else {
                genCount++;
                genPrice += price;
            }
        }

        String vipPriceString = String.valueOf(vipPrice);
        String genPriceString = String.valueOf(genPrice);
        String totalPriceString = String.valueOf(vipPrice + genPrice);
        String breakdownVip = vipCount + " x " + fixedVipPrice;
        String breakdownGen = genCount + " x " + fixedGenPrice;

        // Set data in the ViewHolder
        holder.reservationTitle.setText(reservations.get(0).getTicketEventTitle());
        holder.reservationDate.setText(reservations.get(0).getTicketEventDate());
        holder.reservationVipPrice.setText(vipPriceString);
        holder.reservationGenPrice.setText(genPriceString);
        holder.reservationTotalPrice.setText(totalPriceString);
        holder.reservationGenCount.setText(breakdownGen);
        holder.reservationVipCount.setText(breakdownVip);

        // Handle item clicks to show the BottomSheetDialog
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBottomSheet(reservations.get(0), vipPriceString, genPriceString, totalPriceString,breakdownGen, breakdownVip); // Pass the first reservation for the title and details
            }
        });
    }

    private void showBottomSheet(ReservationsModel reservation, String vipPriceString,
                                 String genPriceString, String totalPriceString,
                                 String breakdownGen, String breakdownVip) {
        // Create and show the BottomSheetDialog
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.bottomsheet_cancelreservation, null);
        bottomSheetDialog.setContentView(bottomSheetView);

        // Set reservation details in the BottomSheetDialog
        MaterialTextView eventTitle = bottomSheetView.findViewById(R.id.reservationList_EventTitle);
        eventTitle.setText(reservation.getTicketEventTitle());

        MaterialButton cancelButton = bottomSheetView.findViewById(R.id.btn_cancel);
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle the cancel button click (e.g., dismiss dialog or perform cancellation logic)
                bottomSheetDialog.dismiss();
                showConfirmationDialogue(reservation, vipPriceString, genPriceString, totalPriceString,breakdownGen, breakdownVip);
            }
        });

        bottomSheetDialog.show();
    }

    private void showConfirmationDialogue(ReservationsModel reservation, String vipPriceString,
                                         String genPriceString, String totalPriceString,
                                          String breakdownGen, String breakdownVip) {
        // Inflate the custom layout
        View confirmationDialogue = LayoutInflater.from(context).inflate(R.layout.dialogue_confirmation, null);

        // Initialize the dialog builder
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setView(confirmationDialogue);

        // Create the dialog
        AlertDialog dialog = builder.create();

        // Set up button click actions
        Button btnConfirm = confirmationDialogue.findViewById(R.id.btn_confirm);
        Button btnCancel = confirmationDialogue.findViewById(R.id.btn_cancel);
        TextView reservationList_EventTitle = confirmationDialogue.findViewById(R.id.reservationList_EventTitle);
        TextView reservationList_EventDate = confirmationDialogue.findViewById(R.id.reservationList_EventDate);
        TextView reservationList_VipCount = confirmationDialogue.findViewById(R.id.reservationList_VipCount);
        TextView reservationList_VipPrice = confirmationDialogue.findViewById(R.id.reservationList_VipPrice);
        TextView reservationList_GenCount = confirmationDialogue.findViewById(R.id.reservationList_GenCount);
        TextView reservationList_GeneralPrice = confirmationDialogue.findViewById(R.id.reservationList_GeneralPrice);
        TextView reservationList_TotalPrice = confirmationDialogue.findViewById(R.id.reservationList_TotalPrice);
        TextView title = confirmationDialogue.findViewById(R.id.title);

        btnConfirm.setText("confirim cancellaton");
        title.setText("CONFIRM CANCELLATION");


        // Populate data into the dialog
        reservationList_EventTitle.setText(reservation.getTicketEventTitle());
        reservationList_EventDate.setText(reservation.getTicketEventDate());
        reservationList_VipCount.setText(breakdownVip);
        reservationList_VipPrice.setText(vipPriceString);
        reservationList_GenCount.setText(breakdownGen);
        reservationList_GeneralPrice.setText(genPriceString);
        reservationList_TotalPrice.setText(totalPriceString);

        // Handle button actions
        btnConfirm.setOnClickListener(v -> {
            removeReservation(reservation);
            updateQuantity(reservation.getTicketEventTitle());
            // Perform the confirm action here
            dialog.dismiss(); // Close the dialog
        });

        btnCancel.setOnClickListener(v -> {
            // Perform the cancel action here
            Toast.makeText(context, "Canceled", Toast.LENGTH_SHORT).show();
            dialog.dismiss(); // Close the dialog
        });

        // Show the dialog
        dialog.show();
    }
    public void removeReservation(ReservationsModel reservation) {

        // Extract the title and user ID from the reservation
        String titleToRemove = reservation.getTicketEventTitle();
        String userIdToRemove = reservation.getTicketUserId();

        // Query Firestore to find the matching reservation
        firestore.collection("reservations")
                .whereEqualTo("ticketEventTitle", titleToRemove)
                .whereEqualTo("ticketUserId", userIdToRemove)
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    if (!querySnapshot.isEmpty()) {
                        // Loop through the matching documents and delete each one
                        for (var document : querySnapshot.getDocuments()) {
                            firestore.collection("reservations").document(document.getId())
                                    .delete()
                                    .addOnSuccessListener(aVoid ->
                                            Toast.makeText(context, "Reservation removed successfully", Toast.LENGTH_SHORT).show()
                                    )
                                    .addOnFailureListener(e ->
                                            Toast.makeText(context, "Failed to remove reservation", Toast.LENGTH_SHORT).show()
                                    );
                        }
                    } else {
                        Toast.makeText(context, "No matching reservation found", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(context, "Failed to query reservations: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
        refreshFragment();
    }


    // refreshes page to reflect changes
    private void refreshFragment() {
        FragmentManager fragmentManager = new FragmentManager() {
        };
        Fragment currentFragment = fragmentManager.findFragmentById(R.id.container);
        if (currentFragment != null) {
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.detach(currentFragment);
            fragmentTransaction.attach(currentFragment);
            fragmentTransaction.commit();
        }
    }

    public void updateQuantity(String event_Title){

        // Get the current event document
        firestore.collection("events")
                .whereEqualTo("eventTitle", event_Title)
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
                            int updatedGenCount = currentGenCount - genCount;
                            int updatedVipCount = currentVipCount - vipCount;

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
                            Log.d(TAG, "No event found with the title: " + event_Title);
                        }
                    } else {
                        Log.d(TAG, "Error fetching event details: ", task.getException());
                    }
                });

    }


    @Override
    public int getItemCount() {
        return reservationsByTitle.size();
    }

    public void updateReservations(HashMap<String, ArrayList<ReservationsModel>> newReservationsByTitle) {
        this.reservationsByTitle = newReservationsByTitle;
        notifyDataSetChanged();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView reservationTitle, reservationDate, reservationVipPrice, reservationGenPrice,
                reservationTotalPrice, reservationGenCount, reservationVipCount;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            reservationTitle = itemView.findViewById(R.id.reservationList_EventTitle);
            reservationDate = itemView.findViewById(R.id.reservationList_EventDate);
            reservationVipPrice = itemView.findViewById(R.id.reservationList_VipPrice);
            reservationGenPrice = itemView.findViewById(R.id.reservationList_GeneralPrice);
            reservationTotalPrice = itemView.findViewById(R.id.reservationList_TotalPrice);
            reservationGenCount = itemView.findViewById(R.id.reservationList_GenCount);
            reservationVipCount = itemView.findViewById(R.id.reservationList_VipCount);
        }
    }
}

