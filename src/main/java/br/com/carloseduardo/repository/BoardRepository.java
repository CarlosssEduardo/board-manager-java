package br.com.carloseduardo.repository;

import br.com.carloseduardo.connection.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BoardRepository {

    public void salvar(String nome) {
        String sql = "INSERT INTO boards (nome) VALUES (?)";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setString(1, nome);
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Board salvo com sucesso!");
            System.out.println("Linhas afetadas: " + linhasAfetadas);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar board: " + e.getMessage(), e);
        }
    }

    public Long salvarERetornarId(String nome) {
        String sql = "INSERT INTO boards (nome) VALUES (?)";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)
        ) {
            stmt.setString(1, nome);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    Long idGerado = rs.getLong(1);
                    System.out.println("Board salvo com sucesso! ID gerado: " + idGerado);
                    return idGerado;
                }
            }

            throw new RuntimeException("Não foi possível obter o ID do board.");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar board: " + e.getMessage(), e);
        }
    }

    public void listarBoards() {
        String sql = "SELECT * FROM boards ORDER BY id";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {
            while (rs.next()) {
                Long id = rs.getLong("id");
                String nome = rs.getString("nome");
                System.out.println("ID: " + id + " | Nome: " + nome);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar boards: " + e.getMessage(), e);
        }
    }

    public void buscarPorId(Long idBusca) {
        String sql = "SELECT * FROM boards WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, idBusca);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Long id = rs.getLong("id");
                String nome = rs.getString("nome");
                System.out.println("ID: " + id + " | Nome: " + nome);
            } else {
                System.out.println("Nenhum board encontrado.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar board: " + e.getMessage(), e);
        }
    }

    public String buscarNomePorId(Long boardId) {
        String sql = "SELECT nome FROM boards WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, boardId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("nome");
            }
            throw new RuntimeException("Board não encontrado.");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar nome do board: " + e.getMessage(), e);
        }
    }

    public void alterarNome(Long id, String novoNome) {
        String sql = "UPDATE boards SET nome = ? WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setString(1, novoNome);
            stmt.setLong(2, id);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Board atualizado com sucesso!");
                System.out.println("Linhas afetadas: " + linhasAfetadas);
            } else {
                System.out.println("Nenhum board encontrado com esse id.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar board: " + e.getMessage(), e);
        }
    }

    public void deletar(Long id) {
        String sql = "DELETE FROM boards WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, id);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Board removido com sucesso!");
            } else {
                System.out.println("Nenhum board encontrado com esse id.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar board: " + e.getMessage(), e);
        }
    }
}
