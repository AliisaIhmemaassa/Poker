

public class Card {
    private int value;
    private String suit;

    public Card(int value, String suit) {
        this.value = value;
        this.suit = suit;
    }

    public int getValue() {
        return value;
    }
    public String getSuit() {
        return suit;
    }
    
    @Override
    public String toString() {
        /*String s = "";
        if (suit == "Diamonds") {s = "♦️";}
        else if (suit == "Hearts") {s = "♥️";}
        else if (suit == "Clubs") {s = "♣️";}
        else if (suit == "Spades") {s = "♠️";}*/
        return value + " of " + suit;
    }
    
}
