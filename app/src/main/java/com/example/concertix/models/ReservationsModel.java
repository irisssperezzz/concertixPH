package com.example.concertix.models;

public class ReservationsModel {
    String ticketEventId;
    String ticketEventTitle;
    String ticketEventArtist;
    String ticketEventDate;
    String ticketEventSection;
    String ticketUserId;
    String ticketEventImgUrl;
    String ticketPrice;

    public ReservationsModel(){}

    public ReservationsModel(String ticketEventId, String ticketEventTitle, String ticketEventArtist,
                             String ticketEventDate, String ticketEventSection, String ticketUserId,
                             String ticketEventImgUrl, String ticketPrice) {
        this.ticketEventId = ticketEventId;
        this.ticketEventTitle = ticketEventTitle;
        this.ticketEventArtist = ticketEventArtist;
        this.ticketEventDate = ticketEventDate;
        this.ticketEventSection = ticketEventSection;
        this.ticketUserId = ticketUserId;
        this.ticketEventImgUrl = ticketEventImgUrl;
        this.ticketPrice = ticketPrice;
    }

    public String getTicketEventId() {
        return ticketEventId;
    }

    public void setTicketEventId(String ticketEventId) {
        this.ticketEventId = ticketEventId;
    }

    public String getTicketEventTitle() {
        return ticketEventTitle;
    }

    public void setTicketEventTitle(String ticketEventTitle) {
        this.ticketEventTitle = ticketEventTitle;
    }

    public String getTicketEventArtist() {
        return ticketEventArtist;
    }

    public void setTicketEventArtist(String ticketEventArtist) {
        this.ticketEventArtist = ticketEventArtist;
    }

    public String getTicketEventDate() {
        return ticketEventDate;
    }

    public void setTicketEventDate(String ticketEventDate) {
        this.ticketEventDate = ticketEventDate;
    }

    public String getTicketEventSection() {
        return ticketEventSection;
    }

    public void setTicketEventSection(String ticketEventSection) {
        this.ticketEventSection = ticketEventSection;
    }

    public String getTicketUserId() {
        return ticketUserId;
    }

    public void setTicketUserId(String ticketUserId) {
        this.ticketUserId = ticketUserId;
    }

    public String getTicketEventImgUrl() {
        return ticketEventImgUrl;
    }

    public void setTicketEventImgUrl(String ticketEventImgUrl) {
        this.ticketEventImgUrl = ticketEventImgUrl;
    }

    public String getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(String ticketPrice) {
        this.ticketPrice = ticketPrice;
    }


}
