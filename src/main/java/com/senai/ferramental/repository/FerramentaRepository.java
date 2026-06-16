package com.senai.ferramental.repository;

import com.senai.ferramental.config.Conexao;
import com.senai.ferramental.model.Ferramenta;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Exercicios 3, 4 e 5: Repositorio Manual com JDBC
 * 
 * Classe responsavel pela persistencia manual da entidade Ferramenta
 * utilizando PreparedStatement para seguranca contra SQL Injection.
 */
@Repository
public class FerramentaRepository {

    private final Conexao conexao;

    public FerramentaRepository(Conexao conexao) {
        this.conexao = conexao;
    }

    // ========== Exercicio 3: Metodo Salvar (Create) ==========

    /**
     * Insere uma nova ferramenta no banco de dados.
     * Utiliza PreparedStatement para prevenir SQL Injection.
     *
     * @param ferramenta objeto preenchido pelo formulario web
     */
    public void salvar(Ferramenta ferramenta) {
        String sql = "INSERT INTO tb_ferramenta (nome, horas_uso, vida_util_maxima) VALUES (?, ?, ?)";

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = conexao.getConnection();
            ps = conn.prepareStatement(sql);

            ps.setString(1, ferramenta.getNome());
            ps.setDouble(2, ferramenta.getHorasUso());
            ps.setDouble(3, ferramenta.getVidaUtilMaxima());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar ferramenta: " + e.getMessage(), e);
        } finally {
            fecharRecursos(conn, ps, null);
        }
    }

    // ========== Exercicio 4: Metodo Listar Todos (Read) ==========

    /**
     * Recupera todos os registros de ferramentas do banco de dados.
     * Percorre o ResultSet com while(rs.next()), instanciando objetos
     * Ferramenta via setters e adicionando-os a uma List.
     *
     * @return lista com todas as ferramentas cadastradas
     */
    public List<Ferramenta> listarTodas() {
        String sql = "SELECT id, nome, horas_uso, vida_util_maxima FROM tb_ferramenta";

        List<Ferramenta> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = conexao.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Ferramenta f = new Ferramenta();
                f.setId(rs.getLong("id"));
                f.setNome(rs.getString("nome"));
                f.setHorasUso(rs.getDouble("horas_uso"));
                f.setVidaUtilMaxima(rs.getDouble("vida_util_maxima"));
                lista.add(f);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar ferramentas: " + e.getMessage(), e);
        } finally {
            fecharRecursos(conn, ps, rs);
        }

        return lista;
    }

    /**
     * Busca uma ferramenta pelo seu ID.
     *
     * @param id identificador da ferramenta
     * @return objeto Ferramenta ou null se nao encontrado
     */
    public Ferramenta buscarPorId(Long id) {
        String sql = "SELECT id, nome, horas_uso, vida_util_maxima FROM tb_ferramenta WHERE id = ?";

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = conexao.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                Ferramenta f = new Ferramenta();
                f.setId(rs.getLong("id"));
                f.setNome(rs.getString("nome"));
                f.setHorasUso(rs.getDouble("horas_uso"));
                f.setVidaUtilMaxima(rs.getDouble("vida_util_maxima"));
                return f;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar ferramenta: " + e.getMessage(), e);
        } finally {
            fecharRecursos(conn, ps, rs);
        }

        return null;
    }

    // ========== Exercicio 5: Metodos de Exclusao e Atualizacao ==========

    /**
     * Remove uma ferramenta do banco pelo seu ID.
     *
     * @param id identificador da ferramenta a ser excluida
     */
    public void deleteById(Long id) {
        String sql = "DELETE FROM tb_ferramenta WHERE id = ?";

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = conexao.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir ferramenta: " + e.getMessage(), e);
        } finally {
            fecharRecursos(conn, ps, null);
        }
    }

    /**
     * Atualiza os dados de uma ferramenta existente no banco.
     *
     * @param ferramenta objeto com os dados atualizados (deve conter o ID)
     */
    public void update(Ferramenta ferramenta) {
        String sql = "UPDATE tb_ferramenta SET nome = ?, horas_uso = ?, vida_util_maxima = ? WHERE id = ?";

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = conexao.getConnection();
            ps = conn.prepareStatement(sql);

            ps.setString(1, ferramenta.getNome());
            ps.setDouble(2, ferramenta.getHorasUso());
            ps.setDouble(3, ferramenta.getVidaUtilMaxima());
            ps.setLong(4, ferramenta.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar ferramenta: " + e.getMessage(), e);
        } finally {
            fecharRecursos(conn, ps, null);
        }
    }

    // ========== Metodo utilitario para fechar recursos JDBC ==========

    /**
     * Fecha Connection, Statement e ResultSet de forma segura.
     */
    private void fecharRecursos(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
        } catch (SQLException e) { /* log silencioso */ }
        try {
            if (stmt != null) stmt.close();
        } catch (SQLException e) { /* log silencioso */ }
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) { /* log silencioso */ }
    }
}
