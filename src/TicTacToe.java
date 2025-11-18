import java.util.Scanner;

public class TicTacToe {

    static String[][] board = new String[3][3];

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String playerOne = "X";
        String playerTwo = "O";
        String winner = "";
        boolean playerOneTurn = true;
        boolean gameOver = false;
        boolean playAgain = false;
        int chosenRow;
        int chosenColumn;

        do {
            do {
                clearBoard();

                do {
                    if (playerOneTurn) {
                        chosenRow = InputHelper.getRangeInt(scan, "Player One's turn, what row would you like to put your X (1-3)?:", 1, 3) - 1;
                        chosenColumn = InputHelper.getRangeInt(scan, "Now choose your column (1-3):", 1, 3) - 1;
                        if (isValidMove(chosenRow, chosenColumn)) {
                            board[chosenRow][chosenColumn] = playerOne;
                            playerOneTurn = false;
                        }
                    } else {
                        chosenRow = InputHelper.getRangeInt(scan, "Player Two's turn, what row would you like to put your O (1-3)?:", 1, 3) - 1;
                        chosenColumn = InputHelper.getRangeInt(scan, "Now choose your column (1-3):", 1, 3) - 1;

                        board[chosenRow][chosenColumn] = playerTwo;


                        if (isValidMove(chosenRow, chosenColumn)) {
                            board[chosenRow][chosenColumn] = playerOne;
                            playerOneTurn = true;
                        }
                    }
                } while (!isValidMove(chosenRow, chosenColumn));

                displayBoard();

                if (isWin(playerOne)) {
                    winner = "Player One";
                    gameOver = true;
                } else if (isWin(playerTwo)) {
                    winner = "Player Two";
                    gameOver = true;
                }


            } while (!gameOver);

            System.out.println("The winner is " + winner + "! Congratulations!");
            playAgain = InputHelper.getYNConfirm(scan, "Would you like to play again [Y/N]?");

        } while (!playAgain);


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
        boolean valid;
        if (row <= board.length) {
            if (col <= board[0].length) {
                if (!board[row][col].equalsIgnoreCase("X") && !board[row][col].equalsIgnoreCase("O")){
                    valid = true;
                } else {
                    valid = false;
                }
            } else {
                valid = false;
            }
        } else {
            valid = false;
        }

        if (valid == false) {
            System.out.println("Please enter a valid spot!");
        }

        return valid;
    }

    private static boolean isWin(String player) {
        boolean won = false;

        if (isColWin(player) || isRowWin(player) || isDiagonalWin(player)){
            won = true;
        }

        return won;
    }

    private static boolean isColWin(String player) {
        int totalMarksInCol = 0;
        boolean won = false;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[j][i].equalsIgnoreCase(player)) {
                    totalMarksInCol++;
                }

                if (totalMarksInCol == 3) {
                    won = true;
                    break;
                }
            }
        }
        return won;
    }

    private static boolean isRowWin(String player) {
        int totalMarksInRow = 0;
        boolean won = false;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j].equalsIgnoreCase(player)) {
                    totalMarksInRow++;
                }

                if (totalMarksInRow == 3) {
                    won = true;
                    break;
                }
            }
        }
        return won;
    }

    private static boolean isDiagonalWin(String player){
        int totalMarksInDiag = 0;
        boolean won = false;
        for (int i = 0; i < board.length; i++) {
            if (board[i][i].equalsIgnoreCase(player)) {
                totalMarksInDiag++;
            }

            if (totalMarksInDiag == 3) {
                won = true;
                break;
            }
        }

        if (won == false) {
            for (int i = 0; i < board.length; i++) {

                for (int j = board.length; j > 0; j--) {
                    if (board[i][j].equalsIgnoreCase(player)) {
                        totalMarksInDiag++;
                    }

                    if (totalMarksInDiag == 3) {
                        won = true;
                        break;
                    }
                }
            }
        }
        return won;
    }

    private boolean isTie(String player1, String player2) {
        boolean tie = false;

        if (!isWin(player1) && !isWin(player2)) {
            tie = true;
        }

        return tie;
    }
}
