import java.util.ArrayList;
import java.util.Comparator;

public class GameHandlers {

    public static void swapCards (ArrayList<Card> hand, ArrayList<Card> swappedCards, Deck d) {
        int n = swappedCards.size();
        ArrayList<Card> newCards = d.deal(n);
        hand.removeAll(swappedCards);
        hand.addAll(newCards);
        sortHand(hand);
    }
    public static void sortHand (ArrayList<Card> hand) {
        hand.sort(Comparator.comparing(Card::getValue)
                        .thenComparing(Card::getSuit));
    }
    public static void printHand (ArrayList<Card> hand) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%11s%22s%22s%22s%22s\n", "1", "2", "3", "4", "5"));
        for (Card card : hand) {
            sb.append(String.format("%22s", card));
        }
        System.out.println(sb);
    }

}
