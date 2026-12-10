package com.adocao.dao;

import com.adocao.config.ConexaoFactory;
import com.adocao.model.Adocao;
import com.adocao.model.TipoAnimal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Camada de acesso a dados (DAO) para operações de persistência da entidade {@link Adocao}.
 */
public class AdocaoDAO {

    private static final String SQL_INSERT =
            "INSERT INTO adocao (nome, idade, tipo, raca, endereco, telefone) VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_SELECT_ALL =
            "SELECT id, nome, idade, tipo, raca, endereco, telefone FROM adocao ORDER BY id DESC";

    /**
     * Persiste um novo registro de adoção no banco de dados e preenche o ID gerado.
     *
     * @param adocao dados da adoção a serem salvos
     * @throws SQLException caso ocorra erro na execução do comando SQL
     */
    public void inserir(Adocao adocao) throws SQLException {
        try (Connection conn = ConexaoFactory.conectar();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, adocao.getNome());
            ps.setInt(2, adocao.getIdade());
            ps.setString(3, adocao.getTipo().name());
            ps.setString(4, adocao.getRaca());
            ps.setString(5, adocao.getEndereco());
            ps.setString(6, adocao.getTelefone());
            ps.executeUpdate();

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    adocao.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    /**
     * Retorna todos os registros de adoção cadastrados, ordenados do mais recente ao mais antigo.
     *
     * @return lista de adoções encontradas
     * @throws SQLException caso ocorra erro na consulta SQL
     */
    public List<Adocao> listarTodos() throws SQLException {
        List<Adocao> adocoes = new ArrayList<>();

        try (Connection conn = ConexaoFactory.conectar();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Adocao adocao = new Adocao(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("idade"),
                        TipoAnimal.valueOf(rs.getString("tipo")),
                        rs.getString("raca"),
                        rs.getString("endereco"),
                        rs.getString("telefone")
                );
                adocoes.add(adocao);
            }
        }

        return adocoes;
    }
}
