package ru.cribbage.model;

import java.util.*;

/** Стандартная колода из 52 уникальных карт. */
public final class Deck {
    private final List<Card> cards;
    public Deck() {
        cards = new ArrayList<>();
        for (Suit suit : Suit.values()) for (Rank rank : Rank.values()) cards.add(new Card(rank, suit));
    }
    public void shuffle(Random random) { Collections.shuffle(cards, Objects.requireNonNull(random)); }
    public Card draw() {
        if (cards.isEmpty()) throw new IllegalStateException("В колоде закончились карты");
        return cards.remove(cards.size() - 1);
    }
    public int size() { return cards.size(); }
}
