package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.CreateUserRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.service.UserServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ApiResponse<UserDto> createUser( @Valid @RequestBody CreateUserRequest request) {

        UserDto user = userServices.createUser(request);

        ApiResponse<UserDto> response = new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("User created successfully");
        response.setData(user);

        return response;
    }

    @GetMapping
    public ApiResponse<List<UserDto>> getUserList() {

        List<UserDto> users = this.userServices.getUserList();

        ApiResponse<List<UserDto>> response = new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("Users retrieved successfully");
        response.setData(users);

        return response;
    }

    @GetMapping("/{id}")
    public ApiResponse<UserDto> getUser(@PathVariable int id) {
        UserDto user = this.userServices.getUser(id);

        ApiResponse<UserDto> response = new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("User retrieved successfully");
        response.setData(user);

        return response;

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
         this.userServices.deleteUser(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

    @PutMapping("/{id}")
    public UserDto editUser(
            @PathVariable int id,
            @Valid @RequestBody UpdateUserRequest request) {
        return this.userServices.editUser(id, request);
    }
}
