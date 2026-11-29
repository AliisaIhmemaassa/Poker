import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameHandlersTest {

    // ---- printResult: payout multipliers ----

    @ParameterizedTest(name = "{0} pays {1}x")
    @CsvSource(delimiter = '|', value = {
            "Stright Flush  | 30",
            "Four of a Kind | 15",
            "Full House     | 10",
            "Flush          | 5",
            "Stright        | 4",
            "Three of a Kind| 3",
            "Two Pairs      | 3",
            "false          | 0",
    })
    void printResultPaysCorrectMultiplier(String match, int multiplier) {
        int bet = 2;
        assertEquals(bet * multiplier, GameHandlers.printResult(match, bet));
    }

    // ---- changeBet ----

    private static int changeBet(String input, int currentBet, int balance) {
        return GameHandlers.changeBet(currentBet, balance, new Scanner(input));
    }

    @Test
    void changeBetAcceptsValidNumber() {
        assertEquals(10, changeBet("10\n", 1, 100));
    }

    @Test
    void changeBetAcceptsWholeBalance() {
        assertEquals(100, changeBet("100\n", 1, 100));
    }

    @Test
    void changeBetRejectsMoreThanBalance() {
        assertEquals(5, changeBet("101\n", 5, 100));
    }

    @Test
    void changeBetRejectsZeroAndNegative() {
        assertEquals(5, changeBet("0\n", 5, 100));
        assertEquals(5, changeBet("-3\n", 5, 100));
    }

    @Test
    void changeBetRejectsNonNumbers() {
        assertEquals(5, changeBet("abc\n", 5, 100));
    }

    @Test
    void changeBetTrimsWhitespace() {
        assertEquals(7, changeBet("  7  \n", 1, 100));
    }

    // ---- sortHand ----

    @Test
    void sortHandOrdersByValueThenSuit() {
        ArrayList<Card> hand = TestHands.hand("13H 5D 1S 5C 9H");
        GameHandlers.sortHand(hand);

        int[] expectedValues = {1, 5, 5, 9, 13};
        for (int i = 0; i < expectedValues.length; i++) {
            assertEquals(expectedValues[i], hand.get(i).getValue());
        }
        // The two 5s are tie-broken by suit: Clubs before Diamonds
        assertEquals("Clubs", hand.get(1).getSuit());
        assertEquals("Diamonds", hand.get(2).getSuit());
    }
}