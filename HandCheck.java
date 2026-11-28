import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class HandCheck {
    public HandCheck() {}

    private interface FunctionPointer {
        boolean methodSignature(ArrayList<Card> h);
    }

    public boolean getResult(ArrayList<Card> hand, FunctionPointer func, String funcStr) {
        return func.methodSignature(hand);
    }

    public String checkResult (ArrayList<Card> hand) {
        FunctionPointer pStrightFlush = this::straightFlush;
        FunctionPointer pStright = this::straight;
        FunctionPointer pFlush = this::flush;
        FunctionPointer pFourK = this::fourOfKind;
        FunctionPointer pFullHouse = this::fullHouse;
        FunctionPointer pThreeK = this::threeOfKind;
        FunctionPointer pPairs = this::pairs;
        ArrayList<FunctionPointer> fPointer = new ArrayList<>();
        fPointer.add(pStrightFlush);
        fPointer.add(pStright);
        fPointer.add(pFlush);
        fPointer.add(pFourK);
        fPointer.add(pFullHouse);
        fPointer.add(pThreeK);
        fPointer.add(pPairs);
        ArrayList<String> fString = new ArrayList<>();
        fString.add("Stright Flush");
        fString.add("Stright");
        fString.add("Flush");
        fString.add("Four of a Kind");
        fString.add("Full House");
        fString.add("Three of a Kind");
        fString.add("Two Pairs");

        hand.sort(Comparator.comparing(Card::getValue)
                        .thenComparing(Card::getSuit));

        String match = "false";
        for (int i = 0; i < 7; i++) {
            boolean r = getResult(hand, fPointer.get(i), fString.get(i));
            if (r) { match = fString.get(i); break; }
        }
        
        return match;
    }
    public boolean straightFlush(ArrayList<Card> hand) {
        int[] v = new int[hand.size()];
        for (int i = 0; i < v.length; i++) {
            v[i] = hand.get(i).getValue();
        }

        if (Arrays.equals(v, new int[]{1, 10, 11, 12, 13}) && hand.stream().map(Card::getSuit).distinct().count() == 1 ) { return true; }
        for (int i = 1; i < v.length; i++) {
            if (v[i - 1] != v[i] + 1) { return false; }
            else if (hand.stream().map(Card::getSuit).distinct().count() != 1) { return false; }
        }
        return true;
    }
    public boolean straight(ArrayList<Card> hand) {
        int[] v = new int[hand.size()];
        for (int i = 0; i < v.length; i++) {
            v[i] = hand.get(i).getValue();
        }

        if (Arrays.equals(v, new int[]{1, 10, 11, 12, 13})) { return true; }
        for (int i = 1; i < v.length; i++) {
            if (v[i - 1] != v[i] + 1) { return false; }
        }
        return true;
    }
    public boolean flush(ArrayList<Card> hand) {
        return hand.stream().map(Card::getSuit).distinct().count() == 1;
    }
    public boolean fourOfKind(ArrayList<Card> hand) {
        boolean r = false;
        int strike = 0;
        for (int i = 1; i < hand.size(); i++) {
            if (hand.get(i -1).getValue() == hand.get(i).getValue()) {
                r = true;
            } else { if (strike == 0) {strike = 1;} else {r = false; break;}}
        }
        return r;
    }
    public boolean fullHouse(ArrayList<Card> hand) {
        return hand.get(0).getValue() == hand.get(1).getValue() && hand.get(3).getValue() == hand.get(4).getValue() && (hand.get(0).getValue() == hand.get(2).getValue() || hand.get(4).getValue() == hand.get(2).getValue());
    }
    public boolean threeOfKind(ArrayList<Card> hand) {
        boolean r = false;
        int strike = 0;
        OUTER:
        for (int i = 1; i < hand.size(); i++) {
            if (hand.get(i -1).getValue() == hand.get(i).getValue()) {
                r = true;
            } else {
                switch (strike) {
                    case 0 -> strike = 1;
                    case 1 -> strike = 2;
                    default -> {
                        r = false;
                        break OUTER;
                    }
                }
            }
        }
        return r;
    }
    public boolean pairs(ArrayList<Card> hand) {
        int pairs = 0;
        for (int i = 1; i < hand.size(); i++) {
            if (hand.get(i -1).getValue() == hand.get(i).getValue()) {
                i ++;
                pairs ++;
            }
        }
        if (pairs == 2) { return true; }
        return false;
    }
}
