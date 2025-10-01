package com.example.muzik;

import com.example.muzik.model.Album;

public interface AlbumInterface {

    Album getAlbumWithSongs(String albumId);

    Album getAlbumById(String albumId);
    void addSongToAlbum(String albumId, String songId);
}
