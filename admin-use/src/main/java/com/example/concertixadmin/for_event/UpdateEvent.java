package com.example.concertixadmin.for_event;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.concertixadmin.MainDashboard;
import com.example.concertixadmin.R;
import com.google.firebase.firestore.FirebaseFirestore;

public class UpdateEvent extends AppCompatActivity {
    private EditText titleEdit, imageEdit, editDate, edt_reserve_date, editTime, descriptionEdit, artistEdit, editlimitGenEdit, editlimitVipEdit;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_event);

        //Retrieve the event reference passed from the previous activity
        EventsReference eventsReference = (EventsReference) getIntent().getSerializableExtra("events");

        if (eventsReference == null || eventsReference.getId() == null) {
            Toast.makeText(this, "Event data is missing!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        titleEdit = findViewById(R.id.update_title);
        artistEdit = findViewById(R.id.update_artist);
        imageEdit = findViewById(R.id.update_img);
        editDate = findViewById(R.id.update_date);
        edt_reserve_date = findViewById(R.id.update_date_reserve);
        editTime = findViewById(R.id.update_time);
        descriptionEdit = findViewById(R.id.update_description);
        editlimitGenEdit = findViewById(R.id.update_limit_gen);
        editlimitVipEdit = findViewById(R.id.update_limit_vip);

        titleEdit.setText(eventsReference.getEventTitle());
        artistEdit.setText(eventsReference.getEventArtist());
        imageEdit.setText(eventsReference.getEventImg());
        editDate.setText(eventsReference.getEventDate());
        edt_reserve_date.setText(eventsReference.getEventReserveDate());
        editTime.setText(eventsReference.getEventTime());
        descriptionEdit.setText(eventsReference.getEventDescription());
        editlimitGenEdit.setText(String.valueOf(eventsReference.getEventGenMaxLim()));
        editlimitVipEdit.setText(String.valueOf(eventsReference.getEventVipMaxLim()));


        Button updateEventbtn = findViewById(R.id.save_update_button);
        updateEventbtn.setOnClickListener(v -> {
            String title = titleEdit.getText().toString();
            String artist = artistEdit.getText().toString();
            String img = imageEdit.getText().toString();
            String date = editDate.getText().toString();
            String reserve_date = edt_reserve_date.getText().toString();
            String time = editTime.getText().toString();
            String description = descriptionEdit.getText().toString();
            String gen = editlimitGenEdit.getText().toString();
            String vip = editlimitVipEdit.getText().toString();

            if (TextUtils.isEmpty(title) || TextUtils.isEmpty(img) || TextUtils.isEmpty(date) ||
                    TextUtils.isEmpty(reserve_date) || TextUtils.isEmpty(time) || TextUtils.isEmpty(artist) ||
                    TextUtils.isEmpty(description) || TextUtils.isEmpty(gen) || TextUtils.isEmpty(vip)) {
                Toast.makeText(this, "All fields must be filled.", Toast.LENGTH_SHORT).show();
                return;
            }

            //Update fields in eventsReference
            eventsReference.setEventTitle(title);
            eventsReference.setEventArtist(artist);
            eventsReference.setEventImg(img);
            eventsReference.setEventDate(date);
            eventsReference.setEventReserveDate(reserve_date);
            eventsReference.setEventTime(time);
            eventsReference.setEventDescription(description);
            eventsReference.setEventGenMaxLim(Integer.parseInt(gen));
            eventsReference.setEventVipMaxLim(Integer.parseInt(vip));

            updateEventDetails(eventsReference);
        });
    }

    private void updateEventDetails(EventsReference eventsReference) {
        if (eventsReference.getId() == null || eventsReference.getId().isEmpty()) {
            Toast.makeText(this, "Invalid event ID. Cannot update event.", Toast.LENGTH_SHORT).show();
            return;
        }

        //use constructor for updateEvent (with the ID)
        EventsReference updatedEvent = new EventsReference(
                eventsReference.getId(),
                eventsReference.getEventTitle(),
                eventsReference.getEventArtist(),
                eventsReference.getEventImg(),
                eventsReference.getEventDate(),
                eventsReference.getEventReserveDate(),
                eventsReference.getEventTime(),
                eventsReference.getEventDescription(),
                eventsReference.getEventGenMaxLim(),
                eventsReference.getEventVipMaxLim()
        );

        db.collection("events").document(updatedEvent.getId())
                .set(updatedEvent)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Event updated successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, MainDashboard.class));
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to update event: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
