package com.example.concertix.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.concertix.R;

public class Confirmationpage extends Fragment {

    private Button checkReservations;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_confirmationpage, container, false);

        checkReservations = view.findViewById(R.id.confirmation_message);

        // Set a click listener on the confirmation message (the clickable "here" text)
        checkReservations.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // When clicked, navigate to the ReservationsPageActivity
                Intent intent = new Intent(getActivity(), Reservationspage.class);
                startActivity(intent);
            }
        });

        return view;
    }
}