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
import com.example.concertixadmin.for_account.UpdateDeleteUser;
import com.example.concertixadmin.for_account.UserReference;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;

public class UpdateDeleteEvent extends AppCompatActivity {

    private Button upEve, delEve;
    private FirebaseFirestore data;
    private EditText edttitle, edtartist, edtdate, edttime, edtimg, edtdesc, edtreserve, edtvip_price, edtgen_price, edtgen_max, edtvip_max, edtgencount, edtvipcount;
    private String eventArtist, eventDate, eventDescription, eventImg, eventReserveDate, eventTime, eventTitle;
    private double eventGenPrice, eventVipPrice, eventGenCount, eventGenMaxLim, eventVipCount, eventVipMaxLim;
    ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_delete_event);

        EventsReference events = getIntent().getSerializableExtra("events", EventsReference.class);

        data = FirebaseFirestore.getInstance();

        upEve = findViewById(R.id.button_event_update);
        delEve = findViewById(R.id.button_event_delete);

        ScrollView scroll = findViewById(R.id.scrolls);

        edttitle = scroll.findViewById(R.id.title_up);
        edtartist = scroll.findViewById(R.id.artist_up);
        edtdate = scroll.findViewById(R.id.date_up);
        edttime = scroll.findViewById(R.id.time_up);
        edtimg = scroll.findViewById(R.id.img_up);
        edtdesc = scroll.findViewById(R.id.desc_up);
        edtreserve = scroll.findViewById(R.id.reserve_date_up);
        edtvip_price = scroll.findViewById(R.id.vip_price_up);
        edtgen_price = scroll.findViewById(R.id.gen_price_up);
        edtgen_max = scroll.findViewById(R.id.gen_max_up);
        edtvip_max = scroll.findViewById(R.id.vip_max_up);
        edtgencount = scroll.findViewById(R.id.gen_count_up);
        edtvipcount = scroll.findViewById(R.id.vip_count_up);

        // IN ACCORDANCE TO THE XLM STRUCTURE
        edtartist.setText(events.getEventArtist());
        edtdate.setText(events.getEventDate());
        edtdesc.setText(events.getEventDescription());
        edtgencount.setText(String.valueOf(events.getEventGenCount()));
        edtgen_max.setText(String.valueOf(events.getEventGenMaxLim()));
        edtgen_price.setText(String.valueOf(events.getEventGenPrice()));
        edtimg.setText(events.getEventImg());
        edtreserve.setText(events.getEventReserveDate());
        edttime.setText(events.getEventTime());
        edttitle.setText(events.getEventTitle());
        edtvipcount.setText(String.valueOf(events.getEventVipCount()));
        edtvip_max.setText(String.valueOf(events.getEventVipMaxLim()));
        edtvip_price.setText(String.valueOf(events.getEventVipPrice()));

        // IN ACCORDANCE TO THE XLM STRUCTURE
        upEve.setOnClickListener(view -> {

            eventArtist = edtartist.getText().toString();
            eventDate = edtdate.getText().toString();
            eventDescription = edtdesc.getText().toString();
            eventGenCount = Integer.parseInt(edtgencount.getText().toString());
            eventGenMaxLim = Integer.parseInt(edtgen_max.getText().toString());
            eventGenPrice = Double.parseDouble(edtgen_price.getText().toString());
            eventImg = edtimg.getText().toString();
            eventReserveDate = edtreserve.getText().toString();
            eventTime = edttime.getText().toString();
            eventTitle = edttitle.getText().toString();
            eventVipCount = Integer.parseInt(edtvipcount.getText().toString());
            eventVipMaxLim = Integer.parseInt(edtvip_max.getText().toString());
            eventVipPrice = Double.parseDouble(edtvip_price.getText().toString());

            if (TextUtils.isEmpty(eventArtist)) {
                edtartist.setError("Artist name is required");
            } else if (TextUtils.isEmpty(eventDate)) {
                edtdate.setError("Event date is required");
            } else if (TextUtils.isEmpty(eventDescription)) {
                edtdesc.setError("Event description is required");
            } else if (TextUtils.isEmpty(eventImg)) {
                edtimg.setError("Event image is required");
            } else if (TextUtils.isEmpty(eventReserveDate)) {
                edtreserve.setError("Event reserve date is required");
            } else if (TextUtils.isEmpty(eventTime)) {
                edttime.setError("Event time is required");
            } else if (TextUtils.isEmpty(eventTitle)) {
                edttitle.setError("Event title is required");
            } else if (TextUtils.isEmpty(String.valueOf(eventGenCount))) {
                edtgencount.setError("Event general ticket count is required");
            } else if (TextUtils.isEmpty(String.valueOf(eventGenMaxLim))) {
                edtgen_max.setError("Event general ticket max limit is required");
            } else if (TextUtils.isEmpty(String.valueOf(eventGenPrice))) {
                edtgen_price.setError("Event general ticket price is required");
            } else if (TextUtils.isEmpty(String.valueOf(eventVipCount))) {
                edtvipcount.setError("Event vip ticket count is required");
            } else if (TextUtils.isEmpty(String.valueOf(eventVipMaxLim))) {
                edtvip_max.setError("Event vip ticket max limit is required");
            } else if (TextUtils.isEmpty(String.valueOf(eventVipPrice))) {
                edtvip_price.setError("Event vip ticket price is required");
            } else {
                updateEvent(events, eventArtist, eventDate, eventDescription, eventGenCount, eventGenMaxLim, eventGenPrice, eventImg, eventReserveDate, eventTime, eventTitle, eventVipCount, eventVipMaxLim, eventVipPrice);
            }
        });

        delEve.setOnClickListener(view -> {
            deleteEvent(events);

        });
    }

    private void deleteEvent(EventsReference events) {
        data.collection("events").document(events.getId()).delete()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(UpdateDeleteEvent.this, "Event permanently deleted", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(UpdateDeleteEvent.this, MainDashboard.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(UpdateDeleteEvent.this, "Failed to delete user", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void updateEvent(EventsReference events, String eventArtist, String eventDate, String eventDescription, double eventGenCount, double eventGenMaxLim, double eventGenPrice, String eventImg, String eventReserveDate, String eventTime, String eventTitle, double eventVipCount, double eventVipMaxLim, double eventVipPrice) {
        EventsReference updated_event = new EventsReference(eventArtist, eventDate, eventDescription, eventGenCount, eventGenMaxLim, eventGenPrice, eventImg, eventReserveDate, eventTime, eventTitle, eventVipCount, eventVipMaxLim, eventVipPrice);

        data.collection("events").document(events.getId()).set(updated_event)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(UpdateDeleteEvent.this, "Event updated", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(UpdateDeleteEvent.this, MainDashboard.class);
                    startActivity(intent);
                    finish();
                }).addOnFailureListener(e -> {
                    Toast.makeText(UpdateDeleteEvent.this, "Failed to modify an event", Toast.LENGTH_SHORT).show();
                });
    }
}