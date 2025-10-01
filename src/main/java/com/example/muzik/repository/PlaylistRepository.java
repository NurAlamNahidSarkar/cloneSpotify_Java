package com.example.muzik.repository;


import com.example.muzik.model.Playlist;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlaylistRepository extends MongoRepository<Playlist,String> {
    Optional<Playlist> findByUserId(String userId);
    //Optional<Playlist> findByUsername(String username);



}
