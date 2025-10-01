package com.example.muzik.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;

import java.util.List;

public class Artist {

    @Id
    private String id;
    private String name;
    private String artistImage;
    private String artistBio;
    private String artistCountry;



    public Artist() {

    }

    public Artist(String id, String name, String artistImage, String artistBio, String artistCountry) {
        this.id = id;
        this.name = name;
        this.artistImage = artistImage;
        this.artistBio = artistBio;
        this.artistCountry = artistCountry;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getArtistImage() {
        return artistImage;
    }

    public void setArtistImage(String artistImage) {
        this.artistImage = artistImage;
    }

    public String getArtistBio() {
        return artistBio;
    }

    public void setArtistBio(String artistBio) {
        this.artistBio = artistBio;
    }

    public String getArtistCountry() {
        return artistCountry;
    }

    public void setArtistCountry(String artistCountry) {
        this.artistCountry = artistCountry;
    }
}
