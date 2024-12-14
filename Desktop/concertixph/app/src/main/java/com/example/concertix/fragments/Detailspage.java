package com.example.concertix.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.concertix.R;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Detailspage extends Fragment {

    private static final String TAG = "Detailspage";
    private TextView eventTitle, eventDate, eventTime, aboutArtist, descArtist, tvTitle, tvDate;
    private ImageView eventImage;
    private Button reserveBtn;
    private CardView ticketCard;
    private FirebaseFirestore db;
    private static String eventTitleFromIntent;



    public static String getEventTitleFromIntent() {
        return eventTitleFromIntent;
    }




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detailspage, container, false);

        // Initialize views
        eventTitle = view.findViewById(R.id.event_title);
        eventImage = view.findViewById(R.id.event_image);
        eventDate = view.findViewById(R.id.event_date);
        eventTime = view.findViewById(R.id.event_time);
        aboutArtist = view.findViewById(R.id.about_artist);
        descArtist = view.findViewById(R.id.desc_artist);
        reserveBtn = view.findViewById(R.id.reserveBtn);
        ticketCard = view.findViewById(R.id.ticket_card2);

        // New views for ticket availability section
        tvTitle = view.findViewById(R.id.tvTitle);
        tvDate = view.findViewById(R.id.tvDate);

        // Initialize Firestore
        db = FirebaseFirestore.getInstance();

        // Retrieve eventTitle from Intent
        if (getArguments() != null) {
            eventTitleFromIntent = getArguments().getString("eventTitle");
        }

        getEventDetails();
        reserveBtn.setOnClickListener(v -> {

            ReservePage reservePageFragment = new ReservePage();

            // Pass the event title (or other data) as arguments using a Bundle
            Bundle bundle = new Bundle();
            bundle.putString("eventTitle", eventTitleFromIntent);

//


            // Use FragmentManager to replace the current fragment
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.container, reservePageFragment)
                    .addToBackStack(null) // Allow navigation back to this fragment
                    .commit();

            // Create a new instance of Reservepage fragment
            ReservePage reservepageFragment = new ReservePage();

            // Use FragmentManager to replace the current fragment
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.container, reservepageFragment)
                    .addToBackStack(null)
                    .commit();
        });

        //pass the intent the reserve class




        return view;
    }

    private void getEventDetails() {
        // Query Firestore to get the event details by eventTitle
        db.collection("events")
                .whereEqualTo("eventTitle", eventTitleFromIntent)  // Use the eventTitle or other unique identifier
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        QuerySnapshot querySnapshot = task.getResult();
                        if (!querySnapshot.isEmpty()) {
                            // Assuming there is only one document with the same eventTitle
                            QueryDocumentSnapshot document = (QueryDocumentSnapshot) querySnapshot.getDocuments().get(0);
                            Log.d(TAG, "Document Data: " + document.getData());  // Log the entire document data
                            updateUI(document);
                        } else {
                            Log.d(TAG, "No event found with the title: " + eventTitleFromIntent);
                        }
                    } else {
                        Log.d(TAG, "Error fetching event details: ", task.getException());
                    }
                });
    }

    private void updateUI(QueryDocumentSnapshot document) {
        // Set event details
        eventTitle.setText(document.getString("eventTitle"));
        eventDate.setText("Date: " + document.getString("eventDate"));
        eventTime.setText("Time: " + document.getString("eventTime"));
        aboutArtist.setText("About " + document.getString("eventArtist"));
        descArtist.setText(document.getString("eventDescription"));

        // pass event title to reservepage
        ReservePage fragment = new ReservePage();
        Bundle args = new Bundle();
        args.putString("eventTitle", document.getString("eventTitle"));
        fragment.setArguments(args);

        // Load event image
        String imageUrl = document.getString("eventImg");
        if (imageUrl != null) {
            Glide.with(this).load(imageUrl).into(eventImage);
        }

        String reserveDateStr = document.getString("eventReserveDate");

        if (reserveDateStr != null && !reserveDateStr.isEmpty()) {
            String formattedDate = parseDate(reserveDateStr, "MM-dd-yy", "MMMM d, yyyy");
            if (formattedDate != null) {
                tvTitle.setText("Tickets will be available on");
                tvDate.setText(formattedDate);
            } else {
                tvTitle.setText("Tickets will be available on");
                tvDate.setText("Invalid Date");
            }
        } else {
            Log.e(TAG, "No reserve date found or reserve date is empty in Firestore document.");
            tvTitle.setText("Tickets will be available on");
            tvDate.setText("Date not available");
        }

        disableReserveButton(reserveDateStr);
    }

    private String parseDate(String dateStr, String inputFormat, String outputFormat) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(inputFormat, Locale.getDefault());
            Date date = sdf.parse(dateStr);
            if (date != null) {
                SimpleDateFormat displayFormat = new SimpleDateFormat(outputFormat, Locale.getDefault());
                return displayFormat.format(date);
            } else {
                Log.e(TAG, "Failed to parse date: " + dateStr);
                return null;
            }
        } catch (Exception e) {
            Log.e(TAG, "Error parsing date: ", e);
            return null;
        }
    }

    private void disableReserveButton(String reserveDateStr) {
        if (reserveDateStr == null || reserveDateStr.isEmpty()) {
            Log.e(TAG, "Reserve date is null or empty. Cannot disable button.");
            return;
        }

        try {
            String formattedReserveDate = parseDate(reserveDateStr, "MM-dd-yy", "MMMM d, yyyy");
            if (formattedReserveDate != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yy", Locale.getDefault());
                Date reserveDate = sdf.parse(reserveDateStr);
                if (reserveDate != null && new Date().before(reserveDate)) {
                    reserveBtn.setEnabled(false);
                    reserveBtn.setAlpha(0.5f);
                } else {
                    reserveBtn.setEnabled(true);
                    reserveBtn.setAlpha(1f);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Error disabling reserve button: ", e);
        }
    }
}