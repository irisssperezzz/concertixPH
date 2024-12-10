package com.example.concertix.models;

public class EventsModel {

    private String eventTitle;
    private String eventDate;
    private String eventArtist;
    private String eventReserveDate;
    private String eventDescription;
    private String eventTime;
    private String eventImg;

    private final int eventGenMaxLim = 100;  // Maximum limit for general tickets
    private double eventGenPrice;  // General price as double (Firestore stores this as a number)

    private final int eventVipMaxLim = 50;  // Maximum limit for VIP tickets
    private double eventVipPrice;  // VIP price as double (Firestore stores this as a number)

    private int eventGenCount;  // Number of general tickets sold (Firestore stores this as a number)
    private int eventVipCount;  // Number of VIP tickets sold (Firestore stores this as a number)

    // Default constructor
    public EventsModel() {}

    // Constructor with parameters to initialize all fields
    public EventsModel(String eventTitle, String eventDate, String eventArtist, String eventImg,
                       int eventGenCount, int eventVipCount, double eventGenPrice, double eventVipPrice) {
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.eventArtist = eventArtist;
        this.eventImg = eventImg;
        this.eventGenCount = eventGenCount;
        this.eventVipCount = eventVipCount;
        this.eventGenPrice = eventGenPrice;
        this.eventVipPrice = eventVipPrice;
    }

    // Getters and setters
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

    public double getEventGenPrice() {
        return eventGenPrice;
    }

    public void setEventGenPrice(double eventGenPrice) {
        this.eventGenPrice = eventGenPrice;
    }

    public int getEventVipMaxLim() {
        return eventVipMaxLim;
    }

    public double getEventVipPrice() {
        return eventVipPrice;
    }

    public void setEventVipPrice(double eventVipPrice) {
        this.eventVipPrice = eventVipPrice;
    }

    // Methods to check limits
    public boolean checkGenMaxLimit() {
        return eventGenCount <= eventGenMaxLim;
    }

    public boolean checkVipMaxLimit() {
        return eventVipCount <= eventVipMaxLim;
    }

    // Methods to increment counts
    public void addCountGen() {
        eventGenCount++;
    }

    public void addCountVip() {
        eventVipCount++;
    }

    public int getEventGenCount() {
        return eventGenCount;
    }

    public void setEventGenCount(int eventGenCount) {
        this.eventGenCount = eventGenCount;
    }

    public int getEventVipCount() {
        return eventVipCount;
    }

    public void setEventVipCount(int eventVipCount) {
        this.eventVipCount = eventVipCount;
    }
}