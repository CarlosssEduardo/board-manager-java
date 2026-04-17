package br.com.carloseduardo.model;

public class Coluna {

    private Long id;
    private String nome;
    private Integer ordemColuna;
    private String tipo;
    private Long boardId;

    public Coluna() {
    }

    public Coluna(String nome, Integer ordemColuna, String tipo, Long boardId) {
        this.nome = nome;
        this.ordemColuna = ordemColuna;
        this.tipo = tipo;
        this.boardId = boardId;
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

    public Integer getOrdemColuna() {
        return ordemColuna;
    }

    public void setOrdemColuna(Integer ordemColuna) {
        this.ordemColuna = ordemColuna;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Long getBoardId() {
        return boardId;
    }

    public void setBoardId(Long boardId) {
        this.boardId = boardId;
    }
}
