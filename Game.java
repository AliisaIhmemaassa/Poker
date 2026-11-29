import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    static final Scanner scanner = new Scanner(System.in);

    public static void printMenu(int balance, int gCount, int bet) {
        String message = gCount == 0 ? "Pay poker?" : "Play againg?";
        double aIncome = gCount == 0 ? 0 : Math.round((balance - 100.0) / gCount * 100) / 100.0;
        System.out.println("---------------\n|    Poker    |\n---------------");
        System.out.println("Balance: " + balance + " $ | Games played: " + gCount + "\nBet: " + bet + " | Average income: " + aIncome + " $\n");
        System.out.println(message);
        System.out.println("-------   ------   -------\n| Yes |   | No |   | Bet |\n-------   ------   -------");
    }
    public static int printResult(String match, int bet) {
        int amount = switch (match) {
            case "Stright Flush" -> bet * 30;
            case "Stright" -> bet * 4;
            case "Flush" -> bet * 5;
            case "Four of a Kind" -> bet * 15;
            case "Full House" -> bet * 10;
            case "Three of a Kind" -> bet * 3;
            case "Two Pairs" -> bet * 3;
            default -> 0;
        };
 
        if (match.equals("false")) {System.out.println("No win this time");}
        else {System.out.println("You won with a " + match + " " + amount + " $");}
        return amount;
    }

    public static void swapC(ArrayList<Card> hand, Deck deck) {
        System.out.println("Select to swap");

        ArrayList<Card> swappedCards = new ArrayList<>();
        String line = scanner.nextLine().trim();
        if (!line.isEmpty()) {
            for (String token : line.split("[\\s,]+")) {
                try {
                    int index = Integer.parseInt(token) - 1;
                    if (index >= 0 && index < hand.size()) {
                        swappedCards.add(hand.get(index));
                    } else {
                        System.out.println("Invalid index: " + token);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Not a number: " + token);
                }
            }
        }
        swappedCards.stream()
        .forEach(c -> System.out.print(c + " | "));
        System.out.println();
        GameHandlers.swapCards(hand, swappedCards, deck);


        GameHandlers.printHand(hand);
    }

    public static void main(String[] args) {
        HandCheck hc = new HandCheck();
        int gameCount = 0;
        int balance = 100;
        int bet = 1;
        OUTER:
        while (true) {
            printMenu(balance, gameCount, bet);
            String play = scanner.nextLine();
            switch (play.toLowerCase()) {
                case "yes":
                    gameCount ++;
                    balance -= bet;
                    Deck deck = new Deck();
                    deck.shuffle();
                    ArrayList<Card> hand = deck.deal(5);
                    System.out.println("Hand: ");
                    GameHandlers.sortHand(hand);
                    GameHandlers.printHand(hand);
                    System.out.println();
                    swapC(hand, deck);
                    String match = hc.checkResult(hand);
                    balance += printResult(match, bet);
                    if (scanner.hasNextLine()) scanner.nextLine();
                    break;
                case "no":
                    break OUTER;
                case "bet":
                    System.out.println("\nSelect new bet: ");
                    String sBet = scanner.nextLine().trim();
                    try {
                        int nBet = Integer.parseInt(sBet);
                        bet = nBet;
                    } catch (NumberFormatException e) {System.out.println("Not a number: " + sBet);}
                default:
                    continue;
            }
        }
        scanner.close();
    }
}
