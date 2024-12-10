package com.example.concertix.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertix.R;
import com.example.concertix.models.ReservationsModel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ReservationAdapter extends RecyclerView.Adapter<ReservationAdapter.MyViewHolder> {

    private Context context;
    private HashMap<String, ArrayList<ReservationsModel>> reservationsByTitle;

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
        ArrayList<ReservationsModel> reservations;
        ArrayList<ArrayList<ReservationsModel>> listOfGroupedReservations = new ArrayList<>();

        for (ArrayList<ReservationsModel> r : reservationsByTitle.values()){
            listOfGroupedReservations.add(r);
        }

        reservations = listOfGroupedReservations.get(position);

        int vipCount = 0, genCount = 0;
        double vipPrice = 0, genPrice = 0;

        boolean vipPriceFlag = false;
        boolean genPriceFlag = false;

        String fixedVipPrice = "";
        String fixedGenPrice = "";

        for (ReservationsModel reservation : reservations) {
            String section = reservation.getTicketEventSection();
            double price = Double.parseDouble(reservation.getTicketPrice());

            //gets te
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

        double totalPrice = vipPrice + genPrice;

        String stringVipPrice = String.valueOf(vipPrice);
        String stringStringGenPrice = String.valueOf(genPrice);
        String stringTotalPrice= String.valueOf(totalPrice);


        holder.reservationTitle.setText(reservations.get(0).getTicketEventTitle());
        holder.reservationDate.setText(reservations.get(0).getTicketEventDate());
        holder.reservationVipPrice.setText(stringVipPrice);
        holder.reservationGenPrice.setText(stringStringGenPrice);
        holder.reservationTotalPrice.setText(stringTotalPrice);
        holder.reservationGenCount.setText(genCount + " x " + fixedGenPrice);
        holder.reservationVipCount.setText(vipCount + " x " +  fixedVipPrice);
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
