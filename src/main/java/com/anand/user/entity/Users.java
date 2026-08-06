package com.anand.user.entity;

import lombok.*;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@Setter
@DynamoDbBean
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Users {

    private String userId;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String creationDate;

    @DynamoDbPartitionKey
    @DynamoDbAttribute("UserId")
    public String getUserId() {
        return userId;
    }

    @DynamoDbAttribute("FirstName")
    @DynamoDbSecondaryPartitionKey(indexNames = "FirstNameIndex")
    public String getFirstName() {
        return firstName;
    }

    @DynamoDbAttribute("LastName")
    public String getLastName() {
        return lastName;
    }

    @DynamoDbAttribute("Email")
    public String getEmail() {
        return email;
    }

    @DynamoDbAttribute("Phone")
    @DynamoDbSecondaryPartitionKey(indexNames = "PhoneIndex")
    public String getPhone() {
        return phone;
    }

    @DynamoDbAttribute("CreationDate")
    @DynamoDbSortKey
    public String getCreationDate() {
        return creationDate;
    }

}
