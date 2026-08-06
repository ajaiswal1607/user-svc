package com.anand.user.service;

import com.anand.user.model.UserRequest;
import com.anand.user.model.UserResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IUserService {
    Mono<UserResponse> createUser(UserRequest userRequest);
    Mono<UserResponse> getUserById(String userId);
    Mono<UserResponse> updateUser(String userId, UserRequest userRequest);
    Mono<Void> deleteUser(String userId);
    Flux<UserResponse> getAllUsers();
}
