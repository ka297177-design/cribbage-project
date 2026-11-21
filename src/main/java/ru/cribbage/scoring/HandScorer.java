package ru.cribbage.scoring;

import ru.cribbage.model.*;
import java.util.*;
import java.util.stream.IntStream;

/**
 * Подсчёт очков руки или ящика по правилам криббеджа.
 */
public final class HandScorer {
    private HandScorer() {}

    /**
 * Возвращает сумму очков за 15, пары, последовательности, флеш и валета.
 * @param hand четыре карты игрока
 * @param starter вскрытая карта
 * @param crib true, если подсчитывается ящик дилера
 * @return суммарное количество очков
 */
    public static int score(List<Card> hand, Card starter, boolean crib) {
        if (hand == null || hand.size() != 4) throw new IllegalArgumentException("Для подсчёта нужны ровно четыре карты");
        Objects.requireNonNull(starter, "Стартовая карта обязательна");
        List<Card> all = new ArrayList<>(hand); all.add(starter);
        int total = fifteens(all) + pairs(all) + runs(all) + flush(hand, starter, crib) + nobs(hand, starter);
        return total;
    }
    /**
 * Подсчитывает очки за все подмножества карт, сумма значений которых равна 15.
 * @param cards карты для проверки
 * @return количество очков
 */
    public static int fifteens(List<Card> cards) {
        int points = 0; int n = cards.size();
        for (int mask = 1; mask < (1 << n); mask++) {
            int sum = 0;
            for (int i = 0; i < n; i++) if ((mask & (1 << i)) != 0) sum += cards.get(i).value();
            if (sum == 15) points += 2;
        }
        return points;
    }
    /**
 * Подсчитывает все пары одинаковых достоинств; каждая пара приносит два очка.
 * @param cards карты для проверки
 * @return количество очков
 */
    public static int pairs(List<Card> cards) {
        int count = 0;
        for (int i = 0; i < cards.size(); i++) for (int j = i + 1; j < cards.size(); j++)
            if (cards.get(i).rank() == cards.get(j).rank()) count++;
        return count * 2;
    }
    /**
 * Подсчитывает очки за самые длинные последовательности с учётом повторов достоинств.
 * @param cards карты для проверки
 * @return количество очков
 */
    public static int runs(List<Card> cards) {
        Map<Integer, Long> frequencies = cards.stream().collect(java.util.stream.Collectors.groupingBy(c -> c.rank().order(), TreeMap::new, java.util.stream.Collectors.counting()));
        int bestLength = 0, combinations = 0;
        List<Integer> ranks = new ArrayList<>(frequencies.keySet());
        for (int start = 0; start < ranks.size(); start++) {
            for (int end = start; end < ranks.size(); end++) {
                int length = end - start + 1;
                if (length < 3) continue;
                boolean consecutive = IntStream.range(start, end).allMatch(i -> ranks.get(i + 1) == ranks.get(i) + 1);
                if (!consecutive) break;
                int ways = 1;
                for (int i = start; i <= end; i++) ways *= frequencies.get(ranks.get(i));
                if (length > bestLength) { bestLength = length; combinations = ways; }
                else if (length == bestLength) combinations += ways;
            }
        }
        return bestLength * combinations;
    }
    private static int flush(List<Card> hand, Card starter, boolean crib) {
        boolean sameHandSuit = hand.stream().allMatch(c -> c.suit() == hand.getFirst().suit());
        if (!sameHandSuit) return 0;
        if (hand.stream().allMatch(c -> c.suit() == starter.suit())) return 5;
        return crib ? 0 : 4;
    }
    private static int nobs(List<Card> hand, Card starter) {
        return hand.stream().anyMatch(c -> c.rank() == Rank.JACK && c.suit() == starter.suit()) ? 1 : 0;
    }
}
