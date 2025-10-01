package com.example.muzik.controller;


import com.example.muzik.model.Album;
import com.example.muzik.model.Song;
import com.example.muzik.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@Controller
public class MemberController {

    private final UserService userService;
    private final SongService songService;
    private final GenreService genreService;
    private final ArtistService artistService;
    private final AlbumService albumService;
    private final ConcertService concertService;

    public MemberController(UserService userService, SongService songService, GenreService genreService, ArtistService artistService, AlbumService albumService, ConcertService concertService) {
        this.userService = userService;
        this.songService = songService;
        this.genreService = genreService;
        this.artistService = artistService;
        this.albumService = albumService;
        this.concertService = concertService;
    }



    @GetMapping("/memAlbum")
    public String memAlbum(Model model)
    {
        model.addAttribute("albums", albumService.getAllAlbums());
        return "memAlbum";
    }

    @GetMapping("/memAlbum/{albumId}/songs")
    public String showAlbumSongs(@PathVariable String albumId, Model model) {
        try {
            Album album = albumService.getAlbumWithSongs(albumId);

            // Add null check for album
            if (album == null) {
                throw new RuntimeException("Album not found");
            }

            // Get songs - using service method is more reliable
            List<Song> songs = songService.getSongsByAlbumId(albumId);

            model.addAttribute("album", album);
            model.addAttribute("songs", songs);
            return "memAlbumSongs";

        } catch (Exception e) {
            model.addAttribute("error", "Error loading album: " + e.getMessage());
            return "error"; // Create a simple error.html template
        }
    }



    @GetMapping("/memArtist")
    public String memArtist(Model model)
    {
        Map<String, Song> uniqueArtists = songService.getUniqueArtistsWithLatestImage();
        model.addAttribute("songs", uniqueArtists.values());
        return "memArtist";
    }


    @GetMapping("/artist/{artistName}")
    public String showSongsByArtist(@PathVariable String artistName, Model model) {
        List<Song> artistSongs = songService.getSongsByArtist(artistName);
        model.addAttribute("songs", artistSongs);
        model.addAttribute("artistName", artistName);
        return "memArtistSongs"; // This would be your new template

    }



    @GetMapping("/memSongs")
    public String memSongs(Model model)
    {
        model.addAttribute("songs", songService.getAllSongs());
        return "memSongs";
    }


    @GetMapping("/memSongsById/{id}")
    public String getSongById(@PathVariable String id, Model model) {
        Song song = songService.getSongById(id)
                .orElseThrow(() -> new RuntimeException("Song not found"));
        model.addAttribute("song", song);
        return "memSongsById";
    }



    @GetMapping("/memGenre")
    public String memGenre(Model model)
    {
        model.addAttribute("genres", genreService.getAllGenres());

        return "memGenre";
    }

    @GetMapping("/genre/{genre}")
    public String showSongsByGenre(
            @PathVariable String genre,
            Model model
    ) {
        List<Song> songs = songService.getSongsByGenre(genre);
        // Get songs matching the genre

        model.addAttribute("genre", genre);
        model.addAttribute("songs", songs);

        return "memGenreSongs"; // new template for song listing
    }


    @GetMapping("/memPlaylistView")
    public String memPlaylist_view(Model model)
    {
        return "playlists";
    }



    @GetMapping("/memFav")
    public String memFav(Model model)
    {
        return "memFav";
    }



    @GetMapping("/memSubscrip")
    public String memSubscription(Model model)
    {
        return "memSubscrip";
    }




    @GetMapping("/memConcerts")
    public String memConcerts(Model model)
    {
        model.addAttribute("concerts", concertService.getAllConcert());
        return "memConcerts";
    }

}
