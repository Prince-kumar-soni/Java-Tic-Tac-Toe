import java.util.Random;
import java.util.Scanner;

/**
 * Learning-stage version: separate player classes without inheritance.
 * This file is intentionally kept as a historical learning example.
 */
class TicTacToe01 {
    static char[][] board = new char[3][3];

    TicTacToe01() {
        initializeBoard();
    }

    void initializeBoard() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }
    }

    static void displayBoard() {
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

    static boolean placeMark(int row, int col, char mark) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3 || board[row][col] != ' ') {
            return false;
        }
        board[row][col] = mark;
        return true;
    }

    static boolean hasWon(char mark) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == mark && board[i][1] == mark && board[i][2] == mark)
                    || (board[0][i] == mark && board[1][i] == mark && board[2][i] == mark)) {
                return true;
            }
        }
        return (board[0][0] == mark && board[1][1] == mark && board[2][2] == mark)
                || (board[0][2] == mark && board[1][1] == mark && board[2][0] == mark);
    }

    static boolean isDraw() {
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

class HumanPlayer01 {
    String name;
    char mark;

    HumanPlayer01(String name, char mark) {
        this.name = name;
        this.mark = mark;
    }

    boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3
                && TicTacToe01.board[row][col] == ' ';
    }

    void makeMove(Scanner scanner) {
        while (true) {
            System.out.print(name + ", enter row and column (1-3): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter numbers only.");
                scanner.next();
                continue;
            }
            int row = scanner.nextInt();
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter both row and column.");
                if (scanner.hasNext()) scanner.next();
                continue;
            }
            int col = scanner.nextInt();

            row--;
            col--;
            if (isValidMove(row, col)) {
                TicTacToe01.placeMark(row, col, mark);
                return;
            }
            System.out.println("Invalid move. Choose an empty cell between 1 and 3.");
        }
    }
}

class AIPlayer01 {
    String name;
    char mark;
    Random random = new Random();

    AIPlayer01(String name, char mark) {
        this.name = name;
        this.mark = mark;
    }

    void makeMove() {
        int row;
        int col;
        do {
            row = random.nextInt(3);
            col = random.nextInt(3);
        } while (TicTacToe01.board[row][col] != ' ');

        TicTacToe01.placeMark(row, col, mark);
        System.out.println(name + " played at row " + (row + 1) + ", column " + (col + 1) + ".");
    }
}

public class LaunchGame01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        new TicTacToe01();

        HumanPlayer01 human = new HumanPlayer01("Prince", 'X');
        AIPlayer01 computer = new AIPlayer01("Computer", 'O');

        boolean humanTurn = true;
        System.out.println("=== TIC-TAC-TOE: PRE-INHERITANCE VERSION ===");
        TicTacToe01.displayBoard();

        while (true) {
            if (humanTurn) {
                human.makeMove(scanner);
            } else {
                computer.makeMove();
            }

            TicTacToe01.displayBoard();

            char currentMark = humanTurn ? human.mark : computer.mark;
            String currentName = humanTurn ? human.name : computer.name;

            if (TicTacToe01.hasWon(currentMark)) {
                System.out.println(currentName + " wins!");
                break;
            }
            if (TicTacToe01.isDraw()) {
                System.out.println("The match is a draw!");
                break;
            }
            humanTurn = !humanTurn;
        }

        scanner.close();
    }
}
