package com.anand.user.service;

import com.anand.user.entity.Users;
import com.anand.user.model.UserRequest;
import com.anand.user.model.UserResponse;
import com.anand.user.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

import static com.anand.user.model.UserResponse.*;

@Service("userService")
@Slf4j
public class UserService implements IUserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Mono<UserResponse> createUser(UserRequest userRequest) {
        return Mono.defer(() -> {
            String userId = UUID.randomUUID().toString();
            Users userEntity = Users.builder()
                    .userId(userId)
                    .firstName(userRequest.getFirstName())
                    .lastName(userRequest.getLastName())
                    .email(userRequest.getEmail())
                    .phone(userRequest.getPhone())
                    .build();
            Users createdUser = userRepository.createUser(userEntity);
            return Mono.just(convertToResponse(createdUser, "User created successfully"));
        });
    }

    @Override
    public Mono<UserResponse> getUserById(String userId) {
        return Mono.defer(() -> {
            Users user = userRepository.getUserById(userId);
            if (user == null) {
                return Mono.error(new RuntimeException("User not found with id: " + userId));
            }
            return Mono.just(convertToResponse(user, null));
        });
    }

    @Override
    public Mono<UserResponse> updateUser(String userId, UserRequest userRequest) {
        return Mono.defer(() -> {
            Users user = userRepository.getUserById(userId);
            if (user == null) {
                return Mono.error(new RuntimeException("User not found with id: " + userId));
            }
            user.setFirstName(userRequest.getFirstName());
            user.setLastName(userRequest.getLastName());
            user.setEmail(userRequest.getEmail());
            user.setPhone(userRequest.getPhone());
            userRepository.updateUser(user);
            return Mono.just(convertToResponse(user, "User updated successfully"));
        });
    }

    @Override
    public Mono<Void> deleteUser(String userId) {
        return Mono.defer(() -> {
            Users user = userRepository.getUserById(userId);
            if (user == null) {
                return Mono.error(new RuntimeException("User not found with id: " + userId));
            }
            userRepository.deleteUser(userId);
            return Mono.empty();
        });
    }

    @Override
    public Flux<UserResponse> getAllUsers() {
        return Flux.defer(() -> {
            var users = userRepository.getAllUsers();
            return Flux.fromIterable(users)
                    .flatMap(page -> Flux.fromIterable(page.items()))
                    .map(this::convertToResponse);
        });
    }

    private UserResponse convertToResponse(Users user) {
        return convertToResponse(user, null);
    }

    private UserResponse convertToResponse(Users user, String message) {
        return builder()
                .userId(user.getUserId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .message(message)
                .build();
    }
}
