package com.anand.user.config;

import com.anand.user.Property.DynamoDB;
import com.anand.user.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

import java.net.URI;

@Configuration
@RequiredArgsConstructor
public class DynamoDbClientConfig {

    private final DynamoDB dynamoDB;

    @Bean
    DynamoDbEnhancedClient dynamoDbEnhancedClient() {
        DynamoDbClient dbClient = DynamoDbClient.builder()
                .credentialsProvider(() -> software.amazon.awssdk.auth.credentials.AwsBasicCredentials
                        .create(dynamoDB.getAccessKey(), dynamoDB.getSecretKey()))
                .region(software.amazon.awssdk.regions.Region.of(dynamoDB.getRegion()))
                .endpointOverride(URI.create(dynamoDB.getEndpoint()))
                .build();

        return DynamoDbEnhancedClient.builder()
                .dynamoDbClient(dbClient)
                .build();
    }
}
