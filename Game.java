import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    public static int startMoney = 100;

    static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        HandCheck hc = new HandCheck();
        int gameCount = 0;
        int balance = startMoney;
        int bet = 10;
        OUTER:
        while (true) {
            if (balance == 0) {GameHandlers.printBankrupt(); return;}
            if (bet < 10 && balance >= 10) {System.out.println("Min bet = 10$, bet changed to 10$"); bet = 10;}
            else if (bet < 10 && balance < 10 && bet != balance) {System.out.println("Bet under min bet. Going ALL IN"); bet = balance;}
            GameHandlers.printMenu(balance, gameCount, bet, startMoney);

            String play = scanner.nextLine().trim();
            if (play.isEmpty()) {play = "yes";}

            switch (play.toLowerCase()) {
                case "yes", "play":
                    gameCount ++;
                    if ((balance - bet) < 0) {System.out.println("Balance too low"); if (scanner.hasNextLine()) scanner.nextLine(); break;}
                    balance -= bet;

                    Deck deck = new Deck();
                    deck.shuffle();
                    ArrayList<Card> hand = deck.deal(5);

                    GameHandlers.sortHand(hand);
                    GameHandlers.printTable(hand);
                    System.out.println();
                    
                    GameHandlers.swapCardsInit(hand, deck, scanner);
                    System.out.println();
                    String match = hc.checkResult(hand);
                    balance += GameHandlers.printResult2(match, bet, hand);

                    if (scanner.hasNextLine()) scanner.nextLine();
                    break;

                case "no", "q", "quit":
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
