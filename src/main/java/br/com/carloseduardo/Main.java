package br.com.carloseduardo;

import br.com.carloseduardo.model.Card;
import br.com.carloseduardo.repository.BloqueioRepository;
import br.com.carloseduardo.repository.BoardRepository;
import br.com.carloseduardo.repository.CardRepository;
import br.com.carloseduardo.repository.MovimentacaoRepository;
import br.com.carloseduardo.service.BoardService;
import br.com.carloseduardo.service.BoardViewerService;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BoardService boardService = new BoardService();
        BoardRepository boardRepository = new BoardRepository();
        CardRepository cardRepository = new CardRepository();
        BoardViewerService viewerService = new BoardViewerService();
        BloqueioRepository bloqueioRepository = new BloqueioRepository();
        MovimentacaoRepository movimentacaoRepository = new MovimentacaoRepository();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n==============================");
            System.out.println("     BOARD MANAGER - MENU     ");
            System.out.println("==============================");
            System.out.println("1 - Criar board com colunas padrão");
            System.out.println("2 - Listar boards");
            System.out.println("3 - Buscar board por ID");
            System.out.println("4 - Alterar nome do board");
            System.out.println("5 - Deletar board");
            System.out.println("6 - Exibir board completo");
            System.out.println("7 - Criar card");
            System.out.println("8 - Mover card");
            System.out.println("9 - Bloquear card");
            System.out.println("10 - Desbloquear card");
            System.out.println("11 - Finalizar card");
            System.out.println("12 - Cancelar card");
            System.out.println("13 - Histórico de bloqueios do card");
            System.out.println("14 - Histórico de movimentações do card");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Digite um número válido.");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (opcao) {
                    case 1 -> {
                        System.out.print("Digite o nome do board: ");
                        String nomeBoard = scanner.nextLine();
                        boardService.criarBoardComColunasPadrao(nomeBoard);
                    }

                    case 2 -> boardRepository.listarBoards();

                    case 3 -> {
                        System.out.print("Digite o ID do board: ");
                        Long boardId = scanner.nextLong();
                        scanner.nextLine();
                        boardRepository.buscarPorId(boardId);
                    }

                    case 4 -> {
                        System.out.print("Digite o ID do board: ");
                        Long boardId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Digite o novo nome do board: ");
                        String novoNome = scanner.nextLine();

                        boardRepository.alterarNome(boardId, novoNome);
                    }

                    case 5 -> {
                        System.out.print("Digite o ID do board para deletar: ");
                        Long boardId = scanner.nextLong();
                        scanner.nextLine();

                        boardRepository.deletar(boardId);
                    }

                    case 6 -> {
                        System.out.print("Digite o ID do board para exibir: ");
                        Long boardId = scanner.nextLong();
                        scanner.nextLine();

                        viewerService.exibirBoardCompleto(boardId);
                    }

                    case 7 -> {
                        System.out.print("Digite o título do card: ");
                        String titulo = scanner.nextLine();

                        System.out.print("Digite a descrição do card: ");
                        String descricao = scanner.nextLine();

                        System.out.print("Digite o ID da coluna onde o card será criado: ");
                        Long colunaId = scanner.nextLong();
                        scanner.nextLine();

                        Card card = new Card(titulo, descricao, LocalDateTime.now(), false, colunaId);
                        cardRepository.salvar(card);
                    }

                    case 8 -> {
                        System.out.print("Digite o ID do card: ");
                        Long cardId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Digite o ID da nova coluna: ");
                        Long novaColunaId = scanner.nextLong();
                        scanner.nextLine();

                        cardRepository.moverCard(cardId, novaColunaId);
                    }

                    case 9 -> {
                        System.out.print("Digite o ID do card para bloquear: ");
                        Long cardId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Digite o motivo do bloqueio: ");
                        String motivo = scanner.nextLine();

                        cardRepository.bloquearCard(cardId, motivo);
                    }

                    case 10 -> {
                        System.out.print("Digite o ID do card para desbloquear: ");
                        Long cardId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Digite o motivo do desbloqueio: ");
                        String motivo = scanner.nextLine();

                        cardRepository.desbloquearCard(cardId, motivo);
                    }

                    case 11 -> {
                        System.out.print("Digite o ID do card para finalizar: ");
                        Long cardId = scanner.nextLong();
                        scanner.nextLine();

                        cardRepository.finalizarCard(cardId);
                    }

                    case 12 -> {
                        System.out.print("Digite o ID do card para cancelar: ");
                        Long cardId = scanner.nextLong();
                        scanner.nextLine();

                        cardRepository.cancelarCard(cardId);
                    }

                    case 13 -> {
                        System.out.print("Digite o ID do card: ");
                        Long cardId = scanner.nextLong();
                        scanner.nextLine();

                        bloqueioRepository.listarHistoricoPorCard(cardId);
                    }

                    case 14 -> {
                        System.out.print("Digite o ID do card: ");
                        Long cardId = scanner.nextLong();
                        scanner.nextLine();

                        movimentacaoRepository.listarHistoricoPorCard(cardId);
                    }

                    case 0 -> System.out.println("Encerrando o sistema...");

                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        scanner.close();
    }
}