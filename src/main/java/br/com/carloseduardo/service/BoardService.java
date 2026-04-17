package br.com.carloseduardo.service;

import br.com.carloseduardo.model.Coluna;
import br.com.carloseduardo.repository.BoardRepository;
import br.com.carloseduardo.repository.ColunaRepository;

public class BoardService {

    private final BoardRepository boardRepository = new BoardRepository();
    private final ColunaRepository colunaRepository = new ColunaRepository();

    public void criarBoardComColunasPadrao(String nomeBoard) {
        Long boardId = boardRepository.salvarERetornarId(nomeBoard);

        colunaRepository.salvar(new Coluna("Inicial", 1, "INICIAL", boardId));
        colunaRepository.salvar(new Coluna("Pendente", 2, "PENDENTE", boardId));
        colunaRepository.salvar(new Coluna("Final", 3, "FINAL", boardId));
        colunaRepository.salvar(new Coluna("Cancelamento", 4, "CANCELAMENTO", boardId));

        System.out.println("Board e colunas padrão criados com sucesso!");
    }
}