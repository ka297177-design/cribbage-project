package ru.cribbage.strategy;

import ru.cribbage.model.Card;
import java.util.List;
import java.util.Optional;

/**
 * Стратегия принимает решения, не изменяя состояние игры напрямую.
 */
public interface PlayerStrategy {
    /**
 * Выбирает две карты, которые игрок отправит в ящик.
 * @param hand текущая рука из шести карт
 * @return две выбранные карты
 */
    List<Card> chooseDiscards(List<Card> hand);
    /**
 * Выбирает допустимую карту для текущего хода либо возвращает пустой Optional для go.
 * @param hand карты в руке
 * @param currentCount текущая сумма розыгрыша
 * @return выбранная карта или пустой результат для go
 */
    Optional<Card> choosePlay(List<Card> hand, int currentCount);
}
