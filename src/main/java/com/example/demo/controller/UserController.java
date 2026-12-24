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
import com.example.demo.dto.ErrorResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;



@RestController
@RequestMapping("/users")
public class UserController {

    private final UserServices userServices;

    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }


    @PostMapping
    public ResponseEntity<ApiResponse<UserDto>> createUser(@Valid @RequestBody CreateUserRequest request) {

        UserDto user = userServices.createUser(request);

        ApiResponse<UserDto> response = new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("User created successfully");
        response.setData(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ApiResponse<Page<UserDto>> getUserList(
            @RequestParam(required = false) String search,
            Pageable pageable
    ) {

        Page<UserDto> users = this.userServices.getUsers(search, pageable);

        ApiResponse<Page<UserDto>> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setMessage("Users retrieved successfully");
        response.setData(users);

        return response;
    }

    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "User retrieved successfully",
                    useReturnTypeSchema = true
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "User not found",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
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
    public ApiResponse<UserDto> editUser(
            @PathVariable int id,
            @Valid @RequestBody UpdateUserRequest request) {

        ApiResponse<UserDto> response = new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("User updated successfully");
        response.setData(this.userServices.editUser(id, request));

        return response;
    }
}
