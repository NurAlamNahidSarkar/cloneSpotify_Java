package com.example.muzik.service;


import com.example.muzik.model.User;
import com.example.muzik.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    public List<User> findAll()
    {
        return userRepository.findAll();
    }


    public User findByEmail(String email)
    {
        return userRepository.findByEmail(email).orElse(null);
    }

    public List<User> findByName(String name)
    {
        return userRepository.findAllByName(name);
    }

    public User create(User user)
    {
        return userRepository.save(user);
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }

}
