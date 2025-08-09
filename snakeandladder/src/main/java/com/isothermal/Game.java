package com.isothermal;



import java.util.Deque;

import com.isothermal.model.Board;
import com.isothermal.model.Dice;
import com.isothermal.model.Player;

public class Game {
    Deque<Player>players;
    Board board;
    Dice dice;
    Game(Deque<Player>players,int boardSize,int ladderCnt,int snakeCnt,int diceSides,int noOfDices){
        this.players=players;
        board=new Board(boardSize, ladderCnt, snakeCnt);
        dice=new Dice(diceSides, noOfDices);
    }

    public void startGame(){
        while(true){
            Player turn=players.removeFirst();
            int currPos=turn.getCurrPos();
            int diceRollVal=dice.rollDice();
            int newPos=currPos+diceRollVal;
            System.out.println(turn.getUsername()+" new position is "+newPos);
            newPos=changePosWhenJumpFound(newPos, board.getSize());
            if(newPos==board.getSize()*board.getSize()){
                System.out.println(turn.getUsername()+" is winner!");
                break;
            }
            if(!(newPos>board.getSize()*board.getSize()))
                turn.setCurrPos(newPos);
            players.addLast(turn);
        }
    }

    private int changePosWhenJumpFound(int newPos,int side){
        int r=newPos/side;
        int c=newPos%side;
        if(newPos>=board.getSize()*board.getSize()){
            return newPos;
        }
        if(board.board[r][c].getJump()==-1){
            return newPos;
        }

        if(board.board[r][c].getJump()>newPos){
            System.out.println("Ladder");
        }
        else{
            System.out.println("Snake");
        }
        System.out.println("Revised new position is "+board.board[r][c].getJump());

        return board.board[r][c].getJump();
    }
}
