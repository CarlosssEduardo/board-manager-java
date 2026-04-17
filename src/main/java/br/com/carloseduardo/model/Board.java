package br.com.carloseduardo.model;

public class Board {

    private Long id;
    private String nome;

    public Board() {
    }

    public Board(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
