package com.isothermal;

import java.util.ArrayDeque;
import java.util.Deque;

import com.isothermal.model.Player;
import com.isothermal.model.PlayingPiece;
import com.isothermal.model.PlayingPieceO;
import com.isothermal.model.PlayingPieceX;

/**
 * Hello world!
 */
public final class App {
    private App() {
    }

    /**
     * Says hello to the world.
     * @param args The arguments of the program.
     */
    public static void main(String[] args) {
        PlayingPiece X=new PlayingPieceX();
        PlayingPiece O=new PlayingPieceO();
        Player p1=new Player("Ram",X);
        Player p2=new Player("Shyam", O);
        Deque<Player> players=new ArrayDeque<>();
        players.addLast(p1);
        players.addLast(p2);
        Game game=new Game(3, players);
        game.startGame();
    }
}
