package com.example.muzik.controller;


import com.example.muzik.model.Album;
import com.example.muzik.model.Concert;
import com.example.muzik.service.ConcertService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConcertController {

    private final ConcertService concertService;

    public ConcertController(ConcertService concertService) {
        this.concertService = concertService;
    }

    @GetMapping("/concertCreate")
    public String createConcert(Model model)
    {
        model.addAttribute("concert", new Concert());
        return "concertCreate";
    }

    @PostMapping("/concertCreate")
    public String saveConcert(@RequestParam String concertName,
                              @RequestParam String concertDate,
                              @RequestParam String description,
                              @RequestParam String artist,
                              @RequestParam String venue,
                              @RequestParam String ticketPrice,
                              @RequestParam String totalSeats,
                              Model model)
    {
        concertService.create(concertName, concertDate, description, artist, venue, ticketPrice, totalSeats);
        return "redirect:/concertCreate";
    }


}
