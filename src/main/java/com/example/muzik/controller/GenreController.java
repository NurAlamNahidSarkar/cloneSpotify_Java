package com.example.muzik.controller;


import com.example.muzik.model.Genre;
import com.example.muzik.model.Song;
import com.example.muzik.service.GenreService;
import com.example.muzik.service.SongService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
public class GenreController {

    private final GenreService genreService;
    private final SongService songService;

    public GenreController(GenreService genreService, SongService songService) {
        this.genreService = genreService;
        this.songService = songService;
    }

    @GetMapping("/genreCreate")
    public String genreCreate(Model model)
    {
        model.addAttribute("genre", new Genre());
        return "genreCreate";
    }

    @PostMapping("/genreCreate")
    public String genreSave(
            @RequestParam String genreName,
            @RequestParam MultipartFile imageFile,
            Model model) throws IOException {


        genreService.create(genreName,imageFile);
        return "redirect:/genreCreate";
    }

    @GetMapping("/genreSongs")
    public String genreSongs(Model model)
    {
        model.addAttribute("songs",songService.getAllSongs());
        model.addAttribute("genres", genreService.getAllGenres());
        return "genreSongs";
    }


    @GetMapping("/genreSongs/{genre}")
    public String getSongsByGenre(
            @PathVariable String genre,
            Model model
    ) {
        // Delegate to service
        List<Song> songs = songService.getSongsByGenre(genre);

        // Prepare view model
        model.addAttribute("songs", songs);
        model.addAttribute("genre", genre);
        return "genreSongList";
    }



}
