import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    public static void printMenu(int balance, int gCount) {
        String message = gCount == 0 ? "Pay poker?" : "Play againg?";
        double aIncome = gCount == 0 ? 0 : Math.round((balance - 100.0) / gCount * 100) / 100.0;
        System.out.println("---------------\n|    Poker    |\n---------------");
        System.out.println("Balance: " + balance + " | Games played: " + gCount + "\nAverage income: " + aIncome + "\n");
        System.out.println(message);
        System.out.println("------   ------\n| Yes |   | No |\n------   ------");
    }
    public static void printResult(String match/*, int bet*/) {
        int bet = 1;
        int amount = switch (match) {
            case "Stright Flush" -> bet * 30;
            case "Stright" -> bet * 4;
            case "Flush" -> bet * 5;
            case "Four of a Kind" -> bet * 15;
            case "Full House" -> bet * 10;
            case "Three of a Kind", "Two Pairs" -> bet * 3;
            default -> 0;
        };
 
        if (match.equals("false")) {System.out.println("No win this time");}
        else {System.out.println("You won with a " + match + " " + amount);}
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
        scanner.close();
        System.out.println(swappedCards);
        GameHandlers.swapCards(hand, swappedCards, deck);


        GameHandlers.printHand(hand);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HandCheck hc = new HandCheck();
        int gameCount = 0;
        int balance = 100;
        while (true) {
            printMenu(balance, gameCount);
            String play = scanner.nextLine();
            if (play.toLowerCase().equals("yes")) {

                Deck deck = new Deck();
                deck.shuffle();

                ArrayList<Card> hand = deck.deal(5);
                System.out.println("Hand: ");
                GameHandlers.sortHand(hand);
                GameHandlers.printHand(hand);
                System.out.println();

                swapC(hand, deck);
                String match = hc.checkResult(hand);
                printResult(match);
            } else if (play.toLowerCase().equals("no")) {break;} else {continue;}
        }
        scanner.close();
    }
}
