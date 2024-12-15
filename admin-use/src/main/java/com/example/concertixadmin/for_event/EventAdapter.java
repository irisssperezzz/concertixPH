package com.example.concertixadmin.for_event;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.concertixadmin.MainDashboard;
import com.example.concertixadmin.R;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.Map;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.MyViewHolder> {
    Context context;
    ArrayList<EventsReference> eventsModels;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();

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

        participants(event.getId(), holder);

        Glide.with(context)
                .load(event.getEventImg())
                .into(holder.eventImage);


        // update activity
        holder.update_button.setOnClickListener(v -> {
            EventsReference eventReference = eventsModels.get(holder.getAdapterPosition());
            Intent intent = new Intent(context, UpdateEvent.class);
            intent.putExtra("events", eventReference);
            context.startActivity(intent);

        });

        // delete activity
        holder.delete_button.setOnClickListener(v -> {
            EventsReference eve = eventsModels.get(position);
            deleteEvent(eve);
        });
    }

    private void participants(String ticket_title, MyViewHolder holder) {

        db.collection("reservations")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        int participants = 0;
                        for (QueryDocumentSnapshot doc :
                                task.getResult()) {
                            String title = doc.getString("ticketEventId");
                            if (title != null && title.equals(ticket_title)) {
                                participants++;
                            }
                        }
                        holder.eventParticipants.setText("Total Participants: " + participants);
                    }
                });
    }

    private void deleteEvent(EventsReference event) {

        db.collection("events").document(event.getId()).delete()

                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(context, "Event deleted successfully", Toast.LENGTH_SHORT).show();
                        eventsModels.remove(event);
                        notifyDataSetChanged();
                        Intent intent = new Intent(context, MainDashboard.class);
                        context.startActivity(intent);
                    } else {
                        Toast.makeText(context, "Error deleting event", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    @Override
    public int getItemCount() {
        return eventsModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView eventImage;
        TextView eventTitle, eventDate, eventArtist, eventParticipants;
        Button update_button;
        Button delete_button;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            eventImage = itemView.findViewById(R.id.event_image);
            eventTitle = itemView.findViewById(R.id.event_title);
            eventDate = itemView.findViewById(R.id.event_date);
            eventArtist = itemView.findViewById(R.id.event_artist);
            update_button = itemView.findViewById(R.id.update_button);
            delete_button = itemView.findViewById(R.id.delete_button);
            eventParticipants = itemView.findViewById(R.id.event_participants);
        }
    }
}