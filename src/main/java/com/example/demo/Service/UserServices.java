package com.example.demo.Service;

import com.example.demo.Repository.UserRepository;
import com.example.demo.dto.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServices {


    private final UserRepository userRepository;

    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public User createUser(User request) {
        return this.userRepository.save(request);
    }

    public List<User> getUserList() {
        return this.userRepository.findAll();
    }

    public User getUser(int id) {
        return this.userRepository.findById(id);
    }

    public boolean deleteUser(int id) {
        return this.userRepository.deleteById(id);
    }

    public User editUser(int id, User request) {
        return this.userRepository.update(id, request);
    }
}
