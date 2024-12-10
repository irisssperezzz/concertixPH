package com.example.concertixadmin.for_event;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.MainDashboard;
import com.example.concertixadmin.R;
import com.example.concertixadmin.for_account.UserReference;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;

public class UpdateEvent extends AppCompatActivity {

    private EditText titleEdit, imageEdit, editDate, edt_reserve_date, editTime, descriptionEdit, artistEdit;
    private String title, artist, img, date, reserve_date, time, description;
    FirebaseFirestore db = FirebaseFirestore.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_event);

        EventsReference eventsReference = getIntent().getSerializableExtra("events", EventsReference.class);

        //initialize editText
        titleEdit = findViewById(R.id.update_title);
        artistEdit = findViewById(R.id.update_artist);
        imageEdit = findViewById(R.id.update_img);
        editDate = findViewById(R.id.update_date);
        edt_reserve_date = findViewById(R.id.update_date_reserve);
        editTime = findViewById(R.id.update_time);
        descriptionEdit = findViewById(R.id.update_description);

        //initialize button
        Button updateEventbtn = findViewById(R.id.save_update_button);

        assert eventsReference != null;
        titleEdit.setText(eventsReference.getEventTitle());
        artistEdit.setText(eventsReference.getEventArtist());
        imageEdit.setText(eventsReference.getEventImg());
        editDate.setText(eventsReference.getEventDate());
        edt_reserve_date.setText(eventsReference.getEventReserveDate());
        editTime.setText(eventsReference.getEventTime());
        descriptionEdit.setText(eventsReference.getEventDescription());

        updateEventbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EventsReference eventsReference = new EventsReference(title, artist, img, date, reserve_date, time, description);

                title = titleEdit.getText().toString();
                artist = artistEdit.getText().toString();
                img = imageEdit.getText().toString();
                date = editDate.getText().toString();
                reserve_date = edt_reserve_date.getText().toString();
                time = editTime.getText().toString();
                description = descriptionEdit.getText().toString();

                if(TextUtils.isEmpty(title)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                if(TextUtils.isEmpty(img)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                if(TextUtils.isEmpty(date)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                if(TextUtils.isEmpty(reserve_date)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                if(TextUtils.isEmpty(time)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                if(TextUtils.isEmpty(artist)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                if(TextUtils.isEmpty(description)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                updateEventDetails(eventsReference,title, img, date, time, artist, description);

            }
        });

    }


    //This method would allow you to pass the updated details of the event
    private void updateEventDetails(EventsReference eventsReference, String title, String image, String date,String time, String artist, String description){
        EventsReference updatedEvent = new EventsReference(title, artist, image, date, reserve_date, time, description);

        db.collection("events").document(eventsReference.getId()).set(updatedEvent).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Toast.makeText(UpdateEvent.this, "Event updated", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getApplicationContext(), MainDashboard.class);
                intent.putExtra("events", eventsReference);
                startActivity(intent);
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(UpdateEvent.this, "Failed to update...", Toast.LENGTH_SHORT).show();
            }
        });




    }










}