package com.example.muzik.repository;

import com.example.muzik.model.Song;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends MongoRepository<Song, String> {

    List<Song> findByCategoryIgnoreCase(String category);

    List<Song> findByArtistName(String artistName);


    List<Song> findByAlbumId(String albumId);

    List<Song> findByTitleContainingIgnoreCase(String title);



}
