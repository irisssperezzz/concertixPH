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
    double eventGenPrice, eventVipPrice, eventGenCount, eventGenMaxLim, eventVipCount, eventVipMaxLim;;

    public EventsReference() {
    }

    public EventsReference(String eventArtist, String eventDate, String eventDescription, double eventGenCount, double eventGenMaxLim, double eventGenPrice, String eventImg, String eventReserveDate, String eventTime, String eventTitle, double eventVipCount, double eventVipMaxLim, double eventVipPrice) {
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

    public double getEventGenCount() {
        return eventGenCount;
    }

    public void setEventGenCount(double eventGenCount) {
        this.eventGenCount = eventGenCount;
    }

    public double getEventGenMaxLim() {
        return eventGenMaxLim;
    }

    public void setEventGenMaxLim(double eventGenMaxLim) {
        this.eventGenMaxLim = eventGenMaxLim;
    }

    public double getEventVipCount() {
        return eventVipCount;
    }

    public void setEventVipCount(double eventVipCount) {
        this.eventVipCount = eventVipCount;
    }

    public double getEventVipMaxLim() {
        return eventVipMaxLim;
    }

    public void setEventVipMaxLim(double eventVipMaxLim) {
        this.eventVipMaxLim = eventVipMaxLim;
    }
}