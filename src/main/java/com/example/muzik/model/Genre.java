package com.example.muzik.model;

import org.springframework.data.annotation.Id;

import java.util.List;

public class Genre {

    @Id
    private String id;
    private String genreName;
    private String genreImage;


    private List<Song> songs;

    public Genre() {

    }


    public Genre(String id, String genreName, List<Song> songs,String genreImage) {
        this.id = id;
        this.genreName = genreName;
        this.songs = songs;
        this.genreImage = genreImage;
    }

    public String getGenreImage() {
        return genreImage;
    }

    public void setGenreImage(String genreImage) {
        this.genreImage = genreImage;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


    public String getGenreName() {
        return genreName;
    }

    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }
}
