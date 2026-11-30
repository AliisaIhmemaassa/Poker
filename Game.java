import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    public static int startMoney = 100;

    static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        HandCheck hc = new HandCheck();
        int gameCount = 0;
        int balance = startMoney;
        int bet = 1;
        OUTER:
        while (true) {
            if (balance == 0) {GameHandlers.printBankrupt(); return;}
            GameHandlers.printMenu(balance, gameCount, bet, startMoney);

            String play = scanner.nextLine();
            if (play.trim().isEmpty()) {play = "yes";}

            switch (play.toLowerCase()) {
                case "yes":
                    gameCount ++;
                    if ((balance - bet) < 0) {System.out.println("Balance too low"); if (scanner.hasNextLine()) scanner.nextLine(); break;}
                    balance -= bet;

                    Deck deck = new Deck();
                    deck.shuffle();
                    ArrayList<Card> hand = deck.deal(5);

                    System.out.println("Hand: ");
                    GameHandlers.sortHand(hand);
                    GameHandlers.printHand(hand);
                    System.out.println();
                    
                    GameHandlers.swapCardsInit(hand, deck, scanner);
                    String match = hc.checkResult(hand);
                    balance += GameHandlers.printResult(match, bet);

                    if (scanner.hasNextLine()) scanner.nextLine();
                    break;

                case "no":
                    break OUTER;

                case "bet":
                    bet = GameHandlers.changeBet(bet, balance, scanner);

                default:
                    continue;
            }
        }
        scanner.close();
    }
}
