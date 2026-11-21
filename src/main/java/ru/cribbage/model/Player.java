package ru.cribbage.model;

import java.util.*;

/** Игрок и его текущие карты/очки. */
public final class Player {
    private final String name;
    private final List<Card> hand = new ArrayList<>();
    private final ScoreBoard scoreBoard = new ScoreBoard();
    public Player(String name) { if (name == null || name.isBlank()) throw new IllegalArgumentException("Имя игрока не может быть пустым"); this.name = name; }
    public String name() { return name; }
    public List<Card> hand() { return List.copyOf(hand); }
    /** Возвращает очки игрока, то есть позицию его фишки на доске-счётчике. */
    public int score() { return scoreBoard.position(); }
    public void addCard(Card card) { hand.add(Objects.requireNonNull(card)); }
    public void removeCards(Collection<Card> cards) { if (!hand.containsAll(cards)) throw new IllegalArgumentException("У игрока нет одной или нескольких выбранных карт"); hand.removeAll(cards); }
    public void addPoints(int points) { if (points < 0) throw new IllegalArgumentException("Нельзя начислить отрицательное число очков"); scoreBoard.moveForward(points); }
    public void clearHand() { hand.clear(); }
}
