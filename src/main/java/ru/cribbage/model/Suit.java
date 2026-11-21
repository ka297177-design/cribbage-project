package ru.cribbage.model;

/** Масть игральной карты. */
public enum Suit {
    CLUBS("трефы", "♣"), DIAMONDS("бубны", "♦"), HEARTS("червы", "♥"), SPADES("пики", "♠");
    private final String russianName;
    private final String symbol;
    Suit(String russianName, String symbol) { this.russianName = russianName; this.symbol = symbol; }
    public String russianName() { return russianName; }
    public String symbol() { return symbol; }
}
