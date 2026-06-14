package com.enviro.assessment.junior.thabiso.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class ApiController {

    @GetMapping
    public ResponseEntity<Map<String, String>> getApiRoot() {
        return ResponseEntity.ok(Map.of(
            "status", "OK",
            "message", "Enviro365 Withdrawal System API is running.",
            "basePath", "/api"
        ));
    }
}
