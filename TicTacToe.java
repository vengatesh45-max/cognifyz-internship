import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char playAgain;

        do 
        {
            initializeBoard();
            char currentPlayer = 'X';
            boolean gameOver = false;

            while (!gameOver) 
            {
                printBoard();
                System.out.println("Player " + currentPlayer + "'s turn.");

                int row, col;

                while (true) 
                {
                    System.out.print("Enter row (1-3): ");
                    row = scanner.nextInt() - 1;
                    System.out.print("Enter column (1-3): ");
                    col = scanner.nextInt() - 1;

                    if (isValidMove(row, col)) 
                    {
                        board[row][col] = currentPlayer;
                        break;
                    }  
                    else
                    {
                        System.out.println("Invalid move. Try again.");
                    }
                }

                if (checkWin(currentPlayer)) 
                {
                    printBoard();
                    System.out.println("🎉 Player " + currentPlayer + " wins!");
                    gameOver = true;
                } 
                else if (isBoardFull()) 
                {
                    printBoard();
                    System.out.println("It's a draw!");
                    gameOver = true;
                }
                else 
                {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("Play again? (y/n): ");
            playAgain = scanner.next().toLowerCase().charAt(0);

        } while (playAgain == 'y');

        scanner.close();
        System.out.println("Thanks for playing!");
    }

    static void initializeBoard() 
    {
        for (int i = 0; i < 3; i++) 
            {
            for (int j = 0; j < 3; j++) 
            {
                board[i][j] = ' ';
            }
        }
    }

    static void printBoard() 
    {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) 
        {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) 
            {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    static boolean isValidMove(int row, int col) 
    {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == ' ';
    }

    static boolean checkWin(char player) 
    {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) 
            {
                return true;
            }
        }

        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
               (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    static boolean isBoardFull() 
    {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') 
                {
                    return false;
                }
            }
        }
        return true;
    }
}

