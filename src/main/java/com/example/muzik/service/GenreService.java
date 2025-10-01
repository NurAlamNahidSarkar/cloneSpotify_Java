package com.example.muzik.service;


import com.example.muzik.model.Genre;
import com.example.muzik.repository.GenreRepository;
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
public class GenreService {

    private final GenreRepository genreRepository;
    private final String uploadDir;

    public GenreService(GenreRepository genreRepository,@Value("${app.upload.dir}") String uploadDir) {
        this.genreRepository = genreRepository;
        this.uploadDir = uploadDir;
    }

    public Genre create(String genreName, MultipartFile imageFile) throws IOException {

        String imageFileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();

        Path imagePath = Paths.get(uploadDir, imageFileName);

        Files.copy(imageFile.getInputStream(), imagePath);

        Genre genre = new Genre();
        genre.setGenreName(genreName);
        genre.setGenreImage(imageFileName);


        return genreRepository.save(genre);
    }

    public List<Genre> getAllGenres()
    {
        return genreRepository.findAll();
    }



}
