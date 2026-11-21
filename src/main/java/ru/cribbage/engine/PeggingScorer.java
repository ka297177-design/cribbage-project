package ru.cribbage.engine;

import ru.cribbage.model.*;
import java.util.*;

/**
 * Подсчёт очков непосредственно во время выкладывания карт.
 */
public final class PeggingScorer {
    private PeggingScorer() {}
    /**
 * Начисляет очки за 15, 31, одинаковые достоинства и последовательность в конце розыгрыша.
 * @param sequence карты текущего счёта
 * @return количество очков за последнюю карту
 */
    public static int score(List<Card> sequence) {
        if (sequence.isEmpty()) return 0;
        int total = sequence.stream().mapToInt(Card::value).sum();
        int points = total == 15 || total == 31 ? 2 : 0;
        int same = 1;
        for (int i = sequence.size() - 2; i >= 0 && sequence.get(i).rank() == sequence.getLast().rank(); i--) same++;
        if (same == 2) points += 2; else if (same == 3) points += 6; else if (same == 4) points += 12;
        for (int length = sequence.size(); length >= 3; length--) {
            List<Card> tail = sequence.subList(sequence.size() - length, sequence.size());
            Set<Integer> distinct = new HashSet<>(); tail.forEach(c -> distinct.add(c.rank().order()));
            if (distinct.size() == length) {
                List<Integer> sorted = distinct.stream().sorted().toList();
                boolean consecutive = true;
                for (int i = 1; i < sorted.size(); i++) if (sorted.get(i) != sorted.get(i - 1) + 1) consecutive = false;
                if (consecutive) { points += length; break; }
            }
        }
        return points;
    }
}
