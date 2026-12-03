import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String[][] board = new String[3][3];

        System.out.println("""
                ----------------
                Tic Tac Toe Game
                ----------------""");

        int turnCount = 1;
        boolean userTurn = false;
        while (true) {
            if (turnCount >= 9) {
                System.out.println("Draw !!!");
            }

            displayBoard(board, turnCount);

            if (userTurn) {
                try {
                    System.out.println("Your turn");

                    System.out.print("Please enter row (1-3): ");
                    int row = in.nextInt();

                    if (row < 1 || row > 3) {
                        System.out.println("Please enter a row between 1 - 3");
                        continue;
                    }

                    System.out.print("Please enter column (1-3): ");
                    int column = in.nextInt();

                    if (column < 1 || column > 3) {
                        System.out.println("Please enter a column between 1 - 3");
                        continue;
                    }

                    if (!isValidTurn(board, row, column)) {
                        System.out.println("This row and column is already chosen!");
                        continue;
                    }

                    playTurn(board, userTurn, row, column);
                } catch (InputMismatchException e) {
                    in.nextLine();
                    System.out.println("Please enter a number");
                    continue;
                }
            } else {
                System.out.println("Computer turn");

                int randomRow = getRandomNumber();
                int randomColumn = getRandomNumber();

                // if not valid it will retry
                if (!isValidTurn(board, randomRow, randomColumn)) {
                    continue;
                }

                playTurn(board, userTurn, randomRow, randomColumn);
            }

            if (checkWin(board, userTurn)) {
                displayBoard(board, turnCount);
                if (userTurn) {
                    System.out.println("You won !!!!!");
                } else {
                    System.out.println("Computer won !!!!!");
                }
                break;
            }

            userTurn = !userTurn;
            turnCount++;
        }
    }

    public static boolean checkWin(String[][] board, boolean userTurn) {
        String turnLetter = getTurnLetter(userTurn);

        // check first diagonal
        if (turnLetter.equals(board[0][0])
                && turnLetter.equals(board[1][1])
                && turnLetter.equals(board[2][2])) {
            return true;
        }

        // check second diagonal
        if (turnLetter.equals(board[0][2])
                && turnLetter.equals(board[1][1])
                && turnLetter.equals(board[2][0])) {
            return true;
        }

        for (int i = 0; i < board.length; i++) {
            // check rows
            if (turnLetter.equals(board[i][0])
                    && turnLetter.equals(board[i][1])
                    && turnLetter.equals(board[i][2])) {
                return true;
            }

            // check columns
            if (turnLetter.equals(board[0][i]) && turnLetter.equals(board[1][i]) && turnLetter.equals(board[2][i])) {
                return true;
            }
        }

        return false;
    }

    public static String getTurnLetter(boolean userTurn) {
        String turnLetter = "X";
        if (userTurn) {
            turnLetter = "O";
        }
        return turnLetter;
    }

    public static void playTurn(String[][] board, boolean userTurn, int row, int column) {
        if (userTurn) {
            board[row - 1][column - 1] = "O";
        } else {
            board[row - 1][column - 1] = "X";
        }
    }

    public static boolean isValidTurn(String[][] board, int row, int column) {
        return board[row - 1][column - 1] == null;
    }

    // assuming the board is 3x3
    public static int getRandomNumber() {
        Random random = new Random();
        return random.nextInt(1, 4);   // a random number between 1 and 3
    }

    public static void displayBoard(String[][] board, int turnCount) {
        System.out.println("Turn count: " + turnCount);
        for (String[] row : board) {
            for (int i = 0; i < board.length; i++) {
                String column = row[i];
                if (column == null) {
                    column = "-";
                }

                if (i == board.length - 1) {
                    System.out.print(column);
                } else {
                    System.out.print(column + " | ");
                }
            }
            System.out.println();
        }
    }
}