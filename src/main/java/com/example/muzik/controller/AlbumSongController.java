package com.example.muzik.controller;

import com.example.muzik.dto.AlbumSongAssignmentDto;
import com.example.muzik.model.Album;
import com.example.muzik.model.Song;
import com.example.muzik.service.AlbumService;
import com.example.muzik.service.SongService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class AlbumSongController {

    private final SongService songService;
    private final AlbumService albumService;

    public AlbumSongController(SongService songService, AlbumService albumService) {
        this.songService = songService;
        this.albumService = albumService;
    }

    // constructor injection

    @GetMapping("/albumAssignSongs")
    public String albumAssignSongs(Model model) {
        List<Song> songList = songService.getAllSongs();
        List<Album> albumList = albumService.getAllAlbums();
        model.addAttribute("songList", songList);
        model.addAttribute("albumList", albumList);
        model.addAttribute("assignmentDto", new AlbumSongAssignmentDto());
        return "albumAssignSongs";
    }

    @PostMapping("/assignSongToAlbum")
    public String assignSongToAlbum(@ModelAttribute AlbumSongAssignmentDto assignmentDto) {
        albumService.addSongToAlbum(assignmentDto.getAlbumId(), assignmentDto.getSongId());
        songService.assignSongToAlbum(assignmentDto.getSongId(), assignmentDto.getAlbumId());
        return "redirect:/albumAssignSongs";
    }


}