import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String[][] board = new String[3][3];

        System.out.println("""
                =================================
                Tic Tac Toe Game
                
                Instructions:
                    1. Don't choose a position that already chosen.
                    2. Win by occupying the row, column or any diagonal.
                    3. Have fun!
                =================================""");

        int roundOption = 1;
        try {
            System.out.println("""
                    =================================
                    How many rounds you want to play:
                        1. One round
                        2. First to win two rounds:
                    =================================""");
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
        boolean userTurn = true;
        String userLetter = "";
        boolean newRound = true;
        boolean justStarted = true;
        boolean invalidTurn = false;
        boolean roundStarterUser = true;

        while (true) {
            if (roundOption == 2 && isWinRoundsReached(userRounds, computerRounds)) {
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
                roundStarterUser = !roundStarterUser;
                userTurn = roundStarterUser;
                continue;
            }

            // the game still up, win condition not reached
            if (newRound && !justStarted && !isWinRoundsReached(userRounds, computerRounds)) {
                System.out.println("Since no one reached 2 rounds win yet, another round started.");
            }

            if (justStarted) {
                // here we will ask the user for his letter and who will start first.
                System.out.print("Please choose your letter X or O: ");
                String letter = in.next().toUpperCase();    // if the user entered o it will be O

                try {
                    validateLetter(letter);
                } catch (Exception e) {
                    System.out.println(e.getMessage());

                    // we reset the iteration and ask the user again for his letter
                    continue;
                }

                userLetter = letter;

                try {
                    System.out.println("""
                            Choose who will start first:
                                1. You
                                2. Computer""");
                    int startFirstOption = in.nextInt();

                    if (startFirstOption == 2) {
                        userTurn = false;
                    }

                    roundStarterUser = userTurn;
                } catch (InputMismatchException e) {
                    in.nextLine();
                    System.out.println("Since you entered an invalid option, we defaulted to user turn.");
                }

                justStarted = false;
            }

            if (newRound) {
                printRoundDetails(roundCount, userRounds, computerRounds, userLetter);
                newRound = false;
            }

            if (!invalidTurn) {
                displayBoard(board, turnCount);
            }

            if (userTurn) {
                try {
                    if (!invalidTurn) {
                        System.out.println("Your turn");
                    }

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
                        invalidTurn = true;
                        continue;
                    }

                    playTurn(board, userTurn, userLetter, row, column);
                    invalidTurn = false;
                } catch (InputMismatchException e) {
                    in.nextLine();
                    System.out.println("Please enter a number");
                    continue;
                }
            } else {
                if (!invalidTurn) {
                    System.out.println("Computer turn");
                }

                int randomPosition = getRandomPosition();
                int randomRow = getRow(randomPosition);
                int randomColumn = getColumn(randomPosition);

                // if not valid it will retry
                if (!isValidTurn(board, randomRow, randomColumn)) {
                    invalidTurn = true;
                    continue;
                }

                playTurn(board, userTurn, userLetter, randomRow, randomColumn);
                invalidTurn = false;
            }

            turnCount++;

            if (checkWin(board, userTurn, userLetter)) {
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
                roundStarterUser = !roundStarterUser;
                userTurn = roundStarterUser;
                continue;
            }

            userTurn = !userTurn;
        }
    }

    public static boolean isWinRoundsReached(int userRounds, int computerRounds) {
        return userRounds >= 2 || computerRounds >= 2;
    }

    public static void printRoundDetails(int roundCount, int userRounds, int computerRounds, String userLetter) {
        System.out.println("Round #" + roundCount + " has just started.");
        System.out.println("=================================");
        System.out.println(" Your wins (rounds): " + userRounds);
        System.out.println(" Computer wins (rounds): " + computerRounds);
        System.out.println("=================================");
        System.out.println("Your letter: " + getTurnLetter(true, userLetter));
        System.out.println("Computer letter: " + getTurnLetter(false, userLetter));
        System.out.println("=================================");
    }

    public static void validateLetter(String letter) throws Exception {
        if (!letter.equalsIgnoreCase("X") && !letter.equalsIgnoreCase("O")) {
            throw new Exception("Please choose a valid letter X or O.");
        }
    }

    public static int getRow(int position) {
        return (position - 1) / 3;
    }

    public static int getColumn(int position) {
        return (position - 1) % 3;
    }

    public static String getWinner(int userRounds) {
        if (userRounds >= 2) {
            return "You";
        } else {
            return "Computer";
        }
    }

    public static boolean checkWin(String[][] board, boolean userTurn, String userLetter) {
        String turnLetter = getTurnLetter(userTurn, userLetter);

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

    public static String getTurnLetter(boolean userTurn, String userLetter) {
        if (userTurn) {
            return userLetter;
        }

        if (userLetter.equalsIgnoreCase("O")) {
            return "X";
        } else {
            return "O";
        }
    }

    public static void playTurn(String[][] board, boolean userTurn, String userLetter, int row, int column) {
        String turnLetter = getTurnLetter(userTurn, userLetter);
        if (userTurn) {
            board[row][column] = turnLetter;
        } else {
            board[row][column] = turnLetter;
        }
    }

    public static boolean isValidTurn(String[][] board, int row, int column) {
        return board[row][column] == null;
    }

    public static int getRandomPosition() {
        Random random = new Random();
        return random.nextInt(1, 10);   // a random number between 1 and 9
    }

    public static void displayBoard(String[][] board, int turnCount) {
        System.out.println("=================================");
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
        System.out.println("=================================");
    }
}