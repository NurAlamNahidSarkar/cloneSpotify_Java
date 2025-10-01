package com.example.muzik.service;

import com.example.muzik.model.Album;
import com.example.muzik.model.Concert;
import com.example.muzik.model.Song;
import com.example.muzik.repository.ConcertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConcertService {

    private final ConcertRepository concertRepository;

    public ConcertService( ConcertRepository concertRepository) {
        this.concertRepository = concertRepository;
    }

    public Concert create(String concertName, String concertDate, String description, String artist, String venue, String ticketPrice, String totalSeats)
    {
        Concert concert = new Concert();
        concert.setConcertName(concertName);
        concert.setConcertDate(concertDate);
        concert.setDescription(description);
        concert.setArtist(artist);
        concert.setVenue(venue);
        concert.setTicketPrice(ticketPrice);
        concert.setTotalSeats(totalSeats);
        return concertRepository.save(concert);
    }

    public List<Concert> getAllConcert()
    {
        return concertRepository.findAll();
    }
}
