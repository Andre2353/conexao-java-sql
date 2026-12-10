package com.adocao.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Fábrica responsável por abrir conexões JDBC com o banco de dados MySQL.
 */
public final class ConexaoFactory {

    private ConexaoFactory() {
    }

    /**
     * Abre e retorna uma nova conexão com o banco de dados configurado.
     *
     * @return instância ativa de {@link Connection}
     * @throws SQLException caso ocorra falha na conexão
     */
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(
                DatabaseConfig.getUrl(),
                DatabaseConfig.getUser(),
                DatabaseConfig.getPassword()
        );
    }
}
