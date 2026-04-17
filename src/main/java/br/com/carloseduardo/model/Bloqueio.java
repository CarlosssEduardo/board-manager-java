package br.com.carloseduardo.model;

import java.time.LocalDateTime;

public class Bloqueio {

    private Long id;
    private Long cardId;
    private String motivoBloqueio;
    private LocalDateTime dataBloqueio;
    private String motivoDesbloqueio;
    private LocalDateTime dataDesbloqueio;

    public Bloqueio() {
    }

    public Bloqueio(Long cardId, String motivoBloqueio, LocalDateTime dataBloqueio) {
        this.cardId = cardId;
        this.motivoBloqueio = motivoBloqueio;
        this.dataBloqueio = dataBloqueio;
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

    public String getMotivoBloqueio() {
        return motivoBloqueio;
    }

    public void setMotivoBloqueio(String motivoBloqueio) {
        this.motivoBloqueio = motivoBloqueio;
    }

    public LocalDateTime getDataBloqueio() {
        return dataBloqueio;
    }

    public void setDataBloqueio(LocalDateTime dataBloqueio) {
        this.dataBloqueio = dataBloqueio;
    }

    public String getMotivoDesbloqueio() {
        return motivoDesbloqueio;
    }

    public void setMotivoDesbloqueio(String motivoDesbloqueio) {
        this.motivoDesbloqueio = motivoDesbloqueio;
    }

    public LocalDateTime getDataDesbloqueio() {
        return dataDesbloqueio;
    }

    public void setDataDesbloqueio(LocalDateTime dataDesbloqueio) {
        this.dataDesbloqueio = dataDesbloqueio;
    }
}