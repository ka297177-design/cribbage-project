package ru.cribbage.model;

/**
 * Модель дорожки-счётчика: позиция фишки равна числу набранных очков.
 */
public final class ScoreBoard {
    /**
 * Финишная отметка классической партии.
 */
    public static final int FINISH_LINE = 121;
    private int position;

    /**
 * Создаёт счётчик с фишкой на стартовой позиции.
 */
    public ScoreBoard() {}

    /**
 * Возвращает текущую позицию фишки.
 * @return позиция от 0 до 121
 */
    public int position() { return position; }

    /**
 * Передвигает фишку вперёд, не позволяя ей выйти за финишную отметку 121.
 * @param points количество делений для перемещения
 */
    public void moveForward(int points) {
        if (points < 0) throw new IllegalArgumentException("Нельзя двигать фишку назад");
        position = Math.min(FINISH_LINE, position + points);
    }
}
