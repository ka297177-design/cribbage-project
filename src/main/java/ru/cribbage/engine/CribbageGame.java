package ru.cribbage.engine;

import ru.cribbage.event.GameEvent;
import ru.cribbage.exception.InvalidMoveException;
import ru.cribbage.model.*;
import ru.cribbage.scoring.HandScorer;
import ru.cribbage.strategy.PlayerStrategy;
import java.util.*;

/**
 * Игровой движок двухместного криббеджа. Не содержит консольного ввода-вывода.
 */
public final class CribbageGame {
    /**
 * Количество очков, необходимое для победы.
 */
    public static final int WINNING_SCORE = 121;
    private final Player[] players;
    private final PlayerStrategy[] strategies;
    private final Random random;
    private final List<GameEvent> journal = new ArrayList<>();
    private GamePhase phase = GamePhase.NOT_STARTED;
    private int dealerIndex = 0;
    private Card starter;
    private final List<Card> crib = new ArrayList<>();
    private final List<List<Card>> scoringHands = new ArrayList<>();
    private int currentCount;
    private int rounds;

    /**
 * Создаёт партию двух игроков; seed задаёт воспроизводимую последовательность раздач.
 * @param firstName имя первого игрока
 * @param secondName имя второго игрока
 * @param first стратегия первого игрока
 * @param second стратегия второго игрока
 * @param seed зерно генератора случайных чисел
 */
    public CribbageGame(String firstName, String secondName, PlayerStrategy first, PlayerStrategy second, long seed) {
        players = new Player[]{new Player(firstName), new Player(secondName)};
        strategies = new PlayerStrategy[]{Objects.requireNonNull(first), Objects.requireNonNull(second)};
        random = new Random(seed);
    }
    /**
 * Возвращает текущую фазу партии.
 * @return текущая фаза
 */
    public GamePhase phase() { return phase; }
    /**
 * Возвращает игрока по индексу: 0 или 1.
 * @param index индекс игрока
 * @return соответствующий игрок
 */
    public Player player(int index) { return players[index]; }
    /**
 * Возвращает количество завершённых раздач.
 * @return число раздач
 */
    public int roundsPlayed() { return rounds; }
    /**
 * Возвращает неизменяемую копию журнала событий всей партии.
 * @return копия журнала
 */
    public List<GameEvent> journal() { return List.copyOf(journal); }
    /**
 * Возвращает вскрытую карту текущей или последней раздачи; до вскрытия возвращает null.
 * @return стартовая карта или null
 */
    public Card starter() { return starter; }

