package com.example.concertixadmin.for_event;

import com.google.firebase.firestore.Exclude;

import java.io.Serializable;

public class EventsReference implements Serializable {

    // for getting the id from the FireStore collection
    public String getId() {
        return id;
    }

    // reference for ID from the FireStore collection for updating input fields
    public void setId(String id) {
        this.id = id;
    }

    @Exclude
    private String id;
    // everything
    String eventArtist, eventDate, eventDescription, eventImg, eventReserveDate, eventTime, eventTitle;
    int eventGenCount, eventGenMaxLim, eventVipCount, eventVipMaxLim;
    double eventGenPrice, eventVipPrice;

    public EventsReference() {
    }

    public EventsReference(String eventArtist, String eventDate, String eventDescription, int eventGenCount, int eventGenMaxLim, double eventGenPrice, String eventImg, String eventReserveDate, String eventTime, String eventTitle, int eventVipCount, int eventVipMaxLim, double eventVipPrice) {
        this.eventArtist = eventArtist;
        this.eventDate = eventDate;
        this.eventDescription = eventDescription;
        this.eventGenCount = eventGenCount;
        this.eventGenMaxLim = eventGenMaxLim;
        this.eventGenPrice = eventGenPrice;
        this.eventImg = eventImg;
        this.eventReserveDate = eventReserveDate;
        this.eventTime = eventTime;
        this.eventTitle = eventTitle;
        this.eventVipCount = eventVipCount;
        this.eventVipMaxLim = eventVipMaxLim;
        this.eventVipPrice = eventVipPrice;
    }

    public String getEventArtist() {
        return eventArtist;
    }

    public void setEventArtist(String eventArtist) {
        this.eventArtist = eventArtist;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public String getEventDescription() {
        return eventDescription;
    }

    public void setEventDescription(String eventDescription) {
        this.eventDescription = eventDescription;
    }

    public String getEventImg() {
        return eventImg;
    }

    public void setEventImg(String eventImg) {
        this.eventImg = eventImg;
    }

    public String getEventReserveDate() {
        return eventReserveDate;
    }

    public void setEventReserveDate(String eventReserveDate) {
        this.eventReserveDate = eventReserveDate;
    }

    public String getEventTime() {
        return eventTime;
    }

    public void setEventTime(String eventTime) {
        this.eventTime = eventTime;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public void setEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
    }

    public int getEventGenCount() {
        return eventGenCount;
    }

    public void setEventGenCount(int eventGenCount) {
        this.eventGenCount = eventGenCount;
    }

    public int getEventGenMaxLim() {
        return eventGenMaxLim;
    }

    public void setEventGenMaxLim(int eventGenMaxLim) {
        this.eventGenMaxLim = eventGenMaxLim;
    }

    public int getEventVipCount() {
        return eventVipCount;
    }

    public void setEventVipCount(int eventVipCount) {
        this.eventVipCount = eventVipCount;
    }

    public int getEventVipMaxLim() {
        return eventVipMaxLim;
    }

    public void setEventVipMaxLim(int eventVipMaxLim) {
        this.eventVipMaxLim = eventVipMaxLim;
    }

    public double getEventGenPrice() {
        return eventGenPrice;
    }

    public void setEventGenPrice(double eventGenPrice) {
        this.eventGenPrice = eventGenPrice;
    }

    public double getEventVipPrice() {
        return eventVipPrice;
    }

    public void setEventVipPrice(double eventVipPrice) {
        this.eventVipPrice = eventVipPrice;
    }
}