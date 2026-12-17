import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class Deck {
    private ArrayList<Card> cards;

    private static final List<String> SUITS = List.of("Hearts", "Clubs", "Diamonds", "Spades");

    public ArrayList<Card> getCards() {
        return cards;
    }

    public Deck() {
        this.cards = new ArrayList<Card>(52);
        for (int value = 1; value <= 13; value++) {
            for (String suit : SUITS) {
                cards.add(new Card(value, suit));
            }
        }
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Card card : cards) {
            sb.append(card.toString()).append("\n");
        }
        return sb.toString();
    }

    public void shuffle() {
        for (int i = cards.size() - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            Card temp = cards.get(i);
            cards.set(i, cards.get(j));
            cards.set(j, temp);
        }
    }

    public void sort() {
        cards.sort(Comparator.comparing(Card::getSuit)
                        .thenComparing(Card::getValue));
    }

    public ArrayList<Card> deal(int n) {
        if (n > cards.size()) {
            throw new IllegalArgumentException("Not enough cards in the deck.");
        }
        ArrayList<Card> dealtCards = new ArrayList<>(cards.subList(0, n));
        cards.removeAll(dealtCards);
        
        return dealtCards;
    }

    public void removeCards(ArrayList<Card> cardList) {
        cards.removeAll(cardList);
    }

}
