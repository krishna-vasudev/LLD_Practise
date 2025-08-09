package com.isothermal;

import java.util.ArrayDeque;
import java.util.Deque;

import com.isothermal.model.Player;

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
        Player player1= new Player("debraj", 0);
        Player player2= new Player("agatya", 0);

        Deque<Player>players=new ArrayDeque<>();
        players.addFirst(player1);
        players.addFirst(player2);

        Game game=new Game(players, 20, 8, 8, 6, 2);
        game.startGame();
    }
}
