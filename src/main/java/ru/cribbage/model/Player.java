package ru.cribbage.model;

import java.util.*;

/**
 * Игрок и его текущие карты/очки.
 */
public final class Player {
    private final String name;
    private final List<Card> hand = new ArrayList<>();
    private final ScoreBoard scoreBoard = new ScoreBoard();
    /**
 * Создаёт игрока с указанным непустым именем.
 * @param name имя игрока, не null и не пустое
 */
    public Player(String name) { if (name == null || name.isBlank()) throw new IllegalArgumentException("Имя игрока не может быть пустым"); this.name = name; }
    /**
 * Возвращает имя игрока.
 * @return имя игрока
 */
    public String name() { return name; }
    /**
 * Возвращает неизменяемую копию текущей руки игрока.
 * @return копия руки
 */
    public List<Card> hand() { return List.copyOf(hand); }
    /**
 * Возвращает очки игрока, то есть позицию его фишки на доске-счётчике.
 * @return количество очков
 */
    public int score() { return scoreBoard.position(); }
    /**
 * Добавляет карту в руку игрока.
 * @param card карта для добавления
 */
    public void addCard(Card card) { hand.add(Objects.requireNonNull(card)); }
    /**
 * Удаляет из руки указанные карты; отсутствующие карты приводят к исключению.
 * @param cards карты для удаления
 */
    public void removeCards(Collection<Card> cards) { if (!hand.containsAll(cards)) throw new IllegalArgumentException("У игрока нет одной или нескольких выбранных карт"); hand.removeAll(cards); }
    /**
 * Начисляет игроку неотрицательное количество очков.
 * @param points количество начисляемых очков
 */
    public void addPoints(int points) { if (points < 0) throw new IllegalArgumentException("Нельзя начислить отрицательное число очков"); scoreBoard.moveForward(points); }
    /**
 * Очищает руку перед следующей раздачей.
 */
    public void clearHand() { hand.clear(); }
}
