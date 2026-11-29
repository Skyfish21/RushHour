package hu.szte.rushhour;

import hu.szte.rushhour.model.Board;
import hu.szte.rushhour.service.Game;
import hu.szte.rushhour.service.BoardLoader;
import hu.szte.rushhour.database.DatabaseManager;

public class Main {

    public static void main(String[] args) {

        DatabaseManager databaseManager =
                new DatabaseManager();

        databaseManager.initializeDatabase();

        BoardLoader loader =
                new BoardLoader();

        Board board =
                loader.loadBoard("board.txt");

        Game game =
                new Game(board);
        game.start();
    }



}
