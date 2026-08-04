package com.catalog.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Main Spring Boot application class for the Product Catalogue SaaS Platform
 */
@SpringBootApplication(scanBasePackages = "com.catalog")
@EnableJpaAuditing
@EnableJpaRepositories(basePackages = "com.catalog")
@EntityScan(basePackages = "com.catalog")
public class CatalogApplication {

    public static void main(String[] args) {
        SpringApplication.run(CatalogApplication.class, args);
    }
}
