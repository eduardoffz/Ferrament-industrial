package com.senai.ferramental.config;

import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Classe utilitaria de Conexao com o banco de dados.
 * 
 * Encapsula o DataSource gerenciado pelo Spring para fornecer
 * conexoes JDBC ao repositorio manual (FerramentaRepository).
 */
@Component
public class Conexao {

    private final DataSource dataSource;

    public Conexao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Obtem uma conexao ativa com o banco de dados.
     * 
     * @return Connection pronta para uso
     * @throws SQLException caso ocorra falha na conexao
     */
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
