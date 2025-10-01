package com.example.muzik.service;


import com.example.muzik.SongInterface;
import com.example.muzik.dto.Search;
import com.example.muzik.model.Song;
import com.example.muzik.repository.AlbumRepository;
import com.example.muzik.repository.SongRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.stream.Collectors;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class SongService implements SongInterface {

    private final SongRepository songRepository;
    private final AlbumRepository albumRepository;

    private final String uploadDir;

    public SongService(SongRepository songRepository, AlbumRepository albumRepository, @Value("${app.upload.dir}") String uploadDir) {
        this.songRepository = songRepository;
        this.albumRepository = albumRepository;
        this.uploadDir = uploadDir;
    }

    public Song create(String title, String artistName,MultipartFile artistImageFile,String duration , String category,MultipartFile imageFile, MultipartFile audioFile) throws IOException
    {
        // Generate unique filenames
        String imageFileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
        //String artistImageFileName = UUID.randomUUID() + "_" + artistImageFile.getOriginalFilename();
        String audioFileName = UUID.randomUUID() + "_" + audioFile.getOriginalFilename();

        // Save files to local storage
        Path imagePath = Paths.get(uploadDir, imageFileName);
        //Path artistImagePath = Paths.get(uploadDir, artistImageFileName);
        Path audioPath = Paths.get(uploadDir, audioFileName);

        Files.copy(imageFile.getInputStream(), imagePath);
        //Files.copy(artistImageFile.getInputStream(), artistImagePath);
        Files.copy(audioFile.getInputStream(), audioPath);

        List<Song> existingSongs = songRepository.findByArtistName(artistName);
        String artistImageFileName;

        if (existingSongs.isEmpty()) {
            // No songs with this artist exist, save new artist image
            artistImageFileName = UUID.randomUUID() + "_" + artistImageFile.getOriginalFilename();
            Path artistImagePath = Paths.get(uploadDir, artistImageFileName);
            Files.copy(artistImageFile.getInputStream(), artistImagePath);
        } else {
            // Use existing artist image from the first song with this artist name
            artistImageFileName = existingSongs.get(0).getArtistImage();
        }


        // Create and save song metadata
        Song song = new Song();
        song.setTitle(title);
        song.setArtistName(artistName);
        song.setArtistImage(artistImageFileName);
        song.setDuration(duration);
        song.setCategory(category);
        song.setImagePath(imageFileName);
        song.setAudioPath(audioFileName);

        return songRepository.save(song);
    }



    public Map<String, Song> getUniqueArtistsWithLatestImage() {
        List<Song> allSongs = songRepository.findAll();
        Map<String, Song> artistMap = new LinkedHashMap<>();

        // Group by artist name, keeping the first occurrence (or you can customize this logic)
        for (Song song : allSongs) {
            artistMap.putIfAbsent(song.getArtistName(), song);
        }

        return artistMap;
    }



    public List<Song> getSongsByArtist(String artistName) {
        return songRepository.findByArtistName(artistName);
    }


    public List<Song> getAllSongs()
    {
        return songRepository.findAll();
    }


    public Optional<Song> getSongById(String id) {
        return songRepository.findById(id);
    }

    public List<Song> getSongsByCategory(String category) {
        return songRepository.findByCategoryIgnoreCase(category);
    }

    public List<Song> getSongsByGenre(String genre) {
        // Business logic (e.g., validation, transformations) goes here
        return songRepository.findByCategoryIgnoreCase(genre);
    }


    @Override
    public List<Song> getSongsByAlbumId(String albumId) {
        return songRepository.findByAlbumId(albumId);
    }


    @Override
    public void assignSongToAlbum(String songId, String albumId) {
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song not found"));

        song.setAlbumId(albumId);
        songRepository.save(song);
    }

    public void deleteSong(String id) {
        songRepository.deleteById(id);
    }


    public List<Song> searchByTitle(String title) {
        if (title == null || title.isBlank()) {
            return getAllSongs(); // or return Collections.emptyList()
        }

        return getAllSongs().stream()
                .filter(song -> song.getTitle().toLowerCase()
                        .contains(title.toLowerCase()))
                .toList();
    }




}
