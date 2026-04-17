package br.com.carloseduardo.repository;

import br.com.carloseduardo.connection.ConnectionFactory;
import br.com.carloseduardo.model.Movimentacao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class MovimentacaoRepository {

    public void registrarMovimentacao(Movimentacao movimentacao) {
        String sql = "INSERT INTO movimentacoes (card_id, coluna_origem_id, coluna_destino_id, data_movimentacao) VALUES (?, ?, ?, ?)";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, movimentacao.getCardId());

            if (movimentacao.getColunaOrigemId() != null) {
                stmt.setLong(2, movimentacao.getColunaOrigemId());
            } else {
                stmt.setNull(2, java.sql.Types.BIGINT);
            }

            stmt.setLong(3, movimentacao.getColunaDestinoId());
            stmt.setTimestamp(4, Timestamp.valueOf(movimentacao.getDataMovimentacao()));

            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Movimentação registrada com sucesso!");
            System.out.println("Linhas afetadas: " + linhasAfetadas);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao registrar movimentação: " + e.getMessage(), e);
        }
    }

    public void listarHistoricoPorCard(Long cardId) {
        String sql = "SELECT * FROM movimentacoes WHERE card_id = ? ORDER BY data_movimentacao";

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
                                " | Coluna Origem: " + rs.getLong("coluna_origem_id") +
                                " | Coluna Destino: " + rs.getLong("coluna_destino_id") +
                                " | Data Movimentação: " + rs.getTimestamp("data_movimentacao")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar histórico de movimentação: " + e.getMessage(), e);
        }
    }
}
