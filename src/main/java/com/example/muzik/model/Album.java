package com.example.muzik.model;


import org.springframework.data.annotation.Id;

import java.util.ArrayList;
import java.util.List;

public class Album {

    @Id
    private String id;
    private String albumName;
    private String albumImage;

    private List<String> songIds = new ArrayList<>();

    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }

    private List<Song> songs;


    public Album() {

    }

    public Album(String id, String albumName, String albumImage, List<String> songIds) {
        this.id = id;
        this.albumName = albumName;
        this.albumImage = albumImage;
        this.songIds = songIds;
    }

    public List<String> getSongIds() {
        return songIds;
    }

    public void setSongIds(List<String> songIds) {
        this.songIds = songIds;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAlbumName() {
        return albumName;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }

    public String getAlbumImage() {
        return albumImage;
    }

    public void setAlbumImage(String albumImage) {
        this.albumImage = albumImage;
    }

}
