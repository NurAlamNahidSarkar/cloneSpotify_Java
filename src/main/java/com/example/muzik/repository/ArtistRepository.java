package com.example.muzik.repository;


import com.example.muzik.model.Artist;
import com.example.muzik.model.Song;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArtistRepository extends MongoRepository<Artist, String>  {



}
