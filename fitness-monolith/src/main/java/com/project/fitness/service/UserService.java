package com.project.fitness.service;

import com.project.fitness.Models.User;
import com.project.fitness.dto.RegisterRequest;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse register(RegisterRequest request) {
        User user = User.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(request.getPassword()).build();

        User savedUser = userRepository.save(user);
        return mapToUserResponse(savedUser);
    }

    private UserResponse mapToUserResponse(User savedUser) {
        UserResponse userResponse = UserResponse.builder().
                id(savedUser.getId()).
                email(savedUser.getEmail()).
                firstName(savedUser.getFirstName()).
                lastName(savedUser.getLastName()).
                createdAt(savedUser.getCreatedAt()).
                updatedAt(savedUser.getUpdatedAt()).build();

        return userResponse;
    }

}
