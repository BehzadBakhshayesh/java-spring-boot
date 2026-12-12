
package com.example.demo.service;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.entity.UserEntity;
import com.example.demo.repository.UserRepository;
import com.example.demo.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServices {
    private final UserRepository userRepository;

    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private UserEntity toEntity(UserDto dto) {
        UserEntity entity = new UserEntity();
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        return entity;
    }

    private UserDto toDto(UserEntity entity) {
        UserDto dto = new UserDto();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());

        System.out.println("Entity ID: " + entity.getId());
        System.out.println("DTO ID: " + dto.getId());

        return dto;
    }

    public UserDto createUser(CreateUserRequest request) {
        UserEntity entity = new UserEntity();
        entity.setName(request.getName());
        entity.setEmail(request.getEmail());

        UserEntity savedEntity = userRepository.save(entity);

        return toDto(savedEntity);
    }

    public List<UserDto> getUserList() {
        return userRepository.findAll()
                .stream()
                .map(user -> this.toDto(user))
                .toList();
    }

    public UserDto getUser(int id) {
        return userRepository.findById(id)
                .map(user -> this.toDto(user))
                .orElse(null);
    }

    public boolean deleteUser(int id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    public UserDto editUser(int id, UserDto request) {
        return userRepository.findById(id).map(user -> {
                    user.setName(request.getName());
                    user.setEmail(request.getEmail());
                    UserEntity updated = userRepository.save(user);
                    return toDto(updated);
                })
                .orElse(null);
    }
}
