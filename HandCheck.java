import java.util.ArrayList;

public class HandCheck {
    private interface FunctionPointer {
        void methodSignature(ArrayList<Card> h);
    }

    public void checkResult (ArrayList<Card> hand) {
        FunctionPointer pStright = this::straight;
        FunctionPointer pFlush = this::flush;
        FunctionPointer pStrightFlush = this::straightFlush;
        FunctionPointer pFourK = this::fourOfKind;
        FunctionPointer pFullHouse = this::fullHouse;
        FunctionPointer pTreeK = this::threeOfKind;
        GameHandlers.sortHand(hand);
        
        
    }
    public boolean straight(ArrayList<Card> hand) {
        int[] v = new int[hand.size()];
        for (int i = 0; i < v.length; i++) {
            v[i] = hand.get(i).getValue();
        }
        
        if (v[0] == 13 && v[1] == 12 && v[2] == 11 && v[3] == 10 && v[4] == 1) { return true; }
        for (int i = 1; i < v.length; i++) {
            if (v[i - 1] != v[i] + 1) { return false; }
        }
        return true;
    }
    public boolean flush(ArrayList<Card> hand) {
        boolean r = false;
        for (int i = 1; i < hand.size(); i++) {
            if (hand.get(i -1).getSuit().compareTo(hand.get(i).getSuit()) == 0) {
                r = true;
            } else {r = false; break;}
        }
        return r;
    }
    public boolean straightFlush(ArrayList<Card> hand) {
        boolean r = false;
        for (int i = 1; i < hand.size(); i++) {
            if (hand.get(i -1).getValue() == hand.get(i).getValue() + 1 && hand.get(i -1).getSuit().compareTo(hand.get(i).getSuit()) == 0) {
                r = true;
            } else {r = false; break;}
        }
        return r;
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
}
