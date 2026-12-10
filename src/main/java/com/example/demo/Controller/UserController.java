package com.example.demo.Controller;

import com.example.demo.Service.UserServices;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private UserServices userServices;

    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }

    @PostMapping("/users")
    public String createUser(@RequestBody String name) {
        return this.userServices.createUser(name);
    }

    @GetMapping("/users")
    public String getUserList() {
        return this.userServices.getUserList();
    }

    @GetMapping("/users/{id}")
    public String getUser(@PathVariable int id) {
        return this.userServices.getUser(id);
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable int id) {
        return this.userServices.deleteUser(id);
    }

    @PutMapping("/users/{id}")
    public String editUser(@PathVariable int id) {
        return this.userServices.editUser(id);
    }
}
