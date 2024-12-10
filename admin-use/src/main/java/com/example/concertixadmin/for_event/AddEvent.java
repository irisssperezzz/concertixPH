package com.example.concertixadmin.for_event;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.concertixadmin.MainDashboard;
import com.example.concertixadmin.R;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class AddEvent extends AppCompatActivity {

    private Button add_event;
    private EditText edt_title, edt_artist, edt_img, edt_date, edt_reserve_date, edt_event_time, edt_description;
    private String title, artist, img, date, reserve_date, time, description;

    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_event);

        // INSTANCE FIREBASE FIRESTORE
        db = FirebaseFirestore.getInstance();


        // INITIALIZATION
        edt_title = findViewById(R.id.edit_title);
        edt_artist = findViewById(R.id.edit_artist);
        edt_img = findViewById(R.id.edit_img);
        edt_date = findViewById(R.id.edit_date);
        edt_reserve_date = findViewById(R.id.edit_reserve_date);
        edt_event_time = findViewById(R.id.edit_event_time);
        edt_description = findViewById(R.id.edit_description);

        add_event = findViewById(R.id.save_update_button);

        add_event.setOnClickListener(v -> {
            title = edt_title.getText().toString();
            artist = edt_artist.getText().toString();
            img = edt_img.getText().toString();
            date = edt_date.getText().toString();
            reserve_date = edt_reserve_date.getText().toString();
            time = edt_event_time.getText().toString();
            description = edt_description.getText().toString();

            if (TextUtils.isEmpty(title) || TextUtils.isEmpty(artist) || TextUtils.isEmpty(img) || TextUtils.isEmpty(date) || TextUtils.isEmpty(reserve_date) || TextUtils.isEmpty(time) || TextUtils.isEmpty(description)) {
                edt_title.setError("Required");
                edt_artist.setError("Required");
                edt_img.setError("Required");
                edt_date.setError("Required");
                edt_reserve_date.setError("Required");
                edt_event_time.setError("Required");
                edt_description.setError("Required");
            } else {
                addEvent(title, artist, img, date, reserve_date, time, description);
            }
        });

    }

    private void addEvent(String title, String artist, String img, String date, String reserveDate, String time, String description) {

        CollectionReference events_add = db.collection("events");

        EventsReference event = new EventsReference(title, artist, img, date, reserveDate, time, description);

        events_add.add(event).addOnSuccessListener(documentReference -> {
            Toast.makeText(AddEvent.this, "Event Added", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(AddEvent.this, MainDashboard.class);
            startActivity(intent);
            finish();
        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Fails to add an event", Toast.LENGTH_SHORT).show();
        });
    }
}
