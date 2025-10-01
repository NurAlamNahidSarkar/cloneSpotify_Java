package com.example.muzik.controller;


import com.example.muzik.model.Artist;
import com.example.muzik.model.Song;
import com.example.muzik.service.ArtistService;
import com.example.muzik.service.GenreService;
import com.example.muzik.service.SongService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Controller
public class ArtistController {

    private final ArtistService artistService;
    private final GenreService genreService;
    private final SongService songService;

    public ArtistController(ArtistService artistService, GenreService genreService, SongService songService) {
        this.artistService = artistService;
        this.genreService = genreService;
        this.songService = songService;
    }


    @GetMapping("/artistCreate")
    public String artistCreate(Model model)
    {
        List<Song> songList = songService.getAllSongs();
        model.addAttribute("songList", songList);
        model.addAttribute("artist", new Artist());
        return "artistCreate";
    }


    @PostMapping("/artistCreate")
    public String artistSave(
            @RequestParam String artistName,
            @RequestParam String artistBio,
            @RequestParam String artistCountry,
            @RequestParam MultipartFile imageFile,
            Model model) throws IOException {



        artistService.create(artistName,artistBio,artistCountry,imageFile);
        return "redirect:/artistCreate";
    }

    @GetMapping("/artistSongs")
    public String artistSongs(Model model)
    {
//        List<String> artistNames = songService.getAllArtistNames();
//        model.addAttribute("songs",songService.getAllSongs());
//        model.addAttribute("artists", songService.getAllArtistNames());
//        return "artistSongs";

        // Get all songs grouped by artist name
        Map<String, Song> uniqueArtists = songService.getUniqueArtistsWithLatestImage();
        model.addAttribute("songs", uniqueArtists.values());
        return "artistSongs";
    }

    @GetMapping("/artistSongs/{artistName}")
    public String getSongsByArtist(@PathVariable String artistName, Model model,@AuthenticationPrincipal UserDetails userDetails) {
//        // Assuming you have a repository method to find by artist name
//        List<Song> songs = songService.getSongsByArtist(artistName);
//        model.addAttribute("songs", songs);
//        model.addAttribute("artistName", artistName);
//        return "artistSongList"; // This will be the name of your Thymeleaf template

        List<Song> songs = songService.getSongsByArtist(artistName);
        if (!songs.isEmpty()) {
            model.addAttribute("artistImage", songs.get(0).getArtistImage());
        }
        model.addAttribute("songs", songs);
        model.addAttribute("artistName", artistName);
        return "artistSongList";
    }


}
