package com.example.muzik.service;


import com.example.muzik.AlbumInterface;
import com.example.muzik.model.Album;
import com.example.muzik.model.Song;
import com.example.muzik.repository.AlbumRepository;
import com.example.muzik.repository.SongRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Service
public class AlbumService implements AlbumInterface {

    private final AlbumRepository albumRepository;
    private final SongRepository songRepository;
    private final String uploadDir;

    public AlbumService(AlbumRepository albumRepository, SongRepository songRepository, @Value("${app.upload.dir}") String uploadDir) {
        this.albumRepository = albumRepository;
        this.songRepository = songRepository;
        this.uploadDir = uploadDir;
    }


    public Album create(String albumName, List<String> songIds, MultipartFile albumImage) throws IOException
    {
        // Generate unique filenames
        String albumImageFileName = UUID.randomUUID() + "_" + albumImage.getOriginalFilename();

        // Save files to local storage
        Path albumImagePath = Paths.get(uploadDir, albumImageFileName);

        Files.copy(albumImage.getInputStream(), albumImagePath);


        Album album = new Album();
        album.setAlbumName(albumName);
        album.setSongIds(songIds);
        album.setAlbumImage(albumImageFileName);

        return albumRepository.save(album);

    }
    @Override
    public void addSongToAlbum(String albumId, String songId) {
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album not found"));

        // Initialize songIds if null (defensive programming)
        if (album.getSongIds() == null) {
            album.setSongIds(new ArrayList<>());
        }

        // Add songId if not already present
        if (!album.getSongIds().contains(songId)) {
            album.getSongIds().add(songId);
            albumRepository.save(album);
        }
    }

    public Album getAlbumWithSongs(String albumId) {
        Album album = albumRepository.findById(albumId).orElseThrow(() -> new RuntimeException("Album not found with id: " + albumId));

//        // Fetch complete song objects
//        List<Song> songs = songRepository.findAllById(album.getSongIds());
//        album.setSongs(songs); // Set the transient property

        if (album.getSongIds() != null) {
            List<Song> songs = songRepository.findAllById(album.getSongIds());
            album.setSongs(songs); // Make sure Album has this transient field
        }

        return album;
    }


    @Override
    public Album getAlbumById(String albumId) {
        return albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album not found"));
    }


    public List<Album> getAllAlbums() {
        return albumRepository.findAll();
    }


}
