package com.prince.tictactoe;

import java.util.Random;
import java.util.Scanner;

/**
 * Console-based Tic-Tac-Toe game.
 *
 * Demonstrates abstraction, inheritance, method overriding, polymorphism,
 * two-dimensional arrays, loops, and basic game logic.
 */
class TicTacToe {
    private final char[][] board = new char[3][3];

    TicTacToe() {
        initializeBoard();
    }

    private void initializeBoard() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }
    }

    void displayBoard() {
        System.out.println();
        for (int row = 0; row < board.length; row++) {
            System.out.println("-------------");
            System.out.print("| ");
            for (int col = 0; col < board[row].length; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
        }
        System.out.println("-------------");
    }

    boolean isCellEmpty(int row, int col) {
        return isInsideBoard(row, col) && board[row][col] == ' ';
    }

    boolean placeMark(int row, int col, char mark) {
        if (!isCellEmpty(row, col)) {
            return false;
        }
        board[row][col] = mark;
        return true;
    }

    private boolean isInsideBoard(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3;
    }

    boolean hasWon(char mark) {
        // Check rows and columns.
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == mark && board[i][1] == mark && board[i][2] == mark)
                    || (board[0][i] == mark && board[1][i] == mark && board[2][i] == mark)) {
                return true;
            }
        }

        // Check both diagonals.
        return (board[0][0] == mark && board[1][1] == mark && board[2][2] == mark)
                || (board[0][2] == mark && board[1][1] == mark && board[2][0] == mark);
    }

    boolean isDraw() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}

/** Common parent class for all players. */
abstract class Player {
    protected final String name;
    protected final char mark;

    Player(String name, char mark) {
        this.name = name;
        this.mark = mark;
    }

    String getName() {
        return name;
    }

    char getMark() {
        return mark;
    }

    abstract void makeMove(TicTacToe game, Scanner scanner);
}

/** Reads a move from a human player. */
class HumanPlayer extends Player {
    HumanPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    void makeMove(TicTacToe game, Scanner scanner) {
        while (true) {
            System.out.print(name + ", enter row and column (1-3, separated by a space): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter numbers only.");
                scanner.next();
                continue;
            }
            int row = scanner.nextInt();

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter both row and column as numbers.");
                if (scanner.hasNext()) {
                    scanner.next();
                }
                continue;
            }
            int col = scanner.nextInt();

            // Convert the user's 1-based input to Java's 0-based array indexes.
            row--;
            col--;

            if (game.placeMark(row, col, mark)) {
                return;
            }
            System.out.println("Invalid move. Choose an empty cell between 1 and 3.");
        }
    }
}

/** Chooses a random available cell for the computer. */
class AIPlayer extends Player {
    private final Random random = new Random();

    AIPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    void makeMove(TicTacToe game, Scanner scanner) {
        int row;
        int col;

        do {
            row = random.nextInt(3);
            col = random.nextInt(3);
        } while (!game.isCellEmpty(row, col));

        game.placeMark(row, col, mark);
        System.out.println(name + " played at row " + (row + 1) + ", column " + (col + 1) + ".");
    }
}

/** Application entry point. */
public class LaunchGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TicTacToe game = new TicTacToe();

        Player human = new HumanPlayer("Prince", 'X');
        Player computer = new AIPlayer("Computer", 'O');
        Player currentPlayer = human;

        System.out.println("=== JAVA TIC-TAC-TOE ===");
        System.out.println("Enter row and column values from 1 to 3.");
        game.displayBoard();

        while (true) {
            currentPlayer.makeMove(game, scanner);
            game.displayBoard();

            if (game.hasWon(currentPlayer.getMark())) {
                System.out.println(currentPlayer.getName() + " wins!");
                break;
            }

            if (game.isDraw()) {
                System.out.println("The match is a draw!");
                break;
            }

            // Both player objects are referenced through the common Player type.
            currentPlayer = (currentPlayer == human) ? computer : human;
        }

        scanner.close();
        System.out.println("Thanks for playing!");
    }
}
