package com.aki.aicoach.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelRequest;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelResponse;

import java.util.List;
import java.util.Map;

@Service
public class NovaService {
    @Value("${aws.region}")
    private String awsRegion;

    private final ObjectMapper mapper = new ObjectMapper();


    public String askNova(String prompt) throws Exception {

//        AwsBasicCredentials credentials =
//                AwsBasicCredentials.create(accessKey, secretKey);

        BedrockRuntimeClient client = BedrockRuntimeClient.builder()
                .credentialsProvider(DefaultCredentialsProvider.create())
                .region(Region.of(awsRegion))
                .build();
        Map<String, Object> textContent = Map.of(
                "text", prompt
        );

        Map<String, Object> message = Map.of(
                "role", "user",
                "content", List.of(textContent)
        );

        Map<String, Object> requestBody = Map.of(
                "schemaVersion", "messages-v1",
                "messages", List.of(message)
        );

        String body = mapper.writeValueAsString(requestBody);

        InvokeModelRequest request = InvokeModelRequest.builder()
                .modelId("amazon.nova-lite-v1:0")
                .contentType("application/json")
                .accept("application/json")
                .body(SdkBytes.fromUtf8String(body))
                .build();

        InvokeModelResponse response = client.invokeModel(request);

        String jsonResponse = response.body().asUtf8String();

        JsonNode root = mapper.readTree(jsonResponse);

        return root
                .path("output")
                .path("message")
                .path("content")
                .get(0)
                .path("text")
                .asText();
    }
}
