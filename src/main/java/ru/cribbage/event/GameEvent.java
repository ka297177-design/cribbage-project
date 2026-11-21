package ru.cribbage.event;

/** Событие игровой механики; отображение события оставлено внешнему слою. */
public record GameEvent(Type type, String message, int points, String player) {
    public enum Type { ROUND_STARTED, CARDS_DEALT, CARDS_DISCARDED, STARTER_REVEALED, CARD_PLAYED, POINTS_EARNED, GO, ROUND_ENDED, GAME_ENDED }
}
