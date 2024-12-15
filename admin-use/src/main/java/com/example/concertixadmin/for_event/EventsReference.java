package com.example.concertixadmin.for_event;

import com.google.firebase.firestore.Exclude;

import java.io.Serializable;

public class EventsReference implements Serializable {

    @Exclude
    public String id;

    private String eventTitle;
    private String eventDate;
    private String eventArtist;
    private String eventReserveDate;
    private String eventDescription;
    private String eventTime;
    private String eventImg;

    private int eventGenMaxLim = 100;
    private String eventGenPrice;

    private int eventVipMaxLim = 50;
    private String eventVipPrice;

    private int eventGenCount;

    private int eventVipCount;

    public EventsReference() {}

    public EventsReference(String title, String artist, String img, String date, String reserveDate, String time, String description, int gen, int vip) {
        this.eventTitle = title;
        this.eventArtist = artist;
        this.eventImg = img;
        this.eventDate = date;
        this.eventReserveDate = reserveDate;
        this.eventTime = time;
        this.eventDescription = description;
        this.eventGenMaxLim = gen;
        this.eventVipMaxLim = vip;
    }

    public EventsReference(String id, String eventTitle, String eventArtist, String eventImg, String eventDate, String eventReserveDate, String eventTime, String eventDescription, int eventGenMaxLim, int eventVipMaxLim) {
        this.id = id;
        this.eventTitle = eventTitle;
        this.eventArtist = eventArtist;
        this.eventImg = eventImg;
        this.eventDate = eventDate;
        this.eventReserveDate = eventReserveDate;
        this.eventTime = eventTime;
        this.eventDescription = eventDescription;
        this.eventGenMaxLim = eventGenMaxLim;
        this.eventVipMaxLim = eventVipMaxLim;
    }


    public String getEventTitle() {
        return eventTitle;
    }

    public void setEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }
    public String getEventArtist() {
        return eventArtist;
    }

    public void setEventArtist(String eventArtist) {
        this.eventArtist = eventArtist;
    }

    public String getEventReserveDate() {
        return eventReserveDate;
    }

    public void setEventReserveDate(String eventReserveDate) {
        this.eventReserveDate = eventReserveDate;
    }

    public String getEventDescription() {
        return eventDescription;
    }

    public void setEventDescription(String eventDescription) {
        this.eventDescription = eventDescription;
    }

    public String getEventTime() {
        return eventTime;
    }

    public void setEventTime(String eventTime) {
        this.eventTime = eventTime;
    }

    public String getEventImg() {
        return eventImg;
    }

    public void setEventImg(String eventImg) {
        this.eventImg = eventImg;
    }

    public int getEventGenMaxLim() {
        return eventGenMaxLim;
    }

    public String getEventGenPrice() {
        return eventGenPrice;
    }

    public int getEventVipMaxLim() {
        return eventVipMaxLim;
    }

    public String getEventVipPrice() {
        return eventVipPrice;
    }

    public boolean checkGenMaxLimit(){
        if(eventGenCount > eventGenMaxLim){
            return false;
        }
        return true;
    }
    public boolean checkVipMaxLimit(){
        if(eventVipCount > eventVipMaxLim){
            return false;
        }
        return true;
    }

    public void addCountGen(){
        eventGenCount++;
    }
    public void addCountVip(){
        eventVipCount++;
    }

    @Exclude
    public String getId() {
        return id;
    }

    @Exclude
    public void setId(String id) {
        this.id = id;
    }

    public void setEventGenMaxLim(int eventGenMaxLim) {
        this.eventGenMaxLim = eventGenMaxLim;
    }

    public void setEventVipMaxLim(int eventVipMaxLim) {
        this.eventVipMaxLim = eventVipMaxLim;
    }
}
