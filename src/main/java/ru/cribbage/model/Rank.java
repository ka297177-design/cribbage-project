package ru.cribbage.model;

/**
 * Достоинство карты и её значение при подсчёте до 31.
 */
public enum Rank {
    /** Туз, младшее достоинство в последовательностях. */ ACE("Туз", 1, 1),
    /** Двойка. */ TWO("Двойка", 2, 2),
    /** Тройка. */ THREE("Тройка", 3, 3),
    /** Четвёрка. */ FOUR("Четвёрка", 4, 4),
    /** Пятёрка. */ FIVE("Пятёрка", 5, 5),
    /** Шестёрка. */ SIX("Шестёрка", 6, 6),
    /** Семёрка. */ SEVEN("Семёрка", 7, 7),
    /** Восьмёрка. */ EIGHT("Восьмёрка", 8, 8),
    /** Девятка. */ NINE("Девятка", 9, 9),
    /** Десятка. */ TEN("Десятка", 10, 10),
    /** Валет. */ JACK("Валет", 10, 11),
    /** Дама. */ QUEEN("Дама", 10, 12),
    /** Король, старшее достоинство. */ KING("Король", 10, 13);
    private final String russianName;
    private final int pipValue;
    private final int order;
    Rank(String russianName, int pipValue, int order) { this.russianName = russianName; this.pipValue = pipValue; this.order = order; }
    /**
 * Возвращает русское название достоинства.
 * @return русское название
 */
    public String russianName() { return russianName; }
    /**
 * Возвращает игровое значение достоинства для суммирования.
 * @return значение от 1 до 10
 */
    public int pipValue() { return pipValue; }
    /**
 * Возвращает порядковый номер достоинства для поиска последовательностей (туз младший).
 * @return порядковый номер от 1 до 13
 */
    public int order() { return order; }
}
