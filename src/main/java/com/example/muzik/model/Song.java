package com.example.muzik.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;


public class Song {

    @Id
    private String id;
    private String title;
    private String artistName;
    private String artistImage;
    private String imagePath;  // Store actual image bytes
    private String duration;
    private String  audioPath;
    private String category;
    private String albumId;

    private Artist artist;

    public String getAlbumName() {
        return albumName;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }

    @Transient
    private String albumName;



    public Song()
    {

    }


    public Song(String id, String title, String artistName, String artistImage, String imagePath, String duration, String audioPath, String category, String albumId) {
        this.id = id;
        this.title = title;
        this.artistName = artistName;
        this.artistImage = artistImage;
        this.imagePath = imagePath;
        this.duration = duration;
        this.audioPath = audioPath;
        this.category = category;
        this.albumId = albumId;
    }

    public String getAlbumId() {
        return albumId;
    }

    public void setAlbumId(String albumId) {
        this.albumId = albumId;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public String getArtistImage() {
        return artistImage;
    }

    public void setArtistImage(String artistImage) {
        this.artistImage = artistImage;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getAudioPath() {
        return audioPath;
    }

    public void setAudioPath(String audioPath) {
        this.audioPath = audioPath;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
