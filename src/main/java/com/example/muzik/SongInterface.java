package com.example.muzik;

import com.example.muzik.model.Song;

import java.util.List;

public interface SongInterface {

    List<Song> getSongsByAlbumId(String albumId);
    void assignSongToAlbum(String songId, String albumId);
}
