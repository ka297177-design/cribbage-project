package ru.cribbage.event;

/**
 * Событие игровой механики; отображение события оставлено внешнему слою.
 * @param type тип произошедшего события
 * @param message человекочитаемое описание события
 * @param points количество начисленных очков, если событие связано с начислением
 * @param player имя игрока, связанного с событием, или пустая строка
 */
public record GameEvent(Type type, String message, int points, String player) {
    /**
 * Категории событий, формируемых игровым движком.
 */
    public enum Type {
        /** Началась новая раздача. */ ROUND_STARTED,
        /** Карты розданы игрокам. */ CARDS_DEALT,
        /** Игрок отправил карты в ящик. */ CARDS_DISCARDED,
        /** Открыта стартовая карта. */ STARTER_REVEALED,
        /** Игрок выложил карту. */ CARD_PLAYED,
        /** Игрок получил очки. */ POINTS_EARNED,
        /** Игрок объявил go. */ GO,
        /** Раздача завершена. */ ROUND_ENDED,
        /** Партия завершена. */ GAME_ENDED
    }
}
