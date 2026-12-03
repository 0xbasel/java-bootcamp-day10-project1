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

        int roundOption = 1;
        try {
            System.out.println("""
                How many rounds you want to play:
                    1. One round
                    2. First to win two rounds:""");
            roundOption = in.nextInt();

            if (roundOption != 1 && roundOption != 2) {
                System.out.println("Since you chose a number that is not in the option, we defaulted to option 1 (one round)");
                roundOption = 1;
            }
        } catch (InputMismatchException e) {
            in.nextLine();
            System.out.println("Since you didn't input a number, we defaulted to option 1 (one round)");
        }

        int roundCount = 1;
        int userRounds = 0;
        int computerRounds = 0;

        int turnCount = 0;
        boolean userTurn = false;
        boolean newRound = true;

        while (true) {
            if (roundOption == 2 && (userRounds >= 2 || computerRounds >= 2)) {
                String winnerName = getWinner(userRounds);
                System.out.println(winnerName + " won the game, the first to reach 2 rounds win.");
                break;
            }

            if (turnCount >= 9) {
                displayBoard(board, turnCount);
                System.out.println("Draw !!!");
                if (roundOption == 1) {
                    break;
                }
                turnCount = 0;
                board = new String[3][3];
                roundCount++;
                newRound = true;
                continue;
            }

            if (roundOption == 2 && newRound) {
                System.out.println("Round #" + roundCount + " just started!");
                newRound = false;
            }

            displayBoard(board, turnCount);

            if (userTurn) {
                try {
                    System.out.println("Your turn");

                    System.out.print("Please enter your position (1-9): ");
                    int position = in.nextInt();

                    if (position < 1 || position > 9) {
                        System.out.println("Please enter a position between 1-9");
                        continue;
                    }

                    int row = getRow(position);
                    int column = getColumn(position);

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

                int randomPosition = getRandomPosition();
                int randomRow = getRow(randomPosition);
                int randomColumn = getColumn(randomPosition);

                // if not valid it will retry
                if (!isValidTurn(board, randomRow, randomColumn)) {
                    continue;
                }

                playTurn(board, userTurn, randomRow, randomColumn);
            }

            turnCount++;

            if (checkWin(board, userTurn)) {
                displayBoard(board, turnCount);
                if (userTurn) {
                    if (roundOption == 2) {
                        System.out.println("You won round #" + roundCount);
                    } else {
                        System.out.println("You won the game.");
                    }
                    userRounds++;
                } else {
                    if (roundOption == 2) {
                        System.out.println("Computer won round #" + roundCount);
                    } else {
                        System.out.println("Computer won the game.");
                    }
                    computerRounds++;
                }

                if (roundOption == 1) {
                    break;
                }

                turnCount = 0;
                board = new String[3][3];
                roundCount++;
                newRound = true;
            }

            userTurn = !userTurn;
        }
    }

    public static int getRow(int position) {
        return (position - 1) / 3 + 1;
    }

    public static int getColumn(int position) {
        return (position - 1) % 3 + 1;
    }

    public static String getWinner(int userRounds) {
        if (userRounds >= 2) {
            return "You";
        } else {
            return "Computer";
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

    public static int getRandomPosition() {
        Random random = new Random();
        return random.nextInt(1, 10);   // a random number between 1 and 9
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