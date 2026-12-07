package com.thermacity.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Verifies that the backend can reach MySQL.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class DatabaseHealthController {

    private final DataSource dataSource;

    public DatabaseHealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/health/db")
    public Map<String, Object> databaseHealth() {
        Map<String, Object> body = new LinkedHashMap<>();
        try (Connection conn = dataSource.getConnection()) {
            DatabaseMetaData meta = conn.getMetaData();
            body.put("status", "UP");
            body.put("database", meta.getDatabaseProductName());
            body.put("version", meta.getDatabaseProductVersion());
            body.put("driver", meta.getDriverName());
            body.put("url", meta.getURL());
            body.put("catalog", conn.getCatalog());
        } catch (Exception e) {
            body.put("status", "DOWN");
            body.put("error", e.getClass().getSimpleName());
            body.put("message", e.getMessage());
        }
        return body;
    }
}
