package ru.cribbage.exception;
/**
 * Ошибка при попытке выполнить запрещённый правилами ход.
 */
public class InvalidMoveException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /**
 * Создаёт исключение с описанием нарушенного правила.
 * @param message описание причины ошибки
 */
    public InvalidMoveException(String message) { super(message); }
}
