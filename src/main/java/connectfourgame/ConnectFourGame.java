package connectfourgame;

public class ConnectFourGame {

    private final Board board;
    private final Player player1;
    private final Player player2;
    private GameStatus gameStatus;
    private Player currentPlayer;
    private Player winner;

    public ConnectFourGame(int rows, int columns, Player player1, Player player2){
        this.board = new Board(rows, columns);
        this.player1 = player1;
        this.player2 = player2;
        this.gameStatus = GameStatus.IN_PROGRESS;
        this.currentPlayer = player1;
    }

    public boolean makeMove(Player player, int column){
        if(this.gameStatus != GameStatus.IN_PROGRESS){
            return false;
        }
        if(player != this.currentPlayer){
            return false;
        }

        if(!board.canPlace(column)){
            return false;
        }

        int row = board.placeDisk(player, column);

        if(row == -1){
            return false;
        }

        if(board.isWon(row, column)){
            this.gameStatus = GameStatus.WON;
            this.winner = player;
            return true;
        }

        if(board.isFull()){
            this.gameStatus = GameStatus.DRAW;
            return true;
        }

        this.currentPlayer = (player == player1) ? player2 : player1;

        return true;
    }

    public GameStatus getGameStatus(){
        return this.gameStatus;
    }

    public Player getCurrentPlayer(){
        return this.currentPlayer;
    }

    public Player getWinner(){
        return this.winner;
    }

    public String[][] getBoard(){
        return this.board.getBoard();
    }

}
