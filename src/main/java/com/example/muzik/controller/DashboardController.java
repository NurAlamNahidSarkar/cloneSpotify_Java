package com.example.muzik.controller;

import com.example.muzik.model.Song;
import com.example.muzik.model.User;
import com.example.muzik.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.Map;

@Controller
public class DashboardController {

    private final UserService userService;
    private final SongService songService;
    private final GenreService genreService;
    private final ArtistService artistService;
    private final AlbumService albumService;

    public DashboardController(UserService userService, SongService songService, GenreService genreService, ArtistService artistService, AlbumService albumService) {
        this.userService = userService;
        this.songService = songService;
        this.genreService = genreService;
        this.artistService = artistService;
        this.albumService = albumService;
    }

    @GetMapping("/userDashboard")
    public String memDash(Model model)
    {
        model.addAttribute("artists", artistService.getAllArtists());
        model.addAttribute("songs", songService.getAllSongs());
        model.addAttribute("genres", genreService.getAllGenres());
        model.addAttribute("albums", albumService.getAllAlbums());

        Map<String, Song> uniqueArtists = songService.getUniqueArtistsWithLatestImage();
        model.addAttribute("songs", uniqueArtists.values());
        return "memDash";
    }

    @GetMapping("/adminDashboard")
    public String adminDash(Model model, Principal principal)
    {
        String email = principal.getName(); // Gets the logged-in username (email if email is the login ID)
        User loggedInUser = userService.findByEmail(email); // Fetch user details

        model.addAttribute("currentUser", loggedInUser); // Pass single user
        model.addAttribute("users", userService.findAll());
        model.addAttribute("albums", albumService.getAllAlbums());
        model.addAttribute("songs", songService.getAllSongs());
        model.addAttribute("genres", genreService.getAllGenres());
        return "adminDash";
    }

}
