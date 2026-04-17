package br.com.carloseduardo.service;

import br.com.carloseduardo.model.Coluna;
import br.com.carloseduardo.repository.BoardRepository;
import br.com.carloseduardo.repository.CardRepository;
import br.com.carloseduardo.repository.ColunaRepository;

import java.util.List;

public class BoardViewerService {

    private final BoardRepository boardRepository = new BoardRepository();
    private final ColunaRepository colunaRepository = new ColunaRepository();
    private final CardRepository cardRepository = new CardRepository();

    public void exibirBoardCompleto(Long boardId) {
        String nomeBoard = boardRepository.buscarNomePorId(boardId);
        System.out.println("\n==============================");
        System.out.println("BOARD: " + nomeBoard + " (ID " + boardId + ")");
        System.out.println("==============================");

        List<Coluna> colunas = colunaRepository.listarObjetosPorBoardId(boardId);

        for (Coluna coluna : colunas) {
            System.out.println("\n[" + coluna.getOrdemColuna() + "] " + coluna.getNome() + " - Tipo: " + coluna.getTipo());
            cardRepository.listarPorColunaId(coluna.getId());
        }

        System.out.println();
    }
}