package com.example.muzik.controller;


import com.example.muzik.dto.Search;
import com.example.muzik.model.Song;
import com.example.muzik.service.SongService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.List;

@Controller
public class SongController {

    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }


    @GetMapping("/songCreate")
    public String songCreate(Model model) {
        model.addAttribute("song", new Song());
        return "songCreate";
    }



    @PostMapping("/songCreate")
    public String songSave(
            @RequestParam String title,
            @RequestParam String artistName,
            @RequestParam MultipartFile artistImageFile,
            @RequestParam String duration,
            @RequestParam String category,
            @RequestParam MultipartFile imageFile,
            @RequestParam MultipartFile audioFile,
            Model model) throws IOException {

        songService.create(title,artistName,artistImageFile,duration,category,imageFile,audioFile);
        return "redirect:/songList";
    }


    @GetMapping("/songList")
    public String songList(Model model) {
        model.addAttribute("songs", songService.getAllSongs());
        return "songList";
    }



    @GetMapping("/songList/delete/{id}") // or @PostMapping with hidden _method=DELETE
    public String deleteSong(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            songService.deleteSong(id);
            redirectAttributes.addFlashAttribute("successMessage", "Song deleted successfully!");
            return "redirect:/songList"; // Redirect back to the user list
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to delete Song: " + e.getMessage());
            return "redirect:/songList";
        }
    }


    @GetMapping("/songs/search")
    public String searchSongs(
            @RequestParam(required = false) String title,
            Model model
    ) {
        List<Song> songs = songService.searchByTitle(title);
        model.addAttribute("songs", songs);
        model.addAttribute("searchQuery", title);
        return "songs/list"; // your Thymeleaf template
    }





}
