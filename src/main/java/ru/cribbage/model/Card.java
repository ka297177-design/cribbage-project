package ru.cribbage.model;

import java.util.Objects;

/** Неизменяемая игральная карта. */
public record Card(Rank rank, Suit suit) {
    public Card { Objects.requireNonNull(rank); Objects.requireNonNull(suit); }
    public int value() { return rank.pipValue(); }
    @Override public String toString() { return rank.russianName() + " " + suit.symbol(); }
}
