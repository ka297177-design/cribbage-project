package ru.cribbage.strategy;

import ru.cribbage.model.Card;
import java.util.List;
import java.util.Optional;

/** Стратегия принимает решения, не изменяя состояние игры напрямую. */
public interface PlayerStrategy {
    List<Card> chooseDiscards(List<Card> hand);
    Optional<Card> choosePlay(List<Card> hand, int currentCount);
}
