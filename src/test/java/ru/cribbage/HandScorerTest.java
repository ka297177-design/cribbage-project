package ru.cribbage;

import org.junit.jupiter.api.Test;
import ru.cribbage.model.*;
import ru.cribbage.scoring.HandScorer;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class HandScorerTest {
    private Card c(Rank r, Suit s) { return new Card(r, s); }
    private final Card starter = c(Rank.KING, Suit.SPADES);

    @Test void fifteenFromTwoCards() { assertEquals(2, HandScorer.fifteens(List.of(c(Rank.FIVE,Suit.CLUBS), c(Rank.TEN,Suit.HEARTS)))); }
    @Test void fifteenFromThreeCards() { assertEquals(2, HandScorer.fifteens(List.of(c(Rank.FIVE,Suit.CLUBS), c(Rank.FIVE,Suit.HEARTS), c(Rank.FIVE,Suit.SPADES)))); }
    @Test void severalFifteensAreCountedSeparately() { assertEquals(8, HandScorer.fifteens(List.of(c(Rank.FIVE,Suit.CLUBS),c(Rank.FIVE,Suit.HEARTS),c(Rank.FIVE,Suit.SPADES),c(Rank.KING,Suit.DIAMONDS)))); }
    @Test void noFifteen() { assertEquals(0, HandScorer.fifteens(List.of(c(Rank.TWO,Suit.CLUBS),c(Rank.THREE,Suit.HEARTS)))); }
    @Test void onePair() { assertEquals(2, HandScorer.pairs(List.of(c(Rank.FIVE,Suit.CLUBS),c(Rank.FIVE,Suit.HEARTS)))); }
    @Test void threeOfAKindCountsThreePairs() { assertEquals(6, HandScorer.pairs(List.of(c(Rank.SEVEN,Suit.CLUBS),c(Rank.SEVEN,Suit.HEARTS),c(Rank.SEVEN,Suit.SPADES)))); }
    @Test void fourOfAKindCountsSixPairs() { assertEquals(12, HandScorer.pairs(List.of(c(Rank.ACE,Suit.CLUBS),c(Rank.ACE,Suit.HEARTS),c(Rank.ACE,Suit.SPADES),c(Rank.ACE,Suit.DIAMONDS)))); }
    @Test void differentRanksHaveNoPairs() { assertEquals(0, HandScorer.pairs(List.of(c(Rank.ACE,Suit.CLUBS),c(Rank.TWO,Suit.HEARTS)))); }
    @Test void simpleRunOfThree() { assertEquals(3, HandScorer.runs(List.of(c(Rank.THREE,Suit.CLUBS),c(Rank.FOUR,Suit.HEARTS),c(Rank.FIVE,Suit.SPADES)))); }
    @Test void simpleRunOfFour() { assertEquals(4, HandScorer.runs(List.of(c(Rank.THREE,Suit.CLUBS),c(Rank.FOUR,Suit.HEARTS),c(Rank.FIVE,Suit.SPADES),c(Rank.SIX,Suit.DIAMONDS)))); }
    @Test void duplicateRankDoublesRun() { assertEquals(6, HandScorer.runs(List.of(c(Rank.THREE,Suit.CLUBS),c(Rank.THREE,Suit.HEARTS),c(Rank.FOUR,Suit.SPADES),c(Rank.FIVE,Suit.DIAMONDS)))); }
    @Test void twoDuplicatedRanksMultiplyRunCombinations() { assertEquals(12, HandScorer.runs(List.of(c(Rank.THREE,Suit.CLUBS),c(Rank.THREE,Suit.HEARTS),c(Rank.FOUR,Suit.SPADES),c(Rank.FIVE,Suit.DIAMONDS),c(Rank.FIVE,Suit.CLUBS)))); }
    @Test void noRun() { assertEquals(0, HandScorer.runs(List.of(c(Rank.TWO,Suit.CLUBS),c(Rank.FOUR,Suit.HEARTS),c(Rank.SIX,Suit.SPADES)))); }
    @Test void faceCardRunTenJackQueen() { assertEquals(3, HandScorer.runs(List.of(c(Rank.TEN,Suit.CLUBS),c(Rank.JACK,Suit.HEARTS),c(Rank.QUEEN,Suit.SPADES)))); }
    @Test void faceCardRunJackQueenKing() { assertEquals(3, HandScorer.runs(List.of(c(Rank.JACK,Suit.CLUBS),c(Rank.QUEEN,Suit.HEARTS),c(Rank.KING,Suit.SPADES)))); }
    private int nonFlushPoints(List<Card> hand) {
        List<Card> all = new java.util.ArrayList<>(hand); all.add(starter);
        return HandScorer.fifteens(all) + HandScorer.pairs(all) + HandScorer.runs(all);
    }
    @Test void handFlushFourPoints() {
        List<Card> hand = List.of(c(Rank.TWO,Suit.HEARTS), c(Rank.FOUR,Suit.HEARTS), c(Rank.SIX,Suit.HEARTS), c(Rank.EIGHT,Suit.HEARTS));
        assertEquals(4, HandScorer.score(hand, starter, false) - nonFlushPoints(hand));
    }
    @Test void cribFlushRequiresStarterSameSuit() {
        List<Card> hand = List.of(c(Rank.TWO,Suit.HEARTS), c(Rank.FOUR,Suit.HEARTS), c(Rank.SIX,Suit.HEARTS), c(Rank.EIGHT,Suit.HEARTS));
        assertEquals(0, HandScorer.score(hand, starter, true) - nonFlushPoints(hand));
    }
    @Test void nobsAddsOne() {
        List<Card> hand = List.of(c(Rank.JACK,Suit.SPADES), c(Rank.TWO,Suit.CLUBS), c(Rank.FOUR,Suit.HEARTS), c(Rank.SIX,Suit.DIAMONDS));
        assertEquals(1, HandScorer.score(hand, starter, false) - nonFlushPoints(hand));
    }
    @Test void exactlyFourCardsRequired() { assertThrows(IllegalArgumentException.class, () -> HandScorer.score(List.of(c(Rank.ACE,Suit.CLUBS)), starter, false)); }
    @Test void starterCannotBeNull() { assertThrows(NullPointerException.class, () -> HandScorer.score(List.of(c(Rank.ACE,Suit.CLUBS),c(Rank.TWO,Suit.CLUBS),c(Rank.THREE,Suit.CLUBS),c(Rank.FOUR,Suit.CLUBS)), null, false)); }
    @Test void peggingFifteenAwardsTwo() { assertEquals(2, ru.cribbage.engine.PeggingScorer.score(List.of(c(Rank.FIVE,Suit.CLUBS),c(Rank.TEN,Suit.HEARTS)))); }
    @Test void peggingPairAwardsTwo() { assertEquals(2, ru.cribbage.engine.PeggingScorer.score(List.of(c(Rank.SEVEN,Suit.CLUBS),c(Rank.SEVEN,Suit.HEARTS)))); }
    @Test void peggingThreeOfAKindAwardsSix() { assertEquals(6, ru.cribbage.engine.PeggingScorer.score(List.of(c(Rank.SEVEN,Suit.CLUBS),c(Rank.SEVEN,Suit.HEARTS),c(Rank.SEVEN,Suit.SPADES)))); }
    @Test void peggingFourOfAKindAwardsTwelve() { assertEquals(12, ru.cribbage.engine.PeggingScorer.score(List.of(c(Rank.SEVEN,Suit.CLUBS),c(Rank.SEVEN,Suit.HEARTS),c(Rank.SEVEN,Suit.SPADES),c(Rank.SEVEN,Suit.DIAMONDS)))); }
    @Test void peggingRunOfThreeAwardsThree() { assertEquals(3, ru.cribbage.engine.PeggingScorer.score(List.of(c(Rank.THREE,Suit.CLUBS),c(Rank.FIVE,Suit.HEARTS),c(Rank.FOUR,Suit.SPADES)))); }
    @Test void peggingFaceCardRunTenJackQueenAwardsThree() { assertEquals(3, ru.cribbage.engine.PeggingScorer.score(List.of(c(Rank.TEN,Suit.CLUBS),c(Rank.QUEEN,Suit.HEARTS),c(Rank.JACK,Suit.SPADES)))); }
    @Test void peggingThirtyOneAwardsTwo() { assertEquals(2, ru.cribbage.engine.PeggingScorer.score(List.of(c(Rank.TEN,Suit.CLUBS),c(Rank.QUEEN,Suit.HEARTS),c(Rank.KING,Suit.SPADES),c(Rank.ACE,Suit.DIAMONDS)))); }
    @Test void cardValuesAreCappedAtTen() { assertEquals(10, c(Rank.KING,Suit.CLUBS).value()); }
}
