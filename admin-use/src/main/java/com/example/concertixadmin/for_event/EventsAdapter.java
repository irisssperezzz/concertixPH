package com.example.concertixadmin.for_event;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.concertixadmin.R;
import com.example.concertixadmin.for_account.UpdateDeleteUser;
import com.example.concertixadmin.for_account.UserReference;

import java.util.ArrayList;


public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.MyViewHolder> {
    Context context;
    ArrayList<EventsReference> eventsModels;

    public EventsAdapter(Context context, ArrayList<EventsReference> eventsModels) {
        this.context = context;
        this.eventsModels = eventsModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.cardview_events, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        EventsReference event = eventsModels.get(position);
        holder.eventTitle.setText(eventsModels.get(position).getEventTitle());
        holder.eventDate.setText(eventsModels.get(position).getEventDate());
        holder.eventArtist.setText(eventsModels.get(position).getEventArtist());

        Glide.with(holder.eventImage.getContext())
                .load(event.getEventImg()) // Assuming `getEventImg()` returns a URL.
                .into(holder.eventImage);

        // add button action to the preview button
        holder.view_details.setOnClickListener(v -> {
            EventsReference eventsReference = eventsModels.get(holder.getAdapterPosition());
            Intent intent = new Intent(context, UpdateDeleteAddEvent.class);
            intent.putExtra("events", eventsReference);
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
        private Button view_details;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            view_details = itemView.findViewById(R.id.view_details_button);

            eventImage = itemView.findViewById(R.id.event_image);
            eventTitle = itemView.findViewById(R.id.event_title);
            eventDate = itemView.findViewById(R.id.event_date);
            eventArtist = itemView.findViewById(R.id.event_artist);
        }
    }
}