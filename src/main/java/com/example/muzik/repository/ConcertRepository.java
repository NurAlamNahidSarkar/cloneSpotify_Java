package com.example.muzik.repository;

import com.example.muzik.model.Concert;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConcertRepository extends MongoRepository<Concert,String> {
}
