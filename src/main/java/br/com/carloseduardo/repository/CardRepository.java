package br.com.carloseduardo.repository;

import br.com.carloseduardo.connection.ConnectionFactory;
import br.com.carloseduardo.model.Bloqueio;
import br.com.carloseduardo.model.Card;
import br.com.carloseduardo.model.Movimentacao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class CardRepository {

    public void salvar(Card card) {
        String sql = "INSERT INTO cards (titulo, descricao, data_criacao, bloqueado, coluna_id) VALUES (?, ?, ?, ?, ?)";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setString(1, card.getTitulo());
            stmt.setString(2, card.getDescricao());
            stmt.setTimestamp(3, Timestamp.valueOf(card.getDataCriacao()));
            stmt.setBoolean(4, card.isBloqueado());
            stmt.setLong(5, card.getColunaId());

            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Card salvo com sucesso!");
            System.out.println("Linhas afetadas: " + linhasAfetadas);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar card: " + e.getMessage(), e);
        }
    }

    public Long salvarERetornarId(Card card) {
        String sql = "INSERT INTO cards (titulo, descricao, data_criacao, bloqueado, coluna_id) VALUES (?, ?, ?, ?, ?)";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)
        ) {
            stmt.setString(1, card.getTitulo());
            stmt.setString(2, card.getDescricao());
            stmt.setTimestamp(3, Timestamp.valueOf(card.getDataCriacao()));
            stmt.setBoolean(4, card.isBloqueado());
            stmt.setLong(5, card.getColunaId());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    Long id = rs.getLong(1);
                    System.out.println("Card salvo com sucesso! ID gerado: " + id);
                    return id;
                }
            }
            throw new RuntimeException("Não foi possível obter o ID do card.");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar card: " + e.getMessage(), e);
        }
    }

    public void listarPorColunaId(Long colunaId) {
        String sql = "SELECT * FROM cards WHERE coluna_id = ? ORDER BY data_criacao";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, colunaId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getLong("id") +
                                " | Título: " + rs.getString("titulo") +
                                " | Descrição: " + rs.getString("descricao") +
                                " | Data Criação: " + rs.getTimestamp("data_criacao") +
                                " | Bloqueado: " + rs.getBoolean("bloqueado") +
                                " | Coluna ID: " + rs.getLong("coluna_id")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar cards: " + e.getMessage(), e);
        }
    }

    public boolean estaBloqueado(Long cardId) {
        String sql = "SELECT bloqueado FROM cards WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, cardId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getBoolean("bloqueado");
            }
            throw new RuntimeException("Card não encontrado.");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar bloqueio do card: " + e.getMessage(), e);
        }
    }

    public Long buscarColunaAtualDoCard(Long cardId) {
        String sql = "SELECT coluna_id FROM cards WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, cardId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getLong("coluna_id");
            }
            throw new RuntimeException("Card não encontrado.");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar coluna atual do card: " + e.getMessage(), e);
        }
    }

    public Long buscarBoardIdPeloCard(Long cardId) {
        String sql = """
                SELECT c2.board_id
                FROM cards c
                INNER JOIN colunas c2 ON c.coluna_id = c2.id
                WHERE c.id = ?
                """;

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, cardId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getLong("board_id");
            }
            throw new RuntimeException("Card não encontrado.");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar board do card: " + e.getMessage(), e);
        }
    }

    public void moverCard(Long cardId, Long novaColunaId) {
        if (estaBloqueado(cardId)) {
            System.out.println("O card está bloqueado e não pode ser movido.");
            return;
        }

        Long colunaAtual = buscarColunaAtualDoCard(cardId);

        String sql = "UPDATE cards SET coluna_id = ? WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setLong(1, novaColunaId);
            stmt.setLong(2, cardId);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Card movido com sucesso!");
                System.out.println("Linhas afetadas: " + linhasAfetadas);

                MovimentacaoRepository movimentacaoRepository = new MovimentacaoRepository();
                Movimentacao movimentacao = new Movimentacao(cardId, colunaAtual, novaColunaId, LocalDateTime.now());
                movimentacaoRepository.registrarMovimentacao(movimentacao);
            } else {
                System.out.println("Nenhum card encontrado com esse id.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao mover card: " + e.getMessage(), e);
        }
    }

    public void bloquearCard(Long cardId, String motivo) {
        String sql = "UPDATE cards SET bloqueado = ? WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setBoolean(1, true);
            stmt.setLong(2, cardId);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Card bloqueado com sucesso!");
                BloqueioRepository bloqueioRepository = new BloqueioRepository();
                Bloqueio bloqueio = new Bloqueio(cardId, motivo, LocalDateTime.now());
                bloqueioRepository.registrarBloqueio(bloqueio);
            } else {
                System.out.println("Nenhum card encontrado com esse id.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao bloquear card: " + e.getMessage(), e);
        }
    }

    public void desbloquearCard(Long cardId, String motivoDesbloqueio) {
        String sql = "UPDATE cards SET bloqueado = ? WHERE id = ?";

        try (
                Connection connection = ConnectionFactory.getConnection();
                PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setBoolean(1, false);
            stmt.setLong(2, cardId);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Card desbloqueado com sucesso!");
                BloqueioRepository bloqueioRepository = new BloqueioRepository();
                bloqueioRepository.registrarDesbloqueio(cardId, motivoDesbloqueio);
            } else {
                System.out.println("Nenhum card encontrado com esse id.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao desbloquear card: " + e.getMessage(), e);
        }
    }

    public void cancelarCard(Long cardId) {
        Long boardId = buscarBoardIdPeloCard(cardId);
        ColunaRepository colunaRepository = new ColunaRepository();
        Long colunaCancelamento = colunaRepository.buscarIdColunaPorTipo(boardId, "CANCELAMENTO");
        moverCard(cardId, colunaCancelamento);
    }

    public void finalizarCard(Long cardId) {
        Long boardId = buscarBoardIdPeloCard(cardId);
        ColunaRepository colunaRepository = new ColunaRepository();
        Long colunaFinal = colunaRepository.buscarIdColunaPorTipo(boardId, "FINAL");
        moverCard(cardId, colunaFinal);
    }
}
