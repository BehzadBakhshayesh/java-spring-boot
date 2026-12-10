package com.example.demo.Repository;

import com.example.demo.dto.UserRequest;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    private final List<UserRequest> users = new ArrayList<>();


    public UserRequest save(UserRequest user) {
        users.add(user);
        return user;
    }

    public List<UserRequest> findAll() {
        return users;
    }

    public String findById(int id) {
        return "user " + id;
    }


}
