package Sudoku;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import Sudoku.Util.BoardTemplate;
import Sudoku.model.Board;
import Sudoku.model.Space;

public class Main {
    
    static Scanner scanner = new Scanner(System.in);

    private static Board board;

    private final static int BOARD_LIMIT = 9;

    public static void main(String[] args) {
        final var positions = Stream.of(args)
        .collect(Collectors.toMap(
            k -> k.split(";")[0],
            v -> v.split(";")[1]
        ));

        var option = -1;
        while (true) {
            System.out.println("Selecione uma das opcoes a seguir");
            System.out.println("1 - Iniciar um novo jogo");
            System.out.println("2 - colocar um novo numero");
            System.out.println("3 - remover um numero");
            System.out.println("4 - visualizar jogo atual");
            System.out.println("5 - verificar status do jogo");
            System.out.println("6 - Limpar jogo");
            System.out.println("7 - finalizar o jogo");
            System.out.println("8 - sair");

            
            option = scanner.nextInt();

            switch (option) {
                case 1 -> startGame(positions);
                case 2 -> inputNumber();
                case 3 -> removeNumber(); 
                case 4 -> showCurrentGame();
                case 5 -> showGameStatus();
                case 6 -> clearGame();
                case 7 -> finishGame();
                case 8 -> System.exit(0);
                default -> System.out.println("Opcao invalida, selecione uma das opcoes do menu");
                  
            }
        }
    }

    private static void startGame(final Map<String, String> positions) {
    if(Objects.nonNull(board)){
        System.out.println("o jogo ja foi iniciado");
        return;
    }

    List<List<Space>> spaces = new ArrayList<>();
    for (int i = 0; i < BOARD_LIMIT; i++) {
        spaces.add(new ArrayList<>());
        for (int j = 0; j < BOARD_LIMIT; j++) {
            var positionConfig = positions.get("%s,%s".formatted(i, j));

            Integer expected = 0;
            Boolean fixed = false;

            
            if (Objects.nonNull(positionConfig)) {
                var configParts = positionConfig.split(";");
                expected = Integer.parseInt(configParts[0]);
                fixed = Boolean.parseBoolean(configParts[1]);
            }

            var currentSpace = new Space(expected, fixed);
            spaces.get(i).add(currentSpace);
        }
    }

    board = new Board(spaces);
    System.out.println("O jogo esta pronto para começar");
}

    private static void inputNumber() {
        if(Objects.isNull(board)){
            System.out.println("o jogo ainda nao foi iniciado");
            return;
        }

        System.out.println("informe a coluna que o numero sera inserido");
        var col = runUntilGetValidNumber(0,8);
        System.out.println("informe a linha que o numero sera inserido");
        var row = runUntilGetValidNumber(0,8);
        System.out.printf("informe o numero que vai entrar na posicao [%s,%S]\n", col, row);
        var value = runUntilGetValidNumber(1, 9);
        if (!board.changeValue(col, row, value)){
            System.out.printf("a posicao [%s,%s] tem um valor fixo\n", col, row);
        }
    }

    private static void removeNumber() {
        if(Objects.isNull(board)){
            System.out.println("o jogo ainda nao foi iniciado");
            return;
        }

        System.out.println("informe a coluna que o numero sera inserido");
        var col = runUntilGetValidNumber(0,8);
        System.out.println("informe a linha que o numero sera inserido");
        var row = runUntilGetValidNumber(0,8);
        System.out.printf("informe o numero que vai entrar na posicao [%s,%S]\n", col, row);

        if (!board.clearValue(col, row)){
            System.out.printf("a posicao [%s,%s] tem um valor fixo\n", col, row);
        }
    }

    private static void showCurrentGame() {
        if(Objects.isNull(board)){
            System.out.println("o jogo ainda nao foi iniciado");
            return;
        }

        var args = new Object[81];
        var argPos = 0;
        for (int i = 0; i < BOARD_LIMIT; i++) {
            for(var col : board.getSpaces()){
                args[argPos ++] = " " + (Objects.isNull(col.get(i).getActual()) ? " " : col.get(i).getActual());
            }
        }
        System.out.println("seu jogo se encontra da seguinte forma:");
        System.out.printf((BoardTemplate.BOARD_TEMPLATE) + "%n", args);
    }

     private static void showGameStatus() {
        if(Objects.isNull(board)){
            System.out.println("o jogo ainda nao foi iniciado");
            return;
        }

        System.out.printf("o jogo atualmente se encontra no status %s\n", board.getStatus().getLabel());
        if(board.hasError()){
            System.out.println("contem erros");
        }else{
            System.out.println("o jogo nao contem erros");
        }
    }

    private static void clearGame() {
        if(Objects.isNull(board)){
            System.out.println("o jogo ainda nao foi iniciado");
            return;
        }

        System.out.println("tem certeza que deseja limpar seu jogo e perder todo o seu progresso?");
        var confirm = scanner.next();
        while (!confirm.equalsIgnoreCase("sim") || !confirm.equalsIgnoreCase("nao")) {
            System.out.println("informe 'sim' ou 'nao' ");
            confirm = scanner.next();
        }

        if(confirm.equalsIgnoreCase("sim")){
            board.reset();
        }
    }

    private static void finishGame() {
        if(Objects.isNull(board)){
            System.out.println("o jogo ainda nao foi iniciado");
            return;
        }

        if(board.gameIsFinished()){
            System.out.println("parabens voce conclui o jogo");
            showCurrentGame();
            board = null;
        }else if(board.hasError()){
            System.out.println("o seu jogo contem erros, verifique o seu board e ajuste-o");
        }else{
            System.out.println("voce ainda precisa preencher algum espaço");
        }

    }

    
    private static int runUntilGetValidNumber(final int min, final int max){
        var current = scanner.nextInt();
        while (current < min || current > max) {
            System.out.printf("informe um numero entre %s e %s\n", min, max);
            current = scanner.nextInt();
        }
        return current;
    }
    

    
}
