package com.isothermal;

import java.util.Deque;
import java.util.List;
import java.util.Scanner;

import com.isothermal.model.Board;
import com.isothermal.model.Player;

import javafx.util.Pair;

public class Game {
    Board board;
    Deque<Player>players;
    public Game(int size,Deque<Player> players) {
        this.board = new Board(size);
        this.players = players;
    }

    public void startGame(){
        boolean canWin=true;
        while (canWin) {
            board.printBoard();
            List<Pair<Integer,Integer>>freeCells=board.getFreeCells();
            if(freeCells.size()==0){
                canWin=false;
                continue;
            }
            Player p=players.pollFirst();
            Pair<Integer,Integer>cell=enterCellNoToInsert(p);
            boolean canAdd=board.addPiece(cell.getKey(), cell.getValue(), p.getPiece());
            if(!canAdd){
                players.addFirst(p);
                System.out.println("Invalid Attempt!This cell is not Empty..Try Again");
                continue;
            }
            players.addLast(p);
            if(isCurrentPlayerWinner(cell.getKey(), cell.getValue(), p)){
                System.out.println(p.getName()+" with"+p.getPiece()+" piece is Winner");
                return;
            }

        }
        System.out.println("Tie");
    }

    private Pair<Integer,Integer> enterCellNoToInsert(Player p){
        System.out.println("It is turn of "+p.getName()+" with"+p.getPiece()+" pieces");
        Scanner scanner = new Scanner(System.in);
        int x=scanner.nextInt();
        int y=scanner.nextInt();
        // scanner.close();
        return new Pair<Integer,Integer>(x,y);
    }

    private boolean isCurrentPlayerWinner(int x, int y,Player p){
        boolean cRow=true;
        for(int j=0;j<board.getSize();j++){
            if(this.board.board[x][j]!=p.getPiece()){
                cRow=false;
                break;
            }
        }

        if(cRow){
            return cRow;
        }

        boolean cCol=true;
        for(int j=0;j<board.getSize();j++){
            if(this.board.board[j][y]!=p.getPiece()){
                cCol=false;
                break;
            }
        }

        if(cCol){
            return cCol;
        }

        int i=0,j=0;
        boolean cD1=true;
        while(i<board.getSize()){
            if(this.board.board[i][j]!=p.getPiece()){
                cD1=false;
                break;
            }
            i++;
            j++;
        }

        if(cD1){
            return cD1;
        }

        i=0;
        j=board.getSize()-1;
        boolean cD2=true;
        while(i<board.getSize()){
            if(this.board.board[i][j]!=p.getPiece()){
                cD2=false;
                break;
            }
            i++;
            j--;
        }

        return cD2;
    }


}
