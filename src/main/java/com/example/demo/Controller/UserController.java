package com.example.demo.Controller;

import com.example.demo.Service.UserServices;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.User;

import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {

    private final UserServices userServices;

    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }

    @PostMapping
    public User createUser(@RequestBody User request) {
        return this.userServices.createUser(request);
    }

    @GetMapping
    public List<User> getUserList() {
        return this.userServices.getUserList();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable int id) {
        return this.userServices.getUser(id);
    }

    @DeleteMapping("/{id}")
    public boolean deleteUser(@PathVariable int id) {
        return this.userServices.deleteUser(id);
    }

    @PutMapping("/{id}")
    public User editUser(
            @PathVariable int id,
            @RequestBody User request) {
        return this.userServices.editUser(id, request);
    }
}
