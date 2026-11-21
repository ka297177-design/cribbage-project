package ru.cribbage.model;

import java.util.*;

/**
 * Стандартная колода из 52 уникальных карт.
 */
public final class Deck {
    private final List<Card> cards;
    /**
 * Создаёт полную колоду из 52 уникальных карт.
 */
    public Deck() {
        cards = new ArrayList<>();
        for (Suit suit : Suit.values()) for (Rank rank : Rank.values()) cards.add(new Card(rank, suit));
    }
    /**
 * Перемешивает колоду переданным генератором случайных чисел.
 * @param random генератор случайных чисел
 */
    public void shuffle(Random random) { Collections.shuffle(cards, Objects.requireNonNull(random)); }
    /**
 * Извлекает и возвращает верхнюю карту; если колода пуста, выбрасывает исключение.
 * @return извлечённая карта
 */
    public Card draw() {
        if (cards.isEmpty()) throw new IllegalStateException("В колоде закончились карты");
        return cards.remove(cards.size() - 1);
    }
    /**
 * Возвращает количество карт, оставшихся в колоде.
 * @return количество оставшихся карт
 */
    public int size() { return cards.size(); }
}
