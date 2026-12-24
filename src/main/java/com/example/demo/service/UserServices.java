
package com.example.demo.service;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.entity.UserEntity;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.UserRepository;
import com.example.demo.dto.UserDto;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;


@Service
public class UserServices {
    private final UserRepository userRepository;

    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    private UserDto toDto(UserEntity entity) {
        UserDto dto = new UserDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());

        return dto;
    }

    private UserEntity findUserById(int id){
        return this.userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    @Transactional
    public UserDto createUser(CreateUserRequest request) {
        UserEntity entity = new UserEntity();
        entity.setName(request.getName());
        entity.setEmail(request.getEmail());

        UserEntity savedEntity = this.userRepository.save(entity);

        return toDto(savedEntity);
    }
    @Transactional(readOnly = true)
    public Page<UserDto> getUsers(String search, Pageable pageable) {

        if (search == null || search.isBlank()) {
            return this.userRepository.findAll(pageable)
                    .map(this::toDto);
        }

        search = search.trim();

        return this.userRepository
                .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        search,
                        search,
                        pageable
                )
                .map(this::toDto);
    }

    @Transactional(readOnly = true)
    public UserDto getUser(int id) {
        UserEntity user = this.findUserById(id);
        return toDto(user);
    }
    @Transactional
    public void deleteUser(int id) {

        UserEntity user = this.findUserById(id);

        this.userRepository.delete(user);
    }
    @Transactional
    public UserDto editUser(int id, UpdateUserRequest request) {

        UserEntity user = this.findUserById(id);

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        UserEntity updated = this.userRepository.save(user);
        return toDto(updated);


    }


}
