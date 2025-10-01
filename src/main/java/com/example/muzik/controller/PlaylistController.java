package com.example.muzik.controller;


import com.example.muzik.model.Song;
import com.example.muzik.model.User;
import com.example.muzik.service.PlaylistService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @GetMapping("/playlistsAdd-song")
    public String addSongToPlaylist(
            @RequestParam String songId,
            HttpServletRequest request,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        // Try Principal first, then fall back to session
        String userId = null;

        if (principal != null) {
            userId = principal.getName();
        } else {
            HttpSession session = request.getSession(false);
            if (session != null) {
                userId = (String) session.getAttribute("userId");
            }
        }

        if (userId == null) {
            redirectAttributes.addFlashAttribute("error", "Please login first");
            return "redirect:/login";
        }

        try {
            playlistService.addSongToUserPlaylist(userId, songId);
            redirectAttributes.addFlashAttribute("success", "Song added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add song: " + e.getMessage());
        }

        return "redirect:/playlists";
    }

    @GetMapping("/playlists")
    public String viewUserPlaylist(Principal principal, Model model)
    {
        List<Song> playlistSongs = playlistService.getUserPlaylistSongs(principal.getName());
        model.addAttribute("songs", playlistSongs);
        return "playlists";
    }


    @PostMapping("/removeFromPlaylist")
    public String removeFromPlaylist(
            @RequestParam("songId") String songId,
            Principal principal,  // Use Principal instead of @AuthenticationPrincipal
            RedirectAttributes redirectAttributes) {

        try {
            if (principal == null) {
                throw new RuntimeException("User not authenticated");
            }

            playlistService.removeSongFromPlaylist(principal.getName(), songId);
            redirectAttributes.addFlashAttribute("success", "Song removed successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/playlists";
    }






}
