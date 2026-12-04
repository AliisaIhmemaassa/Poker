import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.Collectors;


public class GameHandlers {

    /* -- Helpers ------------------------------------------------------------------ */

    public static void sortHand (ArrayList<Card> hand) {
        hand.sort(Comparator.comparing(Card::getValue)
                        .thenComparing(Card::getSuit));
    }

    public static void swapCards (ArrayList<Card> hand, ArrayList<Card> swappedCards, Deck d) {
        int n = swappedCards.size();
        ArrayList<Card> newCards = d.deal(n);
        hand.removeAll(swappedCards);
        hand.addAll(newCards);
        sortHand(hand);
    }

    private static String center(String text, int width) {
        int padding = width - text.length();

        if (padding <= 0) {
            return text;
        }
        int left = padding / 2;
        int right = padding - left;

        return " ".repeat(left) + text + " ".repeat(right);
    }

    /* -- Print Board ---------------------------------------------------------------- */

    public static void printBoard(String titleText, String higherText, String lowerText) {
        int columnWidth = 18;
        int totalWidth = columnWidth * 5; //hand.size()

        StringBuilder sb = new StringBuilder();

        String border = "+" + "-".repeat(totalWidth) + "+";

        // Top border
        sb.append(border).append("\n");

        // Title
        sb.append("|")
        .append(center(titleText, totalWidth))
        .append("|\n");

        sb.append(border).append("\n");

        // Higher text
        sb.append("|");
        sb.append(center(higherText, totalWidth));
        sb.append("|\n");

        // Spacing
        sb.append("|").append(" ".repeat(totalWidth)).append("|\n");

        // Lower text
        sb.append("|");
        sb.append(center(lowerText, totalWidth));
        sb.append("|\n");

        // Bottom border
        sb.append(border);

        System.out.println(sb);
    }

    /* -- Print Menu ---------------------------------------------------------------- */

    public static void printMenu(int balance, int gCount, int bet, int startMoney) {
        int income = balance - startMoney;
        String higherText = "Balance: " + balance + " $ | Bet: " + bet + "$ | Income: " + income + " $ | Games played: " + gCount;
        String lowerText = "PLAY  |  QUIT  |  BET";
        printBoard("POKER", higherText, lowerText);
    }

    /* -- Print Table ---------------------------------------------------------------- */

    public static void printTable(ArrayList<Card> hand) {
        int columnWidth = 18;
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < hand.size(); i++) {
            sb1.append(center("[" + (i + 1) + "]", columnWidth));
        }
        for (Card card : hand) {
            sb2.append(center(card.toString(), columnWidth));
        }
        String higherText = sb1.toString();
        String lowerText = sb2.toString();
        printBoard("YOUR HAND", higherText, lowerText);
    }

    /* -- Print Result ---------------------------------------------------------------- */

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

    public static int printResult2(String match, int bet, ArrayList<Card> hand) {
        int columnWidth = 18;
        StringBuilder sb2 = new StringBuilder();
        for (Card card : hand) {
            sb2.append(center(card.toString(), columnWidth));
        }

        String title = "NO WIN";
        String textHigher = "";
        String textLower = sb2.toString();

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
 
        if (!match.equals("false")) {title = "YOU WON " + amount + " $"; textHigher = match.toUpperCase();}
        printBoard(title, textHigher, textLower);
        
        return amount;
    }

    /* -- Print Bankrupt ---------------------------------------------------------------- */

    public static void printBankrupt() {
        System.out.println("----------------\n|  Game  over  |\n----------------\nYou are bankrupt\n");
    }

    /* -- Change Bet ---------------------------------------------------------------- */

    public static int changeBet(int bet, int balance, Scanner scanner) {
        System.out.println("\nCurrent bet: " + bet);
        System.out.println("Select new bet: (Min bet = 10$)");
        System.out.println("----------   ----------\n| Custom |   | ALL IN |\n----------   ----------");
        System.out.println("\n(e = cancel)");
        OUTER: 
        while (true) {
            String choice = scanner.nextLine().trim().toLowerCase().replace(" ","");
            switch (choice) {
                case "e", "no", "cancel", "c" -> {
                    break OUTER;
                }
                case "allin" -> {
                    bet = balance;
                    System.out.println("Current bet: " + bet);
                    if (scanner.hasNextLine()) scanner.nextLine();
                    break OUTER;
                }
                default -> {
                    try {
                        int newBet = Integer.parseInt(choice);
                        if (newBet == balance) {
                            bet = balance;
                            System.out.println("ALL IN Current bet: " + bet);
                            if (scanner.hasNextLine()) scanner.nextLine();
                            break OUTER;
                        }
                        if (newBet < 1) {
                            System.out.println("Invalid bet"); 
                            System.out.println("Enter valid number (e = exit)");
                        }
                        else if (newBet < 10) {
                            System.out.println("Min bet = 10 $"); 
                            System.out.println("Enter valid number (e = exit)");
                        }
                        else if (newBet > balance) {
                            System.out.println("Not enough money"); 
                            System.out.println("Enter valid number (e = exit)");
                            System.out.println("Balance: " + balance);
                        }
                        else { 
                            bet = newBet; 
                            System.out.println("Current bet: " + bet);
                            if (scanner.hasNextLine()) scanner.nextLine();
                            break OUTER; }
                    }
                    catch (NumberFormatException e) {
                        System.out.println("Not a number: " + choice);
                        System.out.println("Enter valid number (e = exit)");
                    }
                }
            }
        }
        return bet;
    }

    /* -- Swap Cards ---------------------------------------------------------------- */

    public static void swapCardsInit(ArrayList<Card> hand, Deck deck, Scanner scanner) {
        System.out.println("Select to swap");

        ArrayList<Card> swappedCards = new ArrayList<>();
        OUTER:
        while (true) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                for (String token : line.split("[\\s,]+")) {
                    try {
                        int index = Integer.parseInt(token) - 1;
                        if (line.split("[\\s,]+").length > 4) { System.out.println("Select max 4 cards to swap"); swappedCards.clear(); break; }

                        if (index >= 0 && index < hand.size()) {
                            if (swappedCards.contains(hand.get(index))) { System.out.println("Card already selected: " + token + " Select valid numbers:"); swappedCards.clear(); break; }
                            swappedCards.add(hand.get(index));
                            if (swappedCards.size() == line.split("[\\s,]+").length) {break OUTER;}

                        } else { System.out.println("Invalid index: " + token + " Select valid numbers:"); swappedCards.clear(); break; }

                    } catch (NumberFormatException e) {
                        System.out.println("Not a number: " + token + " Select valid numbers:");
                        swappedCards.clear();
                        break;
                    } 
                }
            } else {break OUTER;}
        }
        String swappedString = swappedCards.stream()
            .map(Card::toString)
            .collect(Collectors.joining(" | "));
        System.out.println(swappedString);
        GameHandlers.swapCards(hand, swappedCards, deck);


        //GameHandlers.printTable(hand);
    }
}
