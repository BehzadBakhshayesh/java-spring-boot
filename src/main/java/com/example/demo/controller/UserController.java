package com.example.demo.controller;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.service.UserServices;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.UserDto;
import jakarta.validation.Valid;

import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {

    private final UserServices userServices;

    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }

    @PostMapping
    public UserDto createUser(@Valid @RequestBody CreateUserRequest request) {
        return this.userServices.createUser(request);
    }
    @GetMapping
    public List<UserDto> getUserList() {
        return this.userServices.getUserList();
    }

    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable int id) {
        return this.userServices.getUser(id);
    }

    @DeleteMapping("/{id}")
    public boolean deleteUser(@PathVariable int id) {
        return this.userServices.deleteUser(id);
    }

    @PutMapping("/{id}")
    public UserDto editUser(
            @PathVariable int id,
            @Valid @RequestBody UpdateUserRequest request) {
        return this.userServices.editUser(id, request);
    }
}
