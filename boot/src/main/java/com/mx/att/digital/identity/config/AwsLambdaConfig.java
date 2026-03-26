package com.mx.att.digital.identity.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.lambda.LambdaClient;
import software.amazon.awssdk.services.lambda.LambdaClientBuilder;

import java.net.URI;

/**
 * Spring configuration class that builds the AWS credentials provider and the Lambda client used
 * by the application.
 */
@Configuration
public class AwsLambdaConfig {

    /**
     * Builds the AWS credentials provider used by the Lambda client.
     *
     * @param provider  configured credentials provider strategy
     * @param accessKey access key used when the static provider is selected
     * @param secretKey secret key used when the static provider is selected
     * @return the credentials provider resolved from the application configuration
     */
    @Bean
    public AwsCredentialsProvider awsCredentialsProvider(
            @Value("${aws.credentials.provider:default}") String provider,
            @Value("${aws.credentials.access-key:}") String accessKey,
            @Value("${aws.credentials.secret-key:}") String secretKey
    ) {
        if ("static".equalsIgnoreCase(provider)) {
            return StaticCredentialsProvider.create(
                    AwsBasicCredentials.create(accessKey, secretKey)
            );
        }
        return DefaultCredentialsProvider.create();
    }

    /**
     * Creates the AWS Lambda client used to invoke downstream functions.
     *
     * @param credentialsProvider credentials provider configured for AWS access
     * @param region              AWS region where the Lambda functions are deployed
     * @param endpointOverride    optional endpoint override for local or custom environments
     * @return a configured Lambda client instance
     */
    @Bean
    public LambdaClient lambdaClient(
            AwsCredentialsProvider credentialsProvider,
            @Value("${aws.region}") String region,
            @Value("${aws.lambda.endpoint-override:}") String endpointOverride
    ) {
        LambdaClientBuilder builder = LambdaClient.builder()
                .region(Region.of(region))
                .credentialsProvider(credentialsProvider);

        if (endpointOverride != null && !endpointOverride.isBlank()) {
            builder = builder.endpointOverride(URI.create(endpointOverride));
        }

        return builder.build();
    }
}
