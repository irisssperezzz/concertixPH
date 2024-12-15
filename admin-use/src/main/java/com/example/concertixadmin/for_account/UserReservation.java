package com.example.concertixadmin.for_account;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.concertixadmin.R;

public class UserReservation extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_reservation);

        Button reserve = findViewById(R.id.button_confirm_reservations);

        // confirm reservation of user
        reserve.setOnClickListener(v -> {
            reserve.setText("Reservation Confirmed");
            reserve.setEnabled(false);
            reserve.setBackgroundTintList(ColorStateList.valueOf(Color.GRAY));
        });
    }
}