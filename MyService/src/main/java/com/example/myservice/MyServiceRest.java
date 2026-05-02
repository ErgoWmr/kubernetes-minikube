package com.example.myservice;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyServiceRest {

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
            "message", "Hello from Younes",
            "service", "myservice",
            "version", "1.0"
        );
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        return Map.of(
            "status", "running",
            "hostname", System.getenv().getOrDefault("HOSTNAME", "unknown")
        );
    }
}
