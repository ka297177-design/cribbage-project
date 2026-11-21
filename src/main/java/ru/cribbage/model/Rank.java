package ru.cribbage.model;

/** Достоинство карты и её значение при подсчёте до 31. */
public enum Rank {
    ACE("Туз", 1, 1), TWO("Двойка", 2, 2), THREE("Тройка", 3, 3), FOUR("Четвёрка", 4, 4),
    FIVE("Пятёрка", 5, 5), SIX("Шестёрка", 6, 6), SEVEN("Семёрка", 7, 7), EIGHT("Восьмёрка", 8, 8),
    NINE("Девятка", 9, 9), TEN("Десятка", 10, 10), JACK("Валет", 10, 10),
    QUEEN("Дама", 10, 10), KING("Король", 10, 10);
    private final String russianName;
    private final int pipValue;
    private final int order;
    Rank(String russianName, int pipValue, int order) { this.russianName = russianName; this.pipValue = pipValue; this.order = order; }
    public String russianName() { return russianName; }
    public int pipValue() { return pipValue; }
    public int order() { return order; }
}
