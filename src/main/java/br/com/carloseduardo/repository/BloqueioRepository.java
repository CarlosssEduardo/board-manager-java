package br.com.carloseduardo.repository;

import br.com.carloseduardo.connection.ConnectionFactory;
import br.com.carloseduardo.model.Bloqueio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class BloqueioRepository {

    public void registrarBloqueio(Bloqueio bloqueio) {
        String sql = "INSERT INTO bloqueios (card_id, motivo_bloqueio, data_bloqueio) VALUES (?, ?, ?)";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, bloqueio.getCardId());
            stmt.setString(2, bloqueio.getMotivoBloqueio());
            stmt.setTimestamp(3, Timestamp.valueOf(bloqueio.getDataBloqueio()));
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Histórico de bloqueio salvo com sucesso!");
            System.out.println("Linhas afetadas: " + linhasAfetadas);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao registrar bloqueio: " + e.getMessage(), e);
        }
    }

    public void registrarDesbloqueio(Long cardId, String motivoDesbloqueio) {
        String sql = """
                UPDATE bloqueios
                SET motivo_desbloqueio = ?, data_desbloqueio = ?
                WHERE card_id = ? AND data_desbloqueio IS NULL
                ORDER BY data_bloqueio DESC
                LIMIT 1
                """;

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setString(1, motivoDesbloqueio);
            stmt.setTimestamp(2, Timestamp.valueOf(java.time.LocalDateTime.now()));
            stmt.setLong(3, cardId);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Histórico de desbloqueio salvo com sucesso!");
            } else {
                System.out.println("Nenhum bloqueio em aberto foi encontrado para esse card.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao registrar desbloqueio: " + e.getMessage(), e);
        }
    }

    public void listarHistoricoPorCard(Long cardId) {
        String sql = "SELECT * FROM bloqueios WHERE card_id = ? ORDER BY data_bloqueio";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, cardId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getLong("id") +
                                " | Card ID: " + rs.getLong("card_id") +
                                " | Motivo Bloqueio: " + rs.getString("motivo_bloqueio") +
                                " | Data Bloqueio: " + rs.getTimestamp("data_bloqueio") +
                                " | Motivo Desbloqueio: " + rs.getString("motivo_desbloqueio") +
                                " | Data Desbloqueio: " + rs.getTimestamp("data_desbloqueio")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar histórico de bloqueio: " + e.getMessage(), e);
        }
    }
}
