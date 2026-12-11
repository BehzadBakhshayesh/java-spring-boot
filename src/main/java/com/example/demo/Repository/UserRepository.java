package com.example.demo.Repository;

import com.example.demo.dto.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();


    public User save(User user) {
        users.add(user);
        return user;
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {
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
    public User update(int id, User request) {
        if (id < 0 || id >= users.size()) {
            return null;
        }
        users.set(id, request);
        return request;
    }
}
