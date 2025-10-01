package com.example.muzik.service;

import com.example.muzik.model.Artist;
import com.example.muzik.model.Genre;
import com.example.muzik.model.Song;
import com.example.muzik.repository.ArtistRepository;
import com.example.muzik.repository.GenreRepository;
import com.example.muzik.repository.SongRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class ArtistService {

    private final ArtistRepository artistRepository;
    private final GenreRepository genreRepository;
    private final SongRepository songRepository;
    private final String uploadDir;

    public ArtistService(ArtistRepository artistRepository, GenreRepository genreRepository, SongRepository songRepository,@Value("${app.upload.dir}") String uploadDir) {
        this.artistRepository = artistRepository;
        this.genreRepository = genreRepository;
        this.songRepository = songRepository;
        this.uploadDir = uploadDir;
    }

    public Artist create(String artistName ,String artistBio,String artistCountry ,MultipartFile imageFile) throws IOException {
        String imageFileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();

        Path imagePath = Paths.get(uploadDir, imageFileName);

        Files.copy(imageFile.getInputStream(), imagePath);



        Artist artist = new Artist();
        artist.setName(artistName);
        artist.setArtistBio(artistBio);
        artist.setArtistCountry(artistCountry);

        return artistRepository.save(artist);
    }


    public List<Artist> getAllArtists()
    {
        return artistRepository.findAll();
    }





}
