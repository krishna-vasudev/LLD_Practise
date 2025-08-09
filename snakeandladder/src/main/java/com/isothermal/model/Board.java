package com.isothermal.model;

import java.util.concurrent.ThreadLocalRandom;

public class Board {
    public Cell [][] board;
    private int size;
    private int ladderCnt;
    private int snakeCnt;
    public Board( int size, int ladderCnt, int snakeCnt) {
        this.board = new Cell[size][size];
        this.size = size;
        this.ladderCnt = ladderCnt;
        this.snakeCnt = snakeCnt;
        initializeBoard();
        generateSnakes();
        generateLadders();
    }

    private void initializeBoard(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board[i][j]=new Cell();
            }
        }
    }

    private void generateSnakes(){
        int i=0;
        while(i<this.snakeCnt){
            int start=ThreadLocalRandom.current().nextInt(5,size*size-5);
            int end=ThreadLocalRandom.current().nextInt(5,size*size-5);
            if(start<=end){
                continue;
            }
            int r=start/size,c=start%size;
            board[r][c].setJump(end);
            i++;
        }
    }

    private void generateLadders(){
        int i=0;
        while(i<this.ladderCnt){
            int start=ThreadLocalRandom.current().nextInt(5,size*size-5);
            int end=ThreadLocalRandom.current().nextInt(5,size*size-5);
            if(start>=end){
                continue;
            }
            int r=start/size,c=start%size;
            board[r][c].setJump(end);
            i++;
        }
    }

    public int getSize() {
        return size;
    }


}
