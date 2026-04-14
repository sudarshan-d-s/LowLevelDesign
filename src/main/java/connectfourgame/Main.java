package connectfourgame;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Player player1 = new Player("sud", DiscColor.BLACK_);
        Player player2 = new Player("pap", DiscColor.YELLOW);

        ConnectFourGame game = new ConnectFourGame(6, 7, player1, player2);

        Scanner scanner = new Scanner(System.in);

        while(game.getGameStatus() == GameStatus.IN_PROGRESS){
            System.out.println("Player "+game.getCurrentPlayer().name()+" to move. Enter column number (1 to 7)");
            int column = scanner.nextInt() - 1;// 0 based dimensions being used internally
            System.out.println(column);

            boolean moveSuccess = game.makeMove(game.getCurrentPlayer(), column);

            if(!moveSuccess){
                System.out.println("Invalid move!, Please try moving again");
            } else{
                for(String arr[] : game.getBoard()){
                    System.out.println(Arrays.toString(arr));
                }
            }

        }

        if(game.getGameStatus() == GameStatus.DRAW){
            System.out.println("The game has been drawn!");
            return;
        }

        System.out.println("Player "+game.getWinner().name()+" has won the game!");

    }
}
