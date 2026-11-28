import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class GameHandlers {

    public static void swapCards (ArrayList<Card> hand, ArrayList<Card> swappedCards, Deck d) {
        int n = swappedCards.size();
        ArrayList<Card> newCards = d.deal(n);
        hand.removeAll(swappedCards);
        hand.addAll(newCards);
        sortHand(hand);
    }
    public static void sortHand (ArrayList<Card> hand) {
        hand.sort(Comparator.comparing(Card::getSuit)
                        .thenComparing(Card::getValue));
    }
    public static void printHand(ArrayList<Card> hand) {
        StringBuilder sb = new StringBuilder();
        for (Card card : hand) {
            sb.append(String.format("%22s", card));
        }
        System.out.println(sb);
    }
}
