package com.flyaway.controller;

import com.flyaway.service.CleanupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/cleanup")
public class CleanupController {
    private final CleanupService cleanupService;

    public CleanupController(CleanupService cleanupService) {
        this.cleanupService = cleanupService;
    }

    @DeleteMapping
    public ResponseEntity<Map<String, String>> cleanup() {
        cleanupService.cleanup();
        return ResponseEntity.ok(Map.of("message", "cleanup ok"));
    }
}
