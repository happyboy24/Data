import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        Scanner input = new Scanner(System.in);

        while (game.getGameResult() == GameStatus.IN_PROGRESS){
            myBoard(game.getBoard().getBoard());
            System.out.println("Player enter row and column (0-0): ");

            int row = input.nextInt();
            int col = input.nextInt();

            game.playTurn(row, col);
        }

        myBoard(game.getBoard().getBoard());

        if (game.getGameResult() == GameStatus.WIN) {
            System.out.println("Player " + game.getCurrentPlayer().getSymbol()+ "  Idiot you Win");
        } else {
            System.out.println("Draw");
        }

    }

    private static void myBoard(char[][] board) {
        System.out.println("-------------");
        for (int row = 0; row < 3; row++) {
            System.out.print("| ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }


    }
}
