import java.util.Scanner;

public class Game {

    static Scanner sc = new Scanner(System.in);
    static char[][] mat;
    static int r, c;
    static char player = 'X';
    static int moves = 0;
    static String p1, p2;

    // Takes player names
    static void inputPlayers() {
        System.out.print("Enter Player 1 name: ");
        p1 = sc.next();
        System.out.print("Enter Player 2 name: ");
        p2 = sc.next();
    }

    // Takes matrix size with minimum validation
    static void inputSize() {
        while (true) {
            System.out.print("Enter rows: ");
            r = sc.nextInt();
            System.out.print("Enter columns: ");
            c = sc.nextInt();

            if (r >= 3 && c >= 3)
                break;
            else
                System.out.println("Board size must be at least 3 x 3");
        }
    }

    // Creates and initializes the board
    static void createBoard() {
        mat = new char[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                mat[i][j] = ' ';
            }
        }
    }

    // Displays the game board
    static void displayBoard() {
        System.out.println("\nCurrent Board:");
        System.out.print("   ");
        for (int j = 0; j < c; j++) {
            System.out.print(j + "   ");
        }
        System.out.println();

        for (int i = 0; i < r; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < c; j++) {
                System.out.print(mat[i][j]);
                if (j != c - 1)
                    System.out.print(" | ");
            }
            System.out.println();
        }
    }

    // Takes input from current player
    static void takeInput() {
        int row, col;
        String name = (player == 'X') ? p1 : p2;

        while (true) {
            System.out.print("\n" + name + " turn");
            System.out.print("\nEnter row: ");
            row = sc.nextInt();
            System.out.print("Enter column: ");
            col = sc.nextInt();

            if (row >= 0 && row < r && col >= 0 && col < c && mat[row][col] == ' ') {
                mat[row][col] = player;
                moves++;
                break;
            } else {
                System.out.println("Invalid move, try again");
            }
        }
    }

    // Checks whether current player has won
    static boolean checkWin() {

        for (int i = 0; i < r; i++) {
            int count = 0;
            for (int j = 0; j < c; j++) {
                if (mat[i][j] == player)
                    count++;
            }
            if (count == c)
                return true;
        }

        for (int j = 0; j < c; j++) {
            int count = 0;
            for (int i = 0; i < r; i++) {
                if (mat[i][j] == player)
                    count++;
            }
            if (count == r)
                return true;
        }

        if (r == c) {
            int d1 = 0, d2 = 0;
            for (int i = 0; i < r; i++) {
                if (mat[i][i] == player)
                    d1++;
                if (mat[i][r - i - 1] == player)
                    d2++;
            }
            if (d1 == r || d2 == r)
                return true;
        }

        return false;
    }

    // Switches player turn
    static void changePlayer() {
        if (player == 'X')
            player = 'O';
        else
            player = 'X';
    }

    // Controls the game flow
    static void playGame() {
        boolean win;

        while (true) {
            displayBoard();
            takeInput();
            win = checkWin();

            if (win) {
                String winner = (player == 'X') ? p1 : p2;
                System.out.println("\n" + winner + " WON");
                break;
            }

            if (moves == r * c) {
                System.out.println("\nMatch Draw");
                break;
            }

            changePlayer();
        }
    }

    // Program execution starts here
    public static void main(String[] args) {

        System.out.println("===== TIC TAC TOE GAME =====");
        System.out.println("Instructions:");
        System.out.println("1. This is a two-player game");
        System.out.println("2. Enter row and column numbers to place your move");
        System.out.println("3. Minimum board size is 3 x 3");
        System.out.println("4. Same row, column or diagonal wins the game");
        System.out.println("================================");

        inputPlayers();
        inputSize();
        createBoard();
        playGame();
    }
}