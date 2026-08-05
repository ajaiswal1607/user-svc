package com.anand.user.endpoint;

import com.anand.user.model.UserRequest;
import com.anand.user.model.UserResponse;
import com.anand.user.service.IUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.*;
import reactor.core.publisher.Mono;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class UserEndpointHandler {

    private final IUserService userService;

    Mono<ServerResponse> createUser(ServerRequest request) {
        log.info("Create user request received");
        return request.bodyToMono(UserRequest.class)
                .flatMap(userRequest -> userService.createUser(userRequest)
                        .flatMap(response -> ServerResponse.status(HttpStatus.CREATED)
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(response))
                        .onErrorResume(e -> {
                            log.error("Error creating user", e);
                            return ServerResponse.badRequest().build();
                        }))
                .onErrorResume(e -> {
                    log.error("Error parsing request body", e);
                    return ServerResponse.badRequest().build();
                });
    }

    Mono<ServerResponse> getUserById(ServerRequest request) {
        String userId = request.pathVariable("userId");
        log.info("Fetch user request received for id: {}", userId);
        return userService.getUserById(userId)
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response))
                .onErrorResume(e -> {
                    log.error("Error fetching user", e);
                    return ServerResponse.notFound().build();
                });
    }

    Mono<ServerResponse> getAllUsers(ServerRequest request) {
        log.info("Fetch all users request received");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(userService.getAllUsers()
                        .doOnError(e -> log.error("Error fetching users", e)), UserResponse.class);
    }

    Mono<ServerResponse> updateUser(ServerRequest request) {
        String userId = request.pathVariable("userId");
        log.info("Update user request received for id: {}", userId);
        return request.bodyToMono(UserRequest.class)
                .flatMap(userRequest -> userService.updateUser(userId, userRequest)
                        .flatMap(response -> ServerResponse.ok()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(response))
                        .onErrorResume(e -> {
                            log.error("Error updating user", e);
                            return ServerResponse.notFound().build();
                        }))
                .onErrorResume(e -> {
                    log.error("Error parsing request body", e);
                    return ServerResponse.badRequest().build();
                });
    }

    Mono<ServerResponse> deleteUser(ServerRequest request) {
        String userId = request.pathVariable("userId");
        log.info("Delete user request received for id: {}", userId);
        return userService.deleteUser(userId)
                .flatMap(v -> ServerResponse.noContent().build())
                .onErrorResume(e -> {
                    log.error("Error deleting user", e);
                    return ServerResponse.notFound().build();
                });
    }
}

