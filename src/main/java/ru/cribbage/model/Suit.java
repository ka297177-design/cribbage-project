package ru.cribbage.model;

/**
 * Масть игральной карты.
 */
public enum Suit {
    /** Трефовая масть. */ CLUBS("трефы", "♣"),
    /** Бубновая масть. */ DIAMONDS("бубны", "♦"),
    /** Червовая масть. */ HEARTS("червы", "♥"),
    /** Пиковая масть. */ SPADES("пики", "♠");
    private final String russianName;
    private final String symbol;
    Suit(String russianName, String symbol) { this.russianName = russianName; this.symbol = symbol; }
    /**
 * Возвращает русское название масти.
 * @return название масти
 */
    public String russianName() { return russianName; }
    /**
 * Возвращает символьное обозначение масти.
 * @return символ масти
 */
    public String symbol() { return symbol; }
}
