package com.anand.user.repository;

import com.anand.user.entity.Users;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.PageIterable;

@Repository
@Slf4j
public class UserRepository {

    private final DynamoDbTable<Users> userTable;

    UserRepository(DynamoDbEnhancedClient dynamoDbEnhancedClient) {
        this.userTable = dynamoDbEnhancedClient.table("Users", TableSchema.fromBean(Users.class));
    }

    public Users createUser(Users user) {
        log.info("Creating user: {}", user.getUserId());
        userTable.putItem(user);
        return user;
    }

    public Users getUserById(String userId) {
        log.info("Fetching user: {}", userId);
        return userTable.getItem(Users.builder().userId(userId).build());
    }

    public void updateUser(Users user) {
        log.info("Updating user: {}", user.getUserId());
        userTable.updateItem(user);
    }

    public void deleteUser(String userId) {
        log.info("Deleting user: {}", userId);
        userTable.deleteItem(Users.builder().userId(userId).build());
    }

    public PageIterable<Users> getAllUsers() {
        log.info("Fetching all users");
        return userTable.scan();
    }
}
