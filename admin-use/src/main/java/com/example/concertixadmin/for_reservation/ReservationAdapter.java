package com.example.concertixadmin.for_reservation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.R;

import java.util.ArrayList;
import java.util.HashMap;

public class ReservationAdapter extends RecyclerView.Adapter<ReservationAdapter.MyViewHolder> {

    private Context context;
    private HashMap<String, ArrayList<ReservationsModel>> reservationsByTitle;
    private OnDeleteClickListener onDeleteClickListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(ReservationsModel reserved);
    }

    public ReservationAdapter(Context context, HashMap<String, ArrayList<ReservationsModel>> reservationsByTitle, OnDeleteClickListener listener) {
        this.context = context;
        this.reservationsByTitle = reservationsByTitle;
        this.onDeleteClickListener = listener;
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
            // Handle empty reservation list for this section
            return;
        }

        ReservationsModel current = reservations.get(0);

        int vipCount = 0, genCount = 0;
        int vipPrice = 0, genPrice = 0;
        boolean vipPriceFlag = false, genPriceFlag = false;
        int price;
        String fixedVipPrice = "";
        String fixedGenPrice = "";


        for (ReservationsModel reservation : reservations) {
            String section = reservation.getTicketEventSection();
            price = Integer.parseInt(reservation.getTicketPrice());

            // Store fixed prices for VIP and General sections
            if ("VIP".equals(section) && !vipPriceFlag) {
                fixedVipPrice = reservation.getTicketPrice();
                vipPriceFlag = true;
            }

            if ("General".equals(section) && !genPriceFlag) {
                fixedGenPrice = reservation.getTicketPrice();
                genPriceFlag = true;
            }

            // Calculate total price for each section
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

        // for delete function
        holder.delete.setOnClickListener(v -> {
            deleteReservation(position);
        });

    }

    public void deleteReservation(int position) {
        String title = (String) reservationsByTitle.keySet().toArray()[position];
        ArrayList<ReservationsModel> reservations = reservationsByTitle.get(title);

        if (reservations != null && !reservations.isEmpty()) {
            ReservationsModel reservationToDelete = reservations.get(0);
            reservations.remove(reservationToDelete);

            if (reservations.isEmpty()) {
                reservationsByTitle.remove(title);
            }
            notifyItemRemoved(position);
        }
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
        Button delete;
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
            delete = itemView.findViewById(R.id.button_delete_reservation);
        }
    }

}
