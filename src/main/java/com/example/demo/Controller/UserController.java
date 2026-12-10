package com.example.demo.Controller;

import com.example.demo.Service.UserServices;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.UserRequest;


@RestController
@RequestMapping("/users")
public class UserController {

    private final  UserServices userServices;

    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }

    @PostMapping
    public UserRequest createUser(@RequestBody UserRequest request) {
        return this.userServices.createUser(request);
    }

    @GetMapping
    public String getUserList() {
        return this.userServices.getUserList();
    }

    @GetMapping("/{id}")
    public String getUser(@PathVariable int id) {
        return this.userServices.getUser(id);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        return this.userServices.deleteUser(id);
    }

    @PutMapping("/{id}")
    public String editUser(
            @PathVariable int id,
            @RequestBody UserRequest request) {
        return this.userServices.editUser(id, request);
    }
}
