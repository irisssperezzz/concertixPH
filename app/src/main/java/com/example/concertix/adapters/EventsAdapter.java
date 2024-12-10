package com.example.concertix.adapters;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.concertix.R;
import com.example.concertix.fragments.Detailspage;
import com.example.concertix.models.EventsModel;

import java.util.ArrayList;


public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.MyViewHolder> {
    Context context;
    ArrayList<EventsModel> eventsModels;

    public EventsAdapter(Context context, ArrayList<EventsModel> eventsModels) {
        this.context = context;
        this.eventsModels = eventsModels;
    }

    @NonNull
    @Override
    public EventsAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.item_concert, parent, false);

        return new EventsAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventsAdapter.MyViewHolder holder, int position) {
        holder.eventTitle.setText(eventsModels.get(position).getEventTitle());
        holder.eventDate.setText(eventsModels.get(position).getEventDate());
        holder.eventArtist.setText(eventsModels.get(position).getEventArtist());

        // Set click listener for the button
        holder.viewDetails.setOnClickListener(v -> {
            // You can pass event data through the intent
            Intent intent = new Intent(context, Detailspage.class);
            EventsModel event = eventsModels.get(position);
            intent.putExtra("eventTitle", event.getEventTitle());
            intent.putExtra("eventDate", event.getEventDate());
            intent.putExtra("eventArtist", event.getEventArtist());
            intent.putExtra("eventDescription", event.getEventDescription());
            intent.putExtra("eventImg", event.getEventImg());

            context.startActivity(intent);
        });

        Glide.with(context)
                .load(eventsModels.get(position).getEventImg())
                .into(holder.eventImage);

        // Set click listener for the "View Details" button
        holder.viewDetails.setOnClickListener(v -> {
            // Create a new instance of Detailspage fragment
            Detailspage detailspage = new Detailspage();

            // Pass the event data to the Detailspage fragment using a Bundle
            EventsModel event = eventsModels.get(position);
            Bundle bundle = new Bundle();
            bundle.putString("eventTitle", event.getEventTitle());
            bundle.putString("eventDate", event.getEventDate());
            bundle.putString("eventArtist", event.getEventArtist());
            bundle.putString("eventDescription", event.getEventDescription());
            bundle.putString("eventImg", event.getEventImg());

            // Set the arguments for the fragment
            detailspage.setArguments(bundle);

            // Replace the current fragment with the Detailspage fragment
            FragmentTransaction transaction = ((AppCompatActivity) context).getSupportFragmentManager().beginTransaction();
            transaction.replace(R.id.container, detailspage); // Replace with the container view ID
            transaction.addToBackStack(null); // Optional: Add to back stack to enable back navigation
            transaction.commit();
        });
    }

    @Override
    public int getItemCount() {
        return eventsModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView eventImage;
        TextView eventTitle, eventDate, eventArtist;
        Button viewDetails;  // Button for navigation

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            eventImage = itemView.findViewById(R.id.event_image);
            eventTitle = itemView.findViewById(R.id.event_title);
            eventDate = itemView.findViewById(R.id.event_date);
            eventArtist = itemView.findViewById(R.id.event_artist);
            viewDetails = itemView.findViewById(R.id.view_details_button);
        }
    }
}