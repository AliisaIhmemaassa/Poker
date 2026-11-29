import java.util.ArrayList;

/** Test helper: builds a hand from a string like "1H 10H 11H 12H 13H". */
final class TestHands {

    private TestHands() {}

    /** Suit letters: H = Hearts, C = Clubs, D = Diamonds, S = Spades. */
    static ArrayList<Card> hand(String spec) {
        ArrayList<Card> hand = new ArrayList<>();
        for (String token : spec.trim().split("\\s+")) {
            int value = Integer.parseInt(token.substring(0, token.length() - 1));
            String suit = switch (token.charAt(token.length() - 1)) {
                case 'H' -> "Hearts";
                case 'C' -> "Clubs";
                case 'D' -> "Diamonds";
                case 'S' -> "Spades";
                default -> throw new IllegalArgumentException("Bad suit in: " + token);
            };
            hand.add(new Card(value, suit)); // adjust if your Card constructor differs
        }
        return hand;
    }
}