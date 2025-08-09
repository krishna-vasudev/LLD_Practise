package com.isothermal.model;

public class PlayingPiece {
    private PlayingPieceType symbol;
    private String name;
    public PlayingPiece(PlayingPieceType symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }
    public PlayingPieceType getSymbol() {
        return symbol;
    }
    public String getName() {
        return name;
    }
    @Override
    public String toString() {
        return ""+symbol;
    }



}
