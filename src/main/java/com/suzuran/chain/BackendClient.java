package com.suzuran.chain;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class BackendClient {
    private static final String BACKEND_URL = "http://localhost:8000/api/message";
    private static final HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10))
        .version(HttpClient.Version.HTTP_1_1)
        .build();
    
    public static String sendMessage(String message) throws IOException, InterruptedException {
        String requestBody = String.format("{\"message\":\"%s\"}", escapeJson(message));
        
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BACKEND_URL))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(requestBody))
            .timeout(Duration.ofSeconds(30))
            .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            return extractMessage(response.body());
        } else {
            throw new IOException("Backend returned status: " + response.statusCode());
        }
    }
    
    private static String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r");
    }
    
    private static String extractMessage(String json) {
        if (json.contains("\"response\":\"")) {
            int start = json.indexOf("\"response\":\"") + 12;
            int end = json.indexOf("\"", start);
            if (end > start) {
                return json.substring(start, end).replace("\\n", "\n").replace("\\\"", "\"");
            }
        }
        return json;
    }
}