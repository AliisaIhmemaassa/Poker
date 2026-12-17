import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for GameHandlers.swapCards and GameHandlers.swapCardsInit.
 *
 * A StubDeck hands out predetermined cards, so results are deterministic.
 * Assumes Deck has a no-arg constructor and a non-final, public
 * ArrayList<Card> deal(int) method (that's how Game.java uses it).
 *
 * Base hand (sorted, as shown to the player): 2H 5C 7D 9S 12H
 * Selection numbers:                          1  2  3  4  5
 */
class SwapCardsTest {

    private static final String HAND = "2H 5C 7D 9S 12H";

    // ---- helpers ----

    /** Deck that deals cards from a fixed list instead of a shuffled deck. */
    private static class StubDeck extends Deck {
        private final ArrayList<Card> queue;
        int lastRequested = -1;

        StubDeck(String spec) {
            super();
            queue = spec.isBlank() ? new ArrayList<>() : TestHands.hand(spec);
        }

        @Override
        public ArrayList<Card> deal(int n) {
            lastRequested = n;
            ArrayList<Card> out = new ArrayList<>(queue.subList(0, n));
            queue.subList(0, n).clear();
            return out;
        }
    }

    private record SwapRun(ArrayList<Card> hand, StubDeck deck, String output) {}

    /** Runs swapCardsInit with the given typed input, capturing everything it prints. */
    private static SwapRun swapInit(String deckSpec, String input) {
        ArrayList<Card> hand = TestHands.hand(HAND);
        StubDeck deck = new StubDeck(deckSpec);
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            GameHandlers.swapCardsInit(hand, deck, new Scanner(input));
        } finally {
            System.setOut(original);
        }
        return new SwapRun(hand, deck, buffer.toString(StandardCharsets.UTF_8));
    }

    private static List<Integer> values(List<Card> hand) {
        return hand.stream().map(Card::getValue).toList();
    }

    // ---- swapCards (direct) ----

    @Test
    void swapCardsReplacesSelectedCardsAndKeepsHandSorted() {
        ArrayList<Card> hand = TestHands.hand(HAND);
        ArrayList<Card> swapped = new ArrayList<>(List.of(hand.get(1), hand.get(3))); // 5C, 9S
        StubDeck deck = new StubDeck("3D 4S");

        GameHandlers.swapCards(hand, swapped, deck);

        assertEquals(List.of(2, 3, 4, 7, 12), values(hand));
        assertEquals(2, deck.lastRequested);
    }

    @Test
    void swapCardsSortsWhenNewCardIsHigherThanEverything() {
        ArrayList<Card> hand = TestHands.hand(HAND);
        ArrayList<Card> swapped = new ArrayList<>(List.of(hand.get(0))); // 2H
        StubDeck deck = new StubDeck("13D");

        GameHandlers.swapCards(hand, swapped, deck);

        assertEquals(List.of(5, 7, 9, 12, 13), values(hand));
    }

    @Test
    void swapCardsWithNothingSelectedChangesNothing() {
        ArrayList<Card> hand = TestHands.hand(HAND);
        StubDeck deck = new StubDeck("");

        GameHandlers.swapCards(hand, new ArrayList<>(), deck);

        assertEquals(List.of(2, 5, 7, 9, 12), values(hand));
        assertEquals(0, deck.lastRequested);
    }

    @Test
    void swapCardsCanReplaceFourCards() {
        ArrayList<Card> hand = TestHands.hand(HAND);
        ArrayList<Card> swapped = new ArrayList<>(hand.subList(0, 4)); // everything but 12H
        StubDeck deck = new StubDeck("3D 4S 6H 8C");

        GameHandlers.swapCards(hand, swapped, deck);

        assertEquals(List.of(3, 4, 6, 8, 12), values(hand));
        assertEquals(5, hand.size());
    }

    // ---- swapCardsInit: valid input ----

    @Test
    void initSwapsSingleCard() {
        SwapRun run = swapInit("4S", "3\n"); // 7D
        assertEquals(List.of(2, 4, 5, 9, 12), values(run.hand()));
        assertEquals(1, run.deck().lastRequested);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1 5", "1,5", "1, 5", "  1   5  ", "5 1"})
    void initAcceptsDifferentSeparatorsAndOrder(String line) {
        SwapRun run = swapInit("3D 4S", line + "\n"); // 2H and 12H
        assertEquals(List.of(3, 4, 5, 7, 9), values(run.hand()));
    }

    @Test
    void initAllowsSwappingFourCards() {
        SwapRun run = swapInit("3D 4S 6H 8C", "1 2 3 4\n");
        assertEquals(List.of(3, 4, 6, 8, 12), values(run.hand()));
        assertEquals(4, run.deck().lastRequested);
    }

    @Test
    void initEmptyLineKeepsAllCards() {
        SwapRun run = swapInit("", "\n");
        assertEquals(List.of(2, 5, 7, 9, 12), values(run.hand()));
        assertEquals(0, run.deck().lastRequested);
    }

    @Test
    void initPrintsTheCardsThatWereSwapped() {
        SwapRun run = swapInit("4S", "3\n");
        String swappedCard = TestHands.hand(HAND).get(2).toString(); // 7D
        assertTrue(run.output().contains(swappedCard));
    }

    // ---- swapCardsInit: invalid input is rejected and re-asked ----

    @Test
    void initRejectsMoreThanFourCardsThenAcceptsValidLine() {
        SwapRun run = swapInit("4S", "1 2 3 4 5\n2\n");
        assertTrue(run.output().contains("Select max 4 cards to swap"));
        assertEquals(List.of(2, 4, 7, 9, 12), values(run.hand())); // only 5C swapped
        assertEquals(1, run.deck().lastRequested);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "6", "-1", "99"})
    void initRejectsOutOfRangeIndexThenAcceptsValidLine(String bad) {
        SwapRun run = swapInit("4S", bad + "\n3\n");
        assertTrue(run.output().contains("Invalid index"));
        assertEquals(List.of(2, 4, 5, 9, 12), values(run.hand())); // only 7D swapped
    }

    @Test
    void initRejectsDuplicateSelection() {
        SwapRun run = swapInit("4S", "2 2\n3\n");
        assertTrue(run.output().contains("Card already selected"));
        assertEquals(List.of(2, 4, 5, 9, 12), values(run.hand())); // 5C NOT swapped
    }

    @Test
    void initClearsPartialSelectionWhenLaterIndexIsInvalid() {
        SwapRun run = swapInit("4S", "1 9\n3\n");
        assertTrue(run.output().contains("Invalid index"));
        assertEquals(List.of(2, 4, 5, 9, 12), values(run.hand())); // 2H must NOT be swapped
    }

    @Test
    void initRejectsNonNumberThenAcceptsValidLine() {
        SwapRun run = swapInit("4S", "abc\n3\n");
        assertTrue(run.output().contains("Not a number: abc"));
        assertEquals(List.of(2, 4, 5, 9, 12), values(run.hand()));
    }

    /**
     * FAILS with the current code (it ends with NoSuchElementException).
     *
     * When a line mixes numbers and text ("abc 2"), the valid token is added to
     * swappedCards but the catch block never clears the selection. The stale card
     * stays selected, so the size check (selected == tokens on the line) can never match
     * again, and the loop keeps asking for input.
     * Fix: in the catch block, also call swappedCards.clear() and break, like the other
     * error branches do.
     */
    @ParameterizedTest
    @ValueSource(strings = {"abc 2", "2 abc"})
    void knownBugMixedLineKeepsStaleSelection(String mixedLine) {
        SwapRun run = swapInit("4S", mixedLine + "\n3\n");
        assertEquals(List.of(2, 4, 5, 9, 12), values(run.hand())); // only 7D swapped
    }
}