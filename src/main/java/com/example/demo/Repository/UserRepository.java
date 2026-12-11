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

    public UserRequest findById(int id) {
        if (id < 0 || id >= users.size()) {
            return null;
        }
        return users.get(id);
    }

    public boolean deleteById(int id) {
        if (id < 0 || id >= users.size()) {
            return false;
        }
        users.remove(id);
        return true;
    }
    public UserRequest update(int id, UserRequest request) {
        if (id < 0 || id >= users.size()) {
            return null;
        }
        users.set(id, request);
        return request;
    }
}
