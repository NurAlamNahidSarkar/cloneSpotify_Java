package com.example.muzik.controller;


import com.example.muzik.model.Album;
import com.example.muzik.model.Song;
import com.example.muzik.service.AlbumService;
import com.example.muzik.service.SongService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class AlbumController {

    private final AlbumService albumService;
    private final SongService songService;

    public AlbumController(AlbumService albumService, SongService songService) {
        this.albumService = albumService;
        this.songService = songService;
    }
    //ok

    @GetMapping("/albumCreate")
    public String albumCreate(Model model)
    {
        model.addAttribute("album", new Album());
        return "albumCreate";
    }


    @PostMapping("/albumCreate")
    public String songSave(
            @RequestParam String albumName,
            @RequestParam(required = false) List<String> songIds,
            @RequestParam MultipartFile albumImageFile,
            Model model) throws IOException {

        if (songIds == null) {
            songIds = new ArrayList<>(); // Initialize empty list if null
        }
        albumService.create(albumName,songIds,albumImageFile);
        return "redirect:/albumList";
    }

    @GetMapping("/albumList")
    public String albumList(Model model)
    {
        model.addAttribute("albums", albumService.getAllAlbums());
        return "albumList";
    }



    @GetMapping("/album/{albumId}/songs")
    public String viewAlbumSongs(@PathVariable String albumId, Model model) {
        Album album = albumService.getAlbumWithSongs(albumId);
        model.addAttribute("album", album);
        model.addAttribute("songs", album.getSongs()); // Or use songService.getSongsByAlbumId()
        return "albumSongs";
    }












}
