package com.anand.user.endpoint;

import com.anand.user.entity.Users;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.*;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;


@Configuration
@RequiredArgsConstructor
@Slf4j
public class UserRouter {

    private final UserEndpointHandler userEndpoint;

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/users",
                    method = RequestMethod.GET,
                    beanClass = UserEndpointHandler.class,
                    beanMethod = "getAllUsers",
                    operation = @Operation(
                            operationId = "getAllUsers",
                            summary = "Get all users",
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Successfully retrieved users",
                                            content = @Content(schema = @Schema(implementation = Users.class))
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/users/{userId}",
                    method = RequestMethod.GET,
                    beanClass = UserEndpointHandler.class,
                    beanMethod = "getUserById",
                    operation = @Operation(
                            operationId = "getUserById",
                            summary = "Get user by ID",
                            parameters = {
                                    @Parameter(name = "userId", in = ParameterIn.PATH, description = "The User ID")
                            },
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "User found"),
                                    @ApiResponse(responseCode = "404", description = "User not found")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/users",
                    method = RequestMethod.POST,
                    beanClass = UserEndpointHandler.class,
                    beanMethod = "createUser",
                    operation = @Operation(
                            operationId = "createUser",
                            summary = "Create a new user",
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = Users.class))
                            ),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "User successfully created")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> userRoutes() {
        return RouterFunctions
                .route(RequestPredicates.POST("/users")
                        .and(RequestPredicates.accept(MediaType.APPLICATION_JSON)), userEndpoint::createUser)
                .andRoute(RequestPredicates.GET("/users/{userId}"), userEndpoint::getUserById)
                .andRoute(RequestPredicates.GET("/users"), userEndpoint::getAllUsers)
                .andRoute(RequestPredicates.PUT("/users/{userId}")
                        .and(RequestPredicates.accept(MediaType.APPLICATION_JSON)), userEndpoint::updateUser)
                .andRoute(RequestPredicates.DELETE("/users/{userId}"), userEndpoint::deleteUser);
    }
}

