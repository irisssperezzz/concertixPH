package com.example.concertix;

public class EventsModel {
    String eventTitle, eventDate, eventVenue;
    int img;

    public EventsModel(String eventTitle, String eventDate, String eventVenue, int img) {
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.eventVenue = eventVenue;
        this.img = img;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public String getEventDate() {
        return eventDate;
    }

    public String getEventVenue() {
        return eventVenue;
    }

    public int getImg() {
        return img;
    }
}
