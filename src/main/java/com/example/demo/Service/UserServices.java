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

    public String getUser(int id) {
        return this.userRepository.findById(id);
    }

    public String deleteUser(int id) {
        return "delete " + id;
    }

    public UserRequest editUser(int id, UserRequest request) {
        return request;
    }
}
