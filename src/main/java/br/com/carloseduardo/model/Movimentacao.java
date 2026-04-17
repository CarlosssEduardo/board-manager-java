package br.com.carloseduardo.model;

import java.time.LocalDateTime;

public class Movimentacao {

    private Long id;
    private Long cardId;
    private Long colunaOrigemId;
    private Long colunaDestinoId;
    private LocalDateTime dataMovimentacao;

    public Movimentacao() {
    }

    public Movimentacao(Long cardId, Long colunaOrigemId, Long colunaDestinoId, LocalDateTime dataMovimentacao) {
        this.cardId = cardId;
        this.colunaOrigemId = colunaOrigemId;
        this.colunaDestinoId = colunaDestinoId;
        this.dataMovimentacao = dataMovimentacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCardId() {
        return cardId;
    }

    public void setCardId(Long cardId) {
        this.cardId = cardId;
    }

    public Long getColunaOrigemId() {
        return colunaOrigemId;
    }

    public void setColunaOrigemId(Long colunaOrigemId) {
        this.colunaOrigemId = colunaOrigemId;
    }

    public Long getColunaDestinoId() {
        return colunaDestinoId;
    }

    public void setColunaDestinoId(Long colunaDestinoId) {
        this.colunaDestinoId = colunaDestinoId;
    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(LocalDateTime dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }
}
