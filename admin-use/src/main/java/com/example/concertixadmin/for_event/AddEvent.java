package com.example.concertixadmin.for_event;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.concertixadmin.MainDashboard;
import com.example.concertixadmin.R;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class AddEvent extends AppCompatActivity {

    private Button addEvent;
    private FirebaseFirestore data;
    private EditText edttitle, edtartist, edtdate, edttime, edtimg, edtdesc, edtreserve, edtvip_price, edtgen_price, edtgen_max, edtvip_max, edtgencount, edtvipcount;
    private String eventArtist, eventDate, eventDescription, eventImg, eventReserveDate, eventTime, eventTitle;
    private int eventGenCount, eventGenMaxLim, eventVipCount, eventVipMaxLim;
    private double eventGenPrice, eventVipPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_event);

        // ID instance
        addEvent = findViewById(R.id.button_event_add);
        data = FirebaseFirestore.getInstance();

        ScrollView scroll = findViewById(R.id.scroll_add);

        edttitle = scroll.findViewById(R.id.title_add);
        edtartist = scroll.findViewById(R.id.artist_add);
        edtdate = scroll.findViewById(R.id.date_add);
        edttime = scroll.findViewById(R.id.time_add);
        edtimg = scroll.findViewById(R.id.img_add);
        edtdesc = scroll.findViewById(R.id.desc_add);
        edtreserve = scroll.findViewById(R.id.reserve_date_add);
        edtvip_price = scroll.findViewById(R.id.vip_price_add);
        edtgen_price = scroll.findViewById(R.id.gen_price_add);
        edtgen_max = scroll.findViewById(R.id.gen_max_add);
        edtvip_max = scroll.findViewById(R.id.vip_max_add);
        edtgencount = scroll.findViewById(R.id.gen_count_add);
        edtvipcount = scroll.findViewById(R.id.vip_count_add);

        addEvent.setOnClickListener(view -> {

            // gets the data from the edittexts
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

            /*
             * Statements of BAD CODING, using a multiple IF-ELSE
             * */
            if (TextUtils.isEmpty(eventArtist)) {
                edtartist.setError("Artist name is required");
            } else if (TextUtils.isEmpty(eventDate)) {
                edtdate.setError("Event date is required");
            } else if (TextUtils.isEmpty(eventDescription)) {
                edtdesc.setError("Event description is required");
            } else if (eventGenCount < 0) {
                edtgencount.setError("Event Gen Count is required");
            } else if (eventGenMaxLim < 0) {
                edtgen_max.setError("Event Gen Limit is required");
            } else if (eventGenPrice == 0.0) {
                edtgen_max.setError("Event Gen Price is required");
            } else if (TextUtils.isEmpty(eventImg)) {
                edtimg.setError("Image required");
            } else if (TextUtils.isEmpty(eventReserveDate)) {
                edtreserve.setError("Event reserve date is required");
            } else if (TextUtils.isEmpty(eventTime)) {
                edttime.setError("Event time is required");
            } else if (TextUtils.isEmpty(eventTitle)) {
                edttitle.setError("Event title is required");
            } else if (eventVipCount < 0) {
                edtvipcount.setError("Event Vip Count is required");
            } else if (eventGenMaxLim < 0) {
                edtvip_max.setError("Event Vip Limit is required");
            } else if (eventVipPrice == 0.0) {
                edtvip_price.setError("Event Vip Price is required");
            } else {
                addEvent(eventArtist, eventDate, eventDescription, eventGenCount, eventGenMaxLim, eventGenPrice, eventImg, eventReserveDate, eventTime, eventTitle, eventVipCount, eventVipMaxLim, eventVipPrice);
            }

        });

    }

    private void addEvent(String eventArtist, String eventDate, String eventDescription, int eventGenCount, int eventGenMaxLim, double eventGenPrice, String eventImg, String eventReserveDate, String eventTime, String eventTitle, int eventVipCount, int eventVipMaxLim, double eventVipPrice) {
        CollectionReference dbEvents = data.collection("events");

        EventsReference eveRef = new EventsReference(eventArtist, eventDate, eventDescription, eventGenCount, eventGenMaxLim, eventGenPrice, eventImg, eventReserveDate, eventTime, eventTitle, eventVipCount, eventVipMaxLim, eventVipPrice);
        dbEvents.add(eveRef).addOnSuccessListener(documentReference -> {
                    Toast.makeText(AddEvent.this, "Event added", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(AddEvent.this, MainDashboard.class);
                    startActivity(intent);
                    finish();
                }).
                addOnFailureListener(e -> Toast.makeText(AddEvent.this, "Failed to add an event", Toast.LENGTH_SHORT).show());
    }

}
