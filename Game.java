import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Game {

    public static void swapem(ArrayList<Card> hand, Deck deck) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select to swap");

        ArrayList<Card> swappedCards = new ArrayList<>();
        for (int i = 0; i < hand.size(); i++) {
            if (scanner.hasNextInt()) {
            int index = scanner.nextInt();
            if (!(index > hand.size() - 1)) { swappedCards.add(hand.get(index)); } else {System.out.println("invalid");}
            } else { break; }
        }
        System.out.println(swappedCards);
        GameHandlers.swapCards(hand, swappedCards, deck);


        GameHandlers.printHand(hand);
    }

    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();

        System.out.println(deck.toString());

        ArrayList<Card> hand = deck.deal(5);
        System.out.println("Hand: ");
        GameHandlers.sortHand(hand);
        GameHandlers.printHand(hand);
        System.out.println();

        
        swapem(hand, deck);


        /*deck.sort();
        System.out.println("\nDeck:\n" + deck.toString());*/
    }
}
