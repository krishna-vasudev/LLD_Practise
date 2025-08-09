package com.isothermal.model;

public class Player {
    private String username;
    private int currPos;
    public Player(String username, int currPos) {
        this.username = username;
        this.currPos = currPos;
    }
    public String getUsername() {
        return username;
    }
    public int getCurrPos() {
        return currPos;
    }
    public void setCurrPos(int currPos) {
        this.currPos = currPos;
    }


}
