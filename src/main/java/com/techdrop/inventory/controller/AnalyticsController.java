package com.techdrop.inventory.controller;

import com.techdrop.inventory.model.SalesMetric;
import com.techdrop.inventory.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping
    public ResponseEntity<List<SalesMetric>> getSalesMetrics() {
        return ResponseEntity.ok(analyticsService.getAllMetrics());
    }
}