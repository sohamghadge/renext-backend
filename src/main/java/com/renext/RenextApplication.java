package com.renext;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

@SpringBootApplication
@EnableJpaAuditing
public class RenextApplication {

    // Defaults match application.yml — override via env vars if needed
    private static final String PG_HOST     = System.getenv().getOrDefault("DB_HOST", "localhost");
    private static final String PG_PORT     = System.getenv().getOrDefault("DB_PORT", "5432");
    private static final String PG_USER     = System.getenv().getOrDefault("DB_USERNAME", "postgres");
    private static final String PG_PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "postgres");
    private static final String PG_DB_NAME  = System.getenv().getOrDefault("DB_NAME", "renext_db");

    public static void main(String[] args) {
        ensureDatabaseExists();
        SpringApplication.run(RenextApplication.class, args);
    }

    /**
     * Connects to the default 'postgres' system database and creates
     * the application database if it does not already exist.
     * Runs before Spring's DataSource is initialized, so Flyway never
     * encounters a missing database.
     */
    private static void ensureDatabaseExists() {
        String systemDbUrl = String.format(
                "jdbc:postgresql://%s:%s/postgres", PG_HOST, PG_PORT);

        try (Connection conn = DriverManager.getConnection(systemDbUrl, PG_USER, PG_PASSWORD);
             Statement stmt = conn.createStatement()) {

            ResultSet rs = stmt.executeQuery(
                    "SELECT 1 FROM pg_database WHERE datname = '" + PG_DB_NAME + "'");

            if (!rs.next()) {
                stmt.executeUpdate("CREATE DATABASE " + PG_DB_NAME);
                System.out.printf("[ReNEXT] Database '%s' created successfully.%n", PG_DB_NAME);
            } else {
                System.out.printf("[ReNEXT] Database '%s' already exists.%n", PG_DB_NAME);
            }

        } catch (Exception e) {
            System.err.printf("[ReNEXT] WARNING: Could not auto-create database '%s': %s%n",
                    PG_DB_NAME, e.getMessage());
            System.err.println("[ReNEXT] Ensure PostgreSQL is running. Manual fix:");
            System.err.printf("[ReNEXT]   createdb %s%n", PG_DB_NAME);
        }
    }
}
