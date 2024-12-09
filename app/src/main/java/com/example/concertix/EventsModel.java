package com.example.concertix;

public class EventsModel {
    String eventTitle, eventDate, eventArtist;
    int img;

    public EventsModel(String eventTitle, String eventDate, String eventVenue, int img) {
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.eventArtist = eventVenue;
        this.img = img;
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

    public int getImg() {
        return img;
    }
}
