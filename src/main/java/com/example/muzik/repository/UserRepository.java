package com.example.muzik.repository;

import com.example.muzik.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    List<User> findAllByName(String name);

    Optional<User> findByEmail(String email);

    Optional<User> findByEmailAndPassword(String email, String password);


}
