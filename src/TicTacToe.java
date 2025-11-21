import java.util.Scanner;

public class TicTacToe {

    static String[][] board = new String[3][3];

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String playerOne = "X";
        String playerTwo = "O";
        String winner = "";
        boolean playerOneTurn;
        boolean gameOver = false;
        boolean playAgain = false;
        boolean validMove;
        int chosenRow;
        int chosenColumn;

        do {
            clearBoard();
            playerOneTurn = true;
            gameOver = false;
            do {

                do {
                    validMove = false;
                    if (playerOneTurn) {
                        chosenRow = InputHelper.getRangeInt(scan, "Player One's turn, what row would you like to put your X (1-3)?:", 1, 3) - 1;
                        chosenColumn = InputHelper.getRangeInt(scan, "Now choose your column (1-3):", 1, 3) - 1;

                        if (isValidMove(chosenRow, chosenColumn)) {
                            board[chosenRow][chosenColumn] = playerOne;
                            playerOneTurn = false;
                            validMove = true;
                        }
                    } else {
                        chosenRow = InputHelper.getRangeInt(scan, "Player Two's turn, what row would you like to put your O (1-3)?:", 1, 3) - 1;
                        chosenColumn = InputHelper.getRangeInt(scan, "Now choose your column (1-3):", 1, 3) - 1;

                        if (isValidMove(chosenRow, chosenColumn)) {
                            board[chosenRow][chosenColumn] = playerTwo;
                            playerOneTurn = true;
                            validMove = true;
                        }
                    }
                } while (!validMove);

                displayBoard();

                if (isWin(playerOne)) {
                    winner = "Player One";
                    gameOver = true;
                } else if (isWin(playerTwo)) {
                    winner = "Player Two";
                    gameOver = true;
                } else if (isTie(playerOne, playerTwo)) {
                    winner = "Nobody";
                    gameOver = true;
                }


            } while (!gameOver);

            System.out.println("The winner is " + winner + "! Congratulations!");
            scan.nextLine();
            playAgain = InputHelper.getYNConfirm(scan, "Would you like to play again [Y/N]?");

        } while (playAgain);


    }

    private static void clearBoard() {
        for (int r = 0; r < board.length; r++){
            for (int c = 0; c < board[0].length; c++) {
                board[r][c] = "-";
            }
        }
        displayBoard();
    }

    private static void displayBoard() {
        for (int r = 0; r < board.length; r++){
            for (int c = 0; c < board[0].length; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
    }

    private static boolean isValidMove(int row, int col) {
        boolean valid = false;

        if (!board[row][col].equalsIgnoreCase("X") && !board[row][col].equalsIgnoreCase("O")){
            valid = true;
        }

        if (!valid) {
            System.out.println("Please enter a valid spot!");
        }

        return valid;
    }

    private static boolean isWin(String player) {
        boolean won = false;

        if (isColWin(player)){
            System.out.println("Column win!");
            won = true;
        } else if (isRowWin(player)) {
            System.out.println("Row win!");
            won = true;
        } else if (isDiagonalWin(player)) {
            System.out.println("Diagonal win!");
            won = true;
        }

        return won;
    }

    private static boolean isColWin(String player) {
        int totalMarksInCol = 0;
        boolean won = false;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j].equalsIgnoreCase(player)) {
                    totalMarksInCol++;
                }

                if (totalMarksInCol == 3) {
                    won = true;
                    break;
                }
            }
            totalMarksInCol = 0;
        }
        return won;
    }

    private static boolean isRowWin(String player) {
        int totalMarksInRow = 0;
        boolean won = false;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[j][i].equalsIgnoreCase(player)) {
                    totalMarksInRow++;
                }

                if (totalMarksInRow == 3) {
                    won = true;
                    break;
                }
            }

            totalMarksInRow = 0;
        }
        return won;
    }

    private static boolean isDiagonalWin(String player){
        boolean won = false;

        if (board[0][0].equalsIgnoreCase(player) && board[1][1].equalsIgnoreCase(player) && board[2][2].equalsIgnoreCase(player)) {
            won = true;
        } else if (board[2][0].equalsIgnoreCase(player) && board[1][1].equalsIgnoreCase(player) && board[0][2].equalsIgnoreCase(player)) {
            won = true;
        }

        return won;
    }

    private static boolean isTie(String player1, String player2) {
        boolean tie = false;
        int amountOfSpace = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j].equals("-")) {
                    amountOfSpace++;
                }
            }
        }

        if (!isWin(player1) && !isWin(player2) && amountOfSpace == 0) {
            tie = true;
        }

        return tie;
    }
}
