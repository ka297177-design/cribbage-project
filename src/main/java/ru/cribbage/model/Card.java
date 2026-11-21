package ru.cribbage.model;

import java.util.Objects;

/**
 * Неизменяемая игральная карта.
 * @param rank достоинство карты
 * @param suit масть карты
 */
public record Card(Rank rank, Suit suit) {
    /**
 * Проверяет, что достоинство и масть заданы.
 */
    public Card { Objects.requireNonNull(rank); Objects.requireNonNull(suit); }
    /**
 * Возвращает игровое значение карты при подсчёте суммы до 31.
 * @return значение карты от 1 до 10
 */
    public int value() { return rank.pipValue(); }
    /**
 * Возвращает удобное текстовое представление карты.
 */
    @Override public String toString() { return rank.russianName() + " " + suit.symbol(); }
}
