package com.example.concertix.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.concertix.R;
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

        Glide.with(context)
                .load(eventsModels.get(position).getEventImg()) // Assuming `getEventImg()` returns a URL.
                .into(holder.eventImage);
    }

    @Override
    public int getItemCount() {
        return eventsModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView eventImage;
        TextView eventTitle, eventDate, eventArtist;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            eventImage = itemView.findViewById(R.id.event_image);
            eventTitle = itemView.findViewById(R.id.event_title);
            eventDate = itemView.findViewById(R.id.event_date);
            eventArtist = itemView.findViewById(R.id.event_artist);
        }
    }
}