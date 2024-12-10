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

import com.example.concertixadmin.R;
import com.example.concertixadmin.for_account.UserReference;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;

public class UpdateEvent extends AppCompatActivity {

    private EditText titleEdit, imageEdit, editDate, editTime, descriptionEdit, artistEdit;
    private String title, image, date, time, artist, description;
    FirebaseFirestore db = FirebaseFirestore.getInstance();




    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_event);


        EventsReference eventsReference = getIntent().getSerializableExtra("Event", EventsReference.class);




         //initialize editText

        titleEdit = findViewById(R.id.update_title);
        imageEdit = findViewById(R.id.update_img);
        editDate = findViewById(R.id.update_date);
        editTime = findViewById(R.id.update_time);
        artistEdit = findViewById(R.id.update_artist);
        descriptionEdit = findViewById(R.id.update_description);

        //initialize button
        Button updateEventbtn = findViewById(R.id.save_update_button);

        titleEdit.setText(eventsReference.getEventTitle());
        imageEdit.setText(eventsReference.getEventImg());
        editDate.setText(eventsReference.getEventDate());
        editTime.setText(eventsReference.getEventTime());
        artistEdit.setText(eventsReference.getEventArtist());
        descriptionEdit.setText(eventsReference.getEventDescription());

        updateEventbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EventsReference eventsReference = new EventsReference(title, image, date, time,artist, description);
                Intent intent = new Intent(getApplicationContext(), UpdateEvent.class);
                intent.putExtra("Event", eventsReference);
                startActivity(intent);

                title = titleEdit.getText().toString();
                image = imageEdit.getText().toString();
                date = editDate.getText().toString();
                time = editTime.getText().toString();
                artist = artistEdit.getText().toString();
                description = descriptionEdit.getText().toString();

                if(TextUtils.isEmpty(title)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                if(TextUtils.isEmpty(image)){
                    titleEdit.setError("Empty, please fill in the following");
                }
                if(TextUtils.isEmpty(date)){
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

                updateEventDetails(eventsReference,title, image, date, time, artist, description);




            }
        });


    }


    //This method would allow you to pass the updated details of the event
    private void updateEventDetails(EventsReference eventsReference, String title, String image, String date,String time, String artist, String description){
        EventsReference updatedEvent = new EventsReference(title, date, artist, image, time, description);

        db.collection("events test").document(eventsReference.getId()).set(updatedEvent).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Toast.makeText(UpdateEvent.this, "Event updated", Toast.LENGTH_SHORT).show();

            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(UpdateEvent.this, "Failed to update...", Toast.LENGTH_SHORT).show();
            }
        });




    }










}