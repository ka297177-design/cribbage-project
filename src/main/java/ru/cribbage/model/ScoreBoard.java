package ru.cribbage.model;

/** Модель дорожки-счётчика: позиция фишки равна числу набранных очков. */
public final class ScoreBoard {
    /** Финишная отметка классической партии. */
    public static final int FINISH_LINE = 121;
    private int position;
    /** Текущая позиция фишки на дорожке. */
    public int position() { return position; }
    /** Передвигает фишку вперёд на указанное число делений. */
    public void moveForward(int points) {
        if (points < 0) throw new IllegalArgumentException("Нельзя двигать фишку назад");
        position = Math.min(FINISH_LINE, position + points);
    }
}
