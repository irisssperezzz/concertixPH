package com.example.concertixadmin.for_event;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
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

        edttitle = findViewById(R.id.title_add);
        edtartist = findViewById(R.id.artist_add);
        edtdate = findViewById(R.id.date_add);
        edttime = findViewById(R.id.time_add);
        edtimg = findViewById(R.id.img_add);
        edtdesc = findViewById(R.id.desc_add);
        edtreserve = findViewById(R.id.reserve_date_add);
        edtvip_price = findViewById(R.id.vip_price_add);
        edtgen_price = findViewById(R.id.gen_price_add);
        edtgen_max = findViewById(R.id.gen_max_add);
        edtvip_max = findViewById(R.id.vip_max_add);
        edtgencount = findViewById(R.id.gen_count_add);
        edtvipcount = findViewById(R.id.vip_count_add);

        addEvent.setOnClickListener(view -> {

            // gets the data from the edittexts
            eventTitle = edttitle.getText().toString();
            eventArtist = edtartist.getText().toString();
            eventDate = edtdate.getText().toString();
            eventTime = edttime.getText().toString();
            eventImg = edtimg.getText().toString();
            eventDescription = edtdesc.getText().toString();
            eventReserveDate = edtreserve.getText().toString();
            eventVipPrice = Double.parseDouble(edtvip_price.getText().toString());
            eventGenPrice = Double.parseDouble(edtgen_price.getText().toString());
            eventGenMaxLim = Integer.parseInt(edtgen_max.getText().toString());
            eventVipMaxLim = Integer.parseInt(edtvip_max.getText().toString());
            eventGenCount = Integer.parseInt(edtgencount.getText().toString());
            eventVipCount = Integer.parseInt(edtvipcount.getText().toString());

            /*
             * Statements of BAD CODING, using a multiple IF-ELSE
             * */
            if (TextUtils.isEmpty(eventTitle)) {
                edttitle.setError("Complete all fields");
            } else if (TextUtils.isEmpty(eventArtist)) {
                edtartist.setError("Complete all fields");
            } else if (TextUtils.isEmpty(eventDate)) {
                edtdate.setError("Complete all fields");
            } else if (TextUtils.isEmpty(eventTime)) {
                edttime.setError("Complete all fields");
            } else if (TextUtils.isEmpty(eventImg)) {
                edtimg.setError("Complete all fields");
            } else if (TextUtils.isEmpty(eventDescription)) {
                edtdesc.setError("Complete all fields");
            } else if (TextUtils.isEmpty(eventReserveDate)) {
                edtreserve.setError("Complete all fields");
            } else if (TextUtils.isEmpty(edtvip_price.getText())) {
                edtvip_price.setError("Complete all fields");
            } else if (TextUtils.isEmpty(edtgen_price.getText())) {
                edtgen_price.setError("Complete all fields");
            } else if (TextUtils.isEmpty(edtvip_max.getText())) {
                edtvip_max.setError("Complete all fields");
            } else if (TextUtils.isEmpty(edtgen_max.getText())) {
                edtgen_max.setError("Complete all fields");
            } else if (TextUtils.isEmpty(edtvipcount.getText())) {
                edtvipcount.setError("Complete all fields");
            } else if (TextUtils.isEmpty(edtgencount.getText())) {
                edtgencount.setError("Complete all fields");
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
                })
                .addOnFailureListener(e -> Toast.makeText(AddEvent.this, "Failed to add an event", Toast.LENGTH_SHORT).show());

    }

}
