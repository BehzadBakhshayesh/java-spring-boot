package com.example.demo.Service;

import com.example.demo.Repository.UserRepository;
import com.example.demo.dto.UserRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServices {


    private final UserRepository userRepository;

    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public UserRequest createUser(UserRequest request) {
        return this.userRepository.save(request);
    }

    public List<UserRequest> getUserList() {
        return this.userRepository.findAll();
    }

    public UserRequest getUser(int id) {
        return this.userRepository.findById(id);
    }

    public boolean deleteUser(int id) {
        return this.userRepository.deleteById(id);
    }

    public UserRequest editUser(int id, UserRequest request) {
        return this.userRepository.update(id, request);
    }
}
