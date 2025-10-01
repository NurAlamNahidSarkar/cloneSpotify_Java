package com.example.muzik.model;

import org.springframework.data.annotation.Id;

public class Concert {

    @Id
    private String id;
    private String concertName;
    private String concertDate;
    private String description;
    private String artist;
    private String venue;
    private String ticketPrice;
    private String totalSeats;


    public Concert() {
    }

    public Concert(String id, String concertName, String concertDate, String description, String artist, String venue, String ticketPrice, String totalSeats) {
        this.id = id;
        this.concertName = concertName;
        this.concertDate = concertDate;
        this.description = description;
        this.artist = artist;
        this.venue = venue;
        this.ticketPrice = ticketPrice;
        this.totalSeats = totalSeats;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getConcertName() {
        return concertName;
    }

    public void setConcertName(String concertName) {
        this.concertName = concertName;
    }

    public String getConcertDate() {
        return concertDate;
    }

    public void setConcertDate(String concertDate) {
        this.concertDate = concertDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(String ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(String totalSeats) {
        this.totalSeats = totalSeats;
    }
}
