import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests only HandCheck.checkResult, since the individual checks (straight, fourOfKind, ...)
 * rely on checkResult's ordering and sorting.
 *
 * Hand notation: value + suit letter (H/C/D/S). Ace = 1, J/Q/K = 11/12/13.
 * Expected strings match the code exactly, including the "Stright" spelling.
 */
class HandCheckTest {

    private final HandCheck hc = new HandCheck();

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(delimiter = '|', value = {
            // Straight flush (royal / ace-high)
            "1H 10H 11H 12H 13H | Stright Flush",

            // Straight
            "3H 4C 5D 6S 7H    | Stright",
            "7H 3H 6S 4C 5D    | Stright",          // unsorted input
            "1H 2C 3D 4S 5H    | Stright",          // ace low
            "1H 10C 11D 12S 13H| Stright",          // ace high

            // Flush
            "2H 5H 7H 9H 12H   | Flush",

            // Four of a kind
            "4H 4C 4D 4S 9H    | Four of a Kind",
            "9H 4H 4C 4D 4S    | Four of a Kind",   // odd card first (before sorting)
            "1H 1C 1D 1S 13H   | Four of a Kind",

            // Three of a kind (triple at start / middle / end after sorting)
            "2H 2C 2D 5S 9H    | Three of a Kind",
            "6H 6C 6D 2S 9H    | Three of a Kind",
            "1H 5S 9H 9C 9D    | Three of a Kind",

            // Two pairs (odd card at start / middle / end after sorting)
            "2H 5C 5D 9S 9H    | Two Pairs",
            "2H 2C 5D 9S 9H    | Two Pairs",
            "2H 2C 5D 5S 9H    | Two Pairs",

            // No win
            "2H 5C 7D 9S 12H   | false",            // high card
            "5H 5C 2D 9S 12H   | false",            // single pair doesn't pay
    })
    void checkResult(String spec, String expected) {
        assertEquals(expected, hc.checkResult(TestHands.hand(spec)));
    }

    /**
     * These cases FAIL with the current code. By my reading of HandCheck, the reasons are:
     *
     * - straightFlush(): the loop checks v[i-1] != v[i] + 1, but the hand is sorted ascending,
     *   so it should be v[i-1] != v[i] - 1. Only the royal flush (special case) works, so any other
     *   straight flush falls through to "Stright".
     * - fourOfKind(): it tolerates one "different" card in any position, so 3+2 (a full house)
     *   also returns true. And it's checked before fullHouse, so full houses are
     *   reported as "Four of a Kind".
     */
    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(delimiter = '|', value = {
            "5S 6S 7S 8S 9S    | Stright Flush",
            "1D 2D 3D 4D 5D    | Stright Flush",    // ace-low straight flush
            "3H 3C 3D 8S 8H    | Full House",
            "3H 3C 8D 8S 8H    | Full House",
    })
    void knownBugs(String spec, String expected) {
        assertEquals(expected, hc.checkResult(TestHands.hand(spec)));
    }
}