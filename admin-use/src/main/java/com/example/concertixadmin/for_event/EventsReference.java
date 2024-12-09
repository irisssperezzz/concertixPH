package com.example.concertixadmin.for_event;

import com.google.firebase.database.Exclude;

import java.io.Serializable;

public class EventsReference implements Serializable {

    // for getting the id from the FireStore collection
    public String getId(){
        return id;
    }

    // reference for ID from the FireStore collection for updating input fields
    public void setId(String id){
        this.id = id;
    }

    @Exclude
    private String id;

    String eventTitle, eventDate, eventArtist;
    String eventImg;

    public EventsReference() {
    }

    public EventsReference(String eventTitle, String eventDate, String eventVenue, String eventImg) {
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.eventArtist = eventVenue;
        this.eventImg = eventImg;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public String getEventDate() {
        return eventDate;
    }

    public String getEventArtist() {
        return eventArtist;
    }

    public String getEventImg() {
        return eventImg;
    }
}
