package com.thermacity.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ThermaCity - Urban Heat Island Analysis and Prediction Platform
 *
 * Backend entry point. JPA / DataSource auto-configuration is active and
 * connects to the MySQL 8 container defined in docker-compose.yml.
 */
@SpringBootApplication
public class ThermaCityApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThermaCityApplication.class, args);
        System.out.println("""

                =========================================================
                   ThermaCity Backend is running
                   Urban Heat Island Analysis & Prediction Platform
                   Port     : 8080
                   Health   : /api/health
                   Database : MySQL 8 (thermacity_db)
                =========================================================
                """);
    }
}
