package com.example.muzik.service;

import com.example.muzik.model.Playlist;
import com.example.muzik.repository.PlaylistRepository;
import com.example.muzik.repository.SongRepository;
import com.example.muzik.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import com.example.muzik.model.Song;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class PlaylistService {

    private final UserRepository userRepository;
    private final PlaylistRepository playlistRepository;

    private final SongRepository songRepository;

    public PlaylistService(UserRepository userRepository, PlaylistRepository playlistRepository, SongRepository songRepository) {
        this.userRepository = userRepository;
        this.playlistRepository = playlistRepository;
        this.songRepository = songRepository;
    }

    public Playlist getOrCreateUserPlaylist(String userId) {
        return playlistRepository.findByUserId(userId)
                .orElseGet(() -> {
                    // Generate a new ID for the playlist
                    String newId = new ObjectId().toString();

                    // Create new playlist with empty song list
                    Playlist newPlaylist = new Playlist(
                            newId,       // id
                            userId,      // userId
                            new ArrayList<>()  // empty songIds list
                    );

                    return playlistRepository.save(newPlaylist);
                });
    }

    public void addSongToUserPlaylist(String userId, String songId) {
        // Verify song exists
        songRepository.findById(songId)
                .orElseThrow(() -> new IllegalArgumentException("Song not found"));

        Playlist playlist = getOrCreateUserPlaylist(userId);

        if (!playlist.getSongIds().contains(songId)) {
            playlist.getSongIds().add(songId);
            playlistRepository.save(playlist);
        }
    }

    public List<Song> getUserPlaylistSongs(String userId) {
        Playlist playlist = playlistRepository.findByUserId(userId)
                .orElse(new Playlist(new ObjectId().toString(), userId, new ArrayList<>()));

        System.out.println("DEBUG: Playlist song IDs: " + playlist.getSongIds());

        List<Song> songs = songRepository.findAllById(playlist.getSongIds());
        System.out.println("DEBUG: Found songs: " + songs);

        return songs;
    }

    @Transactional
    public void removeSongFromPlaylist(String userId, String songId) {
        Playlist playlist = playlistRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));

        playlist.getSongIds().remove(songId);
        playlistRepository.save(playlist);
    }

}
