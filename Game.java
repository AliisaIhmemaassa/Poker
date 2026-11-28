import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    public static void printMenu(int balance, int gCount) {
        String message = gCount == 0 ? "Pay poker?" : "Play againg?";
        double aIncome = gCount == 0 ? 0 : Math.round((balance - 100.0) / gCount * 100) / 100.0;
        System.out.println("---------------\n|    Poker    |\n---------------");
        System.out.println("Balance: " + balance + " Games played: " + gCount + " Average income: " + aIncome + "\n");
        System.out.println(message);
        System.out.println("------   ------\n| Yes |   | No |\n------   ------");
    }

    public static void swapC(ArrayList<Card> hand, Deck deck) {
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
        int gameCount = 0;
        int balance = 100;
        printMenu(balance, gameCount);
        Scanner scanner = new Scanner(System.in);
        String play = scanner.nextLine();
        if (play.toLowerCase().equals("yes")) {

            Deck deck = new Deck();
            deck.shuffle();

            //System.out.println(deck.toString());

            ArrayList<Card> hand = deck.deal(5);
            System.out.println("Hand: ");
            GameHandlers.sortHand(hand);
            GameHandlers.printHand(hand);
            System.out.println();

            swapC(hand, deck);
        }

        /*deck.sort();
        System.out.println("\nDeck:\n" + deck.toString());*/
    }
}
