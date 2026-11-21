package ru.cribbage;

import org.junit.jupiter.api.Test;
import ru.cribbage.model.*;
import static org.junit.jupiter.api.Assertions.*;

class ModelTest {
    @Test void deckContains52Cards() { assertEquals(52, new Deck().size()); }
    @Test void deckCannotDrawAfterAllCardsAreTaken() {
        Deck deck = new Deck();
        for (int i = 0; i < 52; i++) deck.draw();
        assertThrows(IllegalStateException.class, deck::draw);
    }
    @Test void scoreBoardMovesByAwardedPoints() {
        ScoreBoard board = new ScoreBoard(); board.moveForward(15); board.moveForward(2);
        assertEquals(17, board.position());
    }
    @Test void scoreBoardStopsAtWinningHole() {
        ScoreBoard board = new ScoreBoard(); board.moveForward(120); board.moveForward(5);
        assertEquals(121, board.position());
    }
    @Test void scoreBoardRejectsNegativeMovement() {
        assertThrows(IllegalArgumentException.class, () -> new ScoreBoard().moveForward(-1));
    }
}
