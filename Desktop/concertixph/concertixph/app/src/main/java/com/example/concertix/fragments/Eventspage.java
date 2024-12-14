package com.example.concertix.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertix.EventsAdapter;
import com.example.concertix.EventsModel;
import com.example.concertix.R;

import java.util.ArrayList;

public class Eventspage extends Fragment {

    ArrayList<EventsModel> eventsModels = new ArrayList<>();
    int[] eventImages = {R.drawable.ben_and_ben, R.drawable.fuji_kaze, R.drawable.air_supply, R.drawable.last_dino, R.drawable.maki};

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_eventspage, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.events_recyclerview);
        setEventsModels();
        EventsAdapter eventsAdapter = new EventsAdapter(getContext(), eventsModels);
        recyclerView.setAdapter(eventsAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        return view;
    }

    private void setEventsModels() {
        String[] eventTitles = getResources().getStringArray(R.array.event_titles);
        String[] eventDates = getResources().getStringArray(R.array.event_dates);
        String[] eventArtists = getResources().getStringArray(R.array.event_Artists);

        for (int i = 0; i < eventTitles.length; i++) {
            eventsModels.add(new EventsModel(eventTitles[i], eventDates[i], eventArtists[i], eventImages[i]));
        }
    }
}
