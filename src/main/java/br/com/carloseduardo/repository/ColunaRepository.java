package br.com.carloseduardo.repository;

import br.com.carloseduardo.connection.ConnectionFactory;
import br.com.carloseduardo.model.Coluna;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ColunaRepository {

    public void salvar(Coluna coluna) {
        String sql = "INSERT INTO colunas (nome, ordem_coluna, tipo, board_id) VALUES (?, ?, ?, ?)";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setString(1, coluna.getNome());
            stmt.setInt(2, coluna.getOrdemColuna());
            stmt.setString(3, coluna.getTipo());
            stmt.setLong(4, coluna.getBoardId());
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Coluna salva com sucesso!");
            System.out.println("Linhas afetadas: " + linhasAfetadas);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar coluna: " + e.getMessage(), e);
        }
    }

    public void listarPorBoardId(Long boardId) {
        String sql = "SELECT * FROM colunas WHERE board_id = ? ORDER BY ordem_coluna";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, boardId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Long id = rs.getLong("id");
                String nome = rs.getString("nome");
                Integer ordemColuna = rs.getInt("ordem_coluna");
                String tipo = rs.getString("tipo");
                Long idBoard = rs.getLong("board_id");

                System.out.println("ID: " + id + " | Nome: " + nome + " | Ordem: " + ordemColuna +
                        " | Tipo: " + tipo + " | Board ID: " + idBoard);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar colunas: " + e.getMessage(), e);
        }
    }

    public List<Coluna> listarObjetosPorBoardId(Long boardId) {
        String sql = "SELECT * FROM colunas WHERE board_id = ? ORDER BY ordem_coluna";
        List<Coluna> colunas = new ArrayList<>();

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, boardId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Coluna coluna = new Coluna();
                coluna.setId(rs.getLong("id"));
                coluna.setNome(rs.getString("nome"));
                coluna.setOrdemColuna(rs.getInt("ordem_coluna"));
                coluna.setTipo(rs.getString("tipo"));
                coluna.setBoardId(rs.getLong("board_id"));
                colunas.add(coluna);
            }

            return colunas;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar objetos coluna: " + e.getMessage(), e);
        }
    }

    public Long buscarIdColunaPorTipo(Long boardId, String tipo) {
        String sql = "SELECT id FROM colunas WHERE board_id = ? AND tipo = ? LIMIT 1";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, boardId);
            stmt.setString(2, tipo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getLong("id");
            }

            throw new RuntimeException("Coluna do tipo " + tipo + " não encontrada para o board.");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar coluna por tipo: " + e.getMessage(), e);
        }
    }

    public String buscarTipoPorId(Long colunaId) {
        String sql = "SELECT tipo FROM colunas WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, colunaId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("tipo");
            }

            throw new RuntimeException("Coluna não encontrada.");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar tipo da coluna: " + e.getMessage(), e);
        }
    }
}
