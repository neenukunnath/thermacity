package com.thermacity.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;

/**
 * ThermaCity - Urban Heat Island Analysis and Prediction Platform
 *
 * NOTE: DataSource and JPA auto-configuration are temporarily excluded so the
 * application can start before MySQL is provisioned. These exclusions are
 * removed in Step 6 once the MySQL container is running.
 */
@SpringBootApplication(exclude = {
        DataSourceAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class
})
public class ThermaCityApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThermaCityApplication.class, args);
        System.out.println("""

                =========================================================
                   ThermaCity Backend is running
                   Urban Heat Island Analysis & Prediction Platform
                   Port   : 8080
                   Health : /api/health
                =========================================================
                """);
    }
}
