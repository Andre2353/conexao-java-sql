package com.adocao.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Carrega as configurações de conexão com o banco de dados a partir de
 * variáveis de ambiente ou do arquivo local {@code db.properties}.
 */
public final class DatabaseConfig {

    private static final String DEFAULT_PROPERTIES_FILE = "db.properties";
    private static final Properties PROPERTIES = new Properties();

    static {
        Path configPath = Path.of(DEFAULT_PROPERTIES_FILE);
        if (Files.exists(configPath)) {
            try (FileInputStream input = new FileInputStream(configPath.toFile())) {
                PROPERTIES.load(input);
            } catch (IOException e) {
                throw new ExceptionInInitializerError("Falha ao carregar " + DEFAULT_PROPERTIES_FILE + ": " + e.getMessage());
            }
        }
    }

    private DatabaseConfig() {
    }

    public static String getUrl() {
        return resolve("DB_URL", "db.url", "jdbc:mysql://localhost:3306/adocao");
    }

    public static String getUser() {
        return resolve("DB_USER", "db.user", "root");
    }

    public static String getPassword() {
        return resolve("DB_PASSWORD", "db.password", "");
    }

    private static String resolve(String envKey, String propKey, String defaultValue) {
        String envValue = System.getenv(envKey);
        if (envValue != null && !envValue.isBlank()) {
            return envValue;
        }
        String propValue = PROPERTIES.getProperty(propKey);
        if (propValue != null && !propValue.isBlank()) {
            return propValue;
        }
        return defaultValue;
    }
}
