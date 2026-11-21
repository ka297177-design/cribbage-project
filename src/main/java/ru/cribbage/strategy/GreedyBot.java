package ru.cribbage.strategy;

import ru.cribbage.model.*;
import java.util.*;

/**
 * Простая детерминированная стратегия для автоматического прогона партии.
 */
public final class GreedyBot implements PlayerStrategy {
    /** Создаёт простого детерминированного бота. */
    public GreedyBot() {}
    @Override public List<Card> chooseDiscards(List<Card> hand) {
        if (hand.size() != 6) throw new IllegalArgumentException("Для выбора сброса требуется шесть карт");
        return hand.stream().sorted(Comparator.comparingInt(Card::value).thenComparing(c -> c.rank().order())).limit(2).toList();
    }
    @Override public Optional<Card> choosePlay(List<Card> hand, int currentCount) {
        return hand.stream().filter(c -> currentCount + c.value() <= 31)
                .min(Comparator.comparingInt(Card::value).thenComparing(c -> c.rank().order()));
    }
}
