package com.isothermal.model;

import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    private int sides;
    private int noOfDices;
    public Dice(int sides, int noOfDices) {
        this.sides = sides;
        this.noOfDices = noOfDices;
    }

    public int rollDice(){
        int total=0,i=0;
        while(i<noOfDices){
            int val=ThreadLocalRandom.current().nextInt(1,sides+1);
            total+=val;
            i++;
        }

        return total;
    }
}
