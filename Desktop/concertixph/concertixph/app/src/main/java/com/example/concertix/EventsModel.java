package com.example.concertix;

public class EventsModel {
    String eventTitle, eventDate, eventArtist;
    int eventImg;

    public EventsModel(String eventTitle, String eventDate, String eventArtist, int EventImg) {
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.eventArtist = eventArtist;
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

    public int getEventImg() {
        return eventImg;
    }
}
