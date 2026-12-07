package com.thermacity.backend.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Basic health and info endpoints used to verify the backend is alive.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class HealthController {

    @Value("${spring.application.name}")
    private String appName;

    @Value("${thermacity.city.default}")
    private String defaultCity;

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", "UP");
        body.put("application", appName);
        body.put("timestamp", LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        body.put("javaVersion", System.getProperty("java.version"));
        body.put("defaultCity", defaultCity);
        return body;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("project", "ThermaCity");
        body.put("description",
                "Big Data and Machine Learning based Urban Heat Island "
                        + "analysis and prediction platform");
        body.put("version", "0.0.1-SNAPSHOT");
        body.put("studyArea", defaultCity + ", Gujarat, India");

        Map<String, String> stack = new LinkedHashMap<>();
        stack.put("backend", "Java 17 + Spring Boot 3.3.5");
        stack.put("bigData", "Apache Spark 3.5.3 (Spark SQL)");
        stack.put("machineLearning", "Apache Spark MLlib");
        stack.put("database", "MySQL 8.0");
        stack.put("storage", "CSV + Parquet");
        stack.put("frontend", "React 18 + Chart.js + Leaflet.js");
        body.put("techStack", stack);

        Map<String, String> modules = new LinkedHashMap<>();
        modules.put("1_datasetManagement", "pending");
        modules.put("2_preprocessing", "pending");
        modules.put("3_indicators_NDVI_NDBI", "pending");
        modules.put("4_hotspotAnalysis", "pending");
        modules.put("5_mlTraining", "pending");
        modules.put("6_prediction", "pending");
        modules.put("7_dashboard", "pending");
        body.put("modules", modules);

        return body;
    }
}
