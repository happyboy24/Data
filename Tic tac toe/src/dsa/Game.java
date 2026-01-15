public class Game {
    private Board board;
    private Player playerX;
    private Player playerO;

    private Player currentPlayer;
    private GameStatus gameResult;

    public Game() {
        board = new Board();
        playerX = new Player('X');
        playerO = new Player('O');
        currentPlayer = playerX;
        gameResult = GameStatus.IN_PROGRESS;
    }

    public Board getBoard() {
        return board;
    }
    public Player getCurrentPlayer() {
        return currentPlayer;
    }
    public GameStatus getGameResult() {
        return gameResult;
    }
    public GameStatus playTurn(int row, int col) {
        if(board.isFull()) {
            gameResult = GameStatus.IN_PROGRESS;
            return gameResult;
        }
        if(gameResult != GameStatus.IN_PROGRESS)
            return gameResult;

        boolean placed = board.placeSymbol(row, col, currentPlayer.getSymbol());
        if (!placed)
            return gameResult;

        if (board.hasWinSymbol(currentPlayer.getSymbol())) {
            gameResult = GameStatus.WIN;
            return gameResult;
        }

        if (board.isFull()) {
            gameResult = GameStatus.WIN;
            return gameResult;
        }

        switchPlayer();
        return gameResult;
        

    }
    public void switchPlayer() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }


}
