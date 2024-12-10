package com.example.concertix.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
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
        EventsModel event = eventsModels.get(position);

        holder.eventTitle.setText(event.getEventTitle());
        holder.eventDate.setText(event.getEventDate());
        holder.eventArtist.setText(event.getEventArtist());

        Glide.with(context)
                .load(event.getEventImg())
                .into(holder.eventImage);

        holder.viewDetailsButton.setOnClickListener(v -> {
            String eventTitle = event.getEventTitle();

            Detailspage detailspageFragment = new Detailspage();
            FragmentTransaction transaction = ((AppCompatActivity) context).getSupportFragmentManager().beginTransaction();
            transaction.replace(R.id.container, detailspageFragment);  // Replace with your container ID
            transaction.addToBackStack(null);  // Add fragment to back stack for navigation

            Bundle bundle = new Bundle();
            bundle.putString("eventTitle", eventTitle);
            detailspageFragment.setArguments(bundle);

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
        Button viewDetailsButton;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            eventImage = itemView.findViewById(R.id.event_image);
            eventTitle = itemView.findViewById(R.id.event_title);
            eventDate = itemView.findViewById(R.id.event_date);
            eventArtist = itemView.findViewById(R.id.event_artist);
            viewDetailsButton = itemView.findViewById(R.id.view_details_button);
        }
    }
}