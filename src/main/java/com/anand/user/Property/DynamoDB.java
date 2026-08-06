package com.anand.user.Property;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "aws.dynamodb")
public class DynamoDB {

    @NonNull
    private String tableName;

    @NonNull
    private String endpoint;

    @NonNull
    private String accessKey;

    @NonNull
    private String secretKey;

    @NonNull
    private String region;

    public DynamoDB(@NonNull String tableName, @NonNull String endpoint, @NonNull String accessKey, @NonNull String secretKey, @NonNull String region) {
        this.tableName = tableName;
        this.endpoint = endpoint;
        this.accessKey = accessKey;
        this.secretKey = secretKey;
        this.region = region;
    }
}
