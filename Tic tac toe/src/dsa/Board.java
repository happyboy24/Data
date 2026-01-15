public class Board {
    private char[][] board;

    public Board() {
        board = new char[3][3];
        startStat();
    }

    private void startStat() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }
    }

    public boolean cellIsEmpty(int row, int col) {
        return board[row][col] == ' ';
    }

    public boolean placeSymbol(int row, int col, char symbol) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3)
            return false;

        if (board[row][col] != ' ')
            return false;

        board[row][col] = symbol;
        return true;
    }

    public boolean hasWinSymbol(char symbol) {
        for (int index = 0; index < 3; index++) {

            if (board[index][0] == symbol &&
                    board[index][1] == symbol &&
                    board[index][2] == symbol)
                return true;

            if (board[0][index] == symbol &&
                    board[1][index] == symbol &&
                    board[2][index] == symbol)
                return true;
        }

        return (board[0][0] == symbol &&
                board[1][1] == symbol &&
                board[2][2] == symbol) ||

                (board[0][2] == symbol &&
                board[1][1] == symbol &&
                board[2][0] == symbol);
    }


    public boolean isFull() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == ' ')
                    return false;
            }
        }
        return true;
    }
    public char[][] getBoard() {
        return board;
    }

}
