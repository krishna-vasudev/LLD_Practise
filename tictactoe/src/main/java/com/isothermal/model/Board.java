package com.isothermal.model;
import java.util.ArrayList;
import java.util.List;

import javafx.util.Pair;

public class Board {
    public PlayingPiece[][] board;
    int size;
    public int getSize() {
        return size;
    }

    public Board(int size) {
        this.size = size;
        board=new PlayingPiece[size][size];
    }

    public boolean addPiece(int x,int y,PlayingPiece pp){
        if(this.board[x][y]!=null){
            return false;
        }
        this.board[x][y]=pp;
        return true;
    }

    public List<Pair<Integer,Integer>> getFreeCells(){
        List<Pair<Integer,Integer>>freeCells=new ArrayList<>();
        for(int i=0;i<this.size;i++){
            for(int j=0;j<this.size;j++){
                if(this.board[i][j]==null){
                    freeCells.add(new Pair<Integer,Integer>(i,j));
                }
            }
        }

        return freeCells;
    }

    public void printBoard(){
        for(int i=0;i<this.size;i++){
            // System.out.print("|  ");
            for(int j=0;j<this.size;j++){
                if(board[i][j]!=null)
                    System.out.print("| "+board[i][j].getSymbol());
                else
                    System.out.print("|  ");
            }
            System.out.println("|");
        }
    }


}
