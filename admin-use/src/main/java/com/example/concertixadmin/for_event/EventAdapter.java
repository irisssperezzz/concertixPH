package com.example.concertixadmin.for_event;

import static androidx.core.content.ContextCompat.startActivity;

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
import com.example.concertixadmin.R;
import com.example.concertixadmin.for_account.UpdateDeleteUser;
import com.example.concertixadmin.for_account.UserReference;

import java.security.AccessControlContext;
import java.util.ArrayList;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.MyViewHolder> {
    Context context;
    ArrayList<EventsReference> eventsModels;

    public EventAdapter(Context context, ArrayList<EventsReference> eventsModels) {
        this.context = context;
        this.eventsModels = eventsModels;
    }

    @NonNull
    @Override
    public EventAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.cardview_events, parent, false);
        return new EventAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventAdapter.MyViewHolder holder, int position) {
        EventsReference event = eventsModels.get(position);

        holder.eventTitle.setText(event.getEventTitle());
        holder.eventDate.setText(event.getEventDate());
        holder.eventArtist.setText(event.getEventArtist());

        Glide.with(context)
                .load(event.getEventImg())
                .into(holder.eventImage);

        holder.viewDetailsButton.setOnClickListener(v -> {
            String eventTitle = event.getEventTitle();

            EventsReference eventReference = eventsModels.get(holder.getAdapterPosition());
            Intent intent = new Intent(context, UpdateEvent.class);
            intent.putExtra("users", eventReference);
            context.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return eventsModels.size();
    }

    public void setFilteredSearch(ArrayList<EventsReference> eventsModels) {
        this.eventsModels = eventsModels;
        notifyDataSetChanged();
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
            viewDetailsButton = itemView.findViewById(R.id.update_button);
        }
    }
}