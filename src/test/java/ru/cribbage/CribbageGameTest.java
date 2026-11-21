package ru.cribbage;

import org.junit.jupiter.api.Test;
import ru.cribbage.engine.CribbageGame;
import ru.cribbage.exception.InvalidMoveException;
import ru.cribbage.model.GamePhase;
import ru.cribbage.strategy.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class CribbageGameTest {
    @Test void sameSeedProducesSameJournal() {
        var a = new CribbageGame("A", "B", new GreedyBot(), new GreedyBot(), 12345L);
        var b = new CribbageGame("A", "B", new GreedyBot(), new GreedyBot(), 12345L);
        while (a.phase() != GamePhase.FINISHED) a.playRound();
        while (b.phase() != GamePhase.FINISHED) b.playRound();
        assertEquals(a.journal(), b.journal());
        assertEquals(a.player(0).score(), b.player(0).score());
        assertEquals(a.player(1).score(), b.player(1).score());
    }
    @Test void completeGameEndsAtOrAbove121() {
        var game = new CribbageGame("A", "B", new GreedyBot(), new GreedyBot(), 7L);
        int safety = 0;
        while (game.phase() != GamePhase.FINISHED && safety++ < 100) game.playRound();
        assertEquals(GamePhase.FINISHED, game.phase());
        assertTrue(Math.max(game.player(0).score(), game.player(1).score()) >= 121);
    }
    @Test void gameRejectsRoundAfterFinish() {
        var game = new CribbageGame("A", "B", new GreedyBot(), new GreedyBot(), 7L);
        while (game.phase() != GamePhase.FINISHED) game.playRound();
        assertThrows(InvalidMoveException.class, game::playRound);
    }
    @Test void invalidDiscardIsRejected() {
        PlayerStrategy bad = new PlayerStrategy() {
            public List<ru.cribbage.model.Card> chooseDiscards(List<ru.cribbage.model.Card> hand) { return List.of(hand.get(0), hand.get(0)); }
            public Optional<ru.cribbage.model.Card> choosePlay(List<ru.cribbage.model.Card> hand, int count) { return Optional.empty(); }
        };
        var game = new CribbageGame("A", "B", bad, new GreedyBot(), 1L);
        assertThrows(InvalidMoveException.class, game::playRound);
    }
    @Test void eventJournalIsReadOnlyCopy() {
        var game = new CribbageGame("A", "B", new GreedyBot(), new GreedyBot(), 1L);
        game.playRound();
        assertThrows(UnsupportedOperationException.class, () -> game.journal().clear());
    }
    @Test void roundProducesEvents() {
        var game = new CribbageGame("A", "B", new GreedyBot(), new GreedyBot(), 1L);
        assertFalse(game.playRound().isEmpty());
    }
    @Test void illegalCardPlayIsRejected() {
        PlayerStrategy badPlay = new PlayerStrategy() {
            public List<ru.cribbage.model.Card> chooseDiscards(List<ru.cribbage.model.Card> hand) { return hand.subList(0, 2); }
            public Optional<ru.cribbage.model.Card> choosePlay(List<ru.cribbage.model.Card> hand, int count) {
                return Optional.of(java.util.Arrays.stream(ru.cribbage.model.Rank.values()).flatMap(r -> java.util.Arrays.stream(ru.cribbage.model.Suit.values()).map(s -> new ru.cribbage.model.Card(r, s))).filter(c -> !hand.contains(c)).findFirst().orElseThrow());
            }
        };
        var game = new CribbageGame("A", "B", badPlay, new GreedyBot(), 91L);
        assertThrows(InvalidMoveException.class, game::playRound);
    }

    @Test void playerCannotSayGoWhileLegalCardExists() {
        PlayerStrategy passAlways = new PlayerStrategy() {
            public List<ru.cribbage.model.Card> chooseDiscards(List<ru.cribbage.model.Card> hand) { return hand.subList(0, 2); }
            public Optional<ru.cribbage.model.Card> choosePlay(List<ru.cribbage.model.Card> hand, int count) { return Optional.empty(); }
        };
        var game = new CribbageGame("A", "B", new GreedyBot(), passAlways, 14L);
        assertThrows(InvalidMoveException.class, game::playRound);
    }

    @Test void invalidPlayerNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new ru.cribbage.model.Player(" "));
    }
}