    /**
 * Выполняет одну полную раздачу: сдача, сброс, розыгрыш и подсчёт.
 * @return события, возникшие в этой раздаче
 */
    public List<GameEvent> playRound() {
        if (phase == GamePhase.FINISHED) throw new InvalidMoveException("Партия уже завершена");
        int eventStart = journal.size();
        phase = GamePhase.DISCARD;
        Deck deck = new Deck(); deck.shuffle(random);
        crib.clear(); scoringHands.clear(); currentCount = 0; starter = null;
        players[0].clearHand(); players[1].clearHand();
        for (int i = 0; i < 6; i++) { players[0].addCard(deck.draw()); players[1].addCard(deck.draw()); }
        journal.add(event(GameEvent.Type.ROUND_STARTED, "Началась раздача " + (rounds + 1), 0, ""));
        journal.add(event(GameEvent.Type.CARDS_DEALT, "Каждому игроку сдано по шесть карт", 0, ""));
        for (int p = 0; p < 2; p++) {
            List<Card> selected = strategies[p].chooseDiscards(players[p].hand());
            if (selected == null || selected.size() != 2 || new HashSet<>(selected).size() != 2 || !players[p].hand().containsAll(selected))
                throw new InvalidMoveException("Стратегия " + players[p].name() + " выбрала недопустимые карты для ящика");
            players[p].removeCards(selected); crib.addAll(selected);
            journal.add(event(GameEvent.Type.CARDS_DISCARDED, "В ящик отправлены две карты", 0, players[p].name()));
        }
        scoringHands.add(players[0].hand()); scoringHands.add(players[1].hand());
        starter = deck.draw();
        journal.add(event(GameEvent.Type.STARTER_REVEALED, "Вскрыта карта: " + starter, 0, ""));
        if (starter.rank() == Rank.JACK) award(dealerIndex, 2, "Валет при вскрытии (heels)");
        if (phase != GamePhase.FINISHED) { phase = GamePhase.PEGGING; playPegging(); }
        if (phase != GamePhase.FINISHED) {
            phase = GamePhase.COUNTING;
            countHand(1 - dealerIndex, false);
            if (phase != GamePhase.FINISHED) countHand(dealerIndex, false);
            if (phase != GamePhase.FINISHED) countCrib();
        }
        rounds++;
        if (phase != GamePhase.FINISHED) { dealerIndex = 1 - dealerIndex; phase = GamePhase.DISCARD; }
        journal.add(event(GameEvent.Type.ROUND_ENDED, "Раздача завершена", 0, ""));
        return List.copyOf(journal.subList(eventStart, journal.size()));
    }
    private void playPegging() {
        List<Card> played = new ArrayList<>();
        boolean[] passed = new boolean[2];
        int turn = 1 - dealerIndex;
        int lastPlayer = -1;
        while (phase != GamePhase.FINISHED && (!players[0].hand().isEmpty() || !players[1].hand().isEmpty())) {
            if (players[turn].hand().isEmpty()) passed[turn] = true;
            Optional<Card> choice = passed[turn] ? Optional.empty() : strategies[turn].choosePlay(players[turn].hand(), currentCount);
            if (choice.isPresent()) {
                Card card = choice.get();
                if (!players[turn].hand().contains(card) || currentCount + card.value() > 31)
                    throw new InvalidMoveException("Недопустимый ход игрока " + players[turn].name());
                players[turn].removeCards(List.of(card)); played.add(card); currentCount += card.value(); lastPlayer = turn;
                journal.add(event(GameEvent.Type.CARD_PLAYED, "Сыграна карта " + card + ", сумма: " + currentCount, 0, players[turn].name()));
                int points = PeggingScorer.score(played);
                if (points > 0) award(turn, points, "Очки за розыгрыш карт");
                if (currentCount == 31) {
                    played.clear(); currentCount = 0; passed = new boolean[2];
                    if (!players[0].hand().isEmpty() || !players[1].hand().isEmpty()) turn = lastPlayer;
                    continue;
                }
                passed[turn] = false;
            } else if (!passed[turn]) {
                boolean hasLegalCard = players[turn].hand().stream().anyMatch(card -> currentCount + card.value() <= 31);
                if (hasLegalCard) throw new InvalidMoveException("Игрок " + players[turn].name() + " не может сказать «го», пока у него есть допустимая карта");
                passed[turn] = true;
                journal.add(event(GameEvent.Type.GO, "Игрок говорит «го»", 0, players[turn].name()));
            }
            if (passed[0] && passed[1]) {
                if (lastPlayer >= 0 && currentCount < 31) award(lastPlayer, 1, "Последняя карта после go");
                played.clear(); currentCount = 0; passed = new boolean[2];
                if (players[0].hand().isEmpty() && players[1].hand().isEmpty()) break;
                turn = lastPlayer >= 0 ? lastPlayer : 1 - turn;
                lastPlayer = -1;
                continue;
            }
            turn = 1 - turn;
        }
        if (!played.isEmpty() && currentCount < 31 && lastPlayer >= 0) award(lastPlayer, 1, "Последняя карта раздачи");
    }
    private void countHand(int playerIndex, boolean isCrib) {
        int points = HandScorer.score(scoringHands.get(playerIndex), starter, isCrib);
        award(playerIndex, points, "Подсчёт руки");
    }
    private void countCrib() {
        if (crib.size() != 4) return;
        int points = HandScorer.score(crib, starter, true);
        award(dealerIndex, points, "Подсчёт ящика");
    }
    private void award(int playerIndex, int points, String reason) {
        if (points <= 0) return;
        players[playerIndex].addPoints(points);
        journal.add(event(GameEvent.Type.POINTS_EARNED, reason + ": +" + points, points, players[playerIndex].name()));
        if (players[playerIndex].score() >= WINNING_SCORE) {
            phase = GamePhase.FINISHED;
            journal.add(event(GameEvent.Type.GAME_ENDED, "Победитель: " + players[playerIndex].name(), 0, players[playerIndex].name()));
        }
    }
    private GameEvent event(GameEvent.Type type, String message, int points, String player) { return new GameEvent(type, message, points, player); }
}
