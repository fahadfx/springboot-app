package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/status")
    public Map<String, Object> status() {
        return Map.of(
                "status", "UP",
                "server", "216.48.181.202",
                "message", "Spring Boot app is live on 216.48.181.202!",
                "timestamp", Instant.now().toString()
        );
    }
}
