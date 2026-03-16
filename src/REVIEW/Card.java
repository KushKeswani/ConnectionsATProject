package REVIEW;
import java.util.ArrayList;

public class Card {
    // Suit constants
    public static final int SPADES = 0;
    public static final int HEARTS = 1;
    public static final int DIAMONDS = 2;
    public static final int CLUBS = 3;

    private final int rank;
    private final int suit;

    public Card(int rank, int suit) {
        if (rank < 2 || rank > 14) throw new IllegalArgumentException("rank 2..14");
        if (suit < 0 || suit > 3) throw new IllegalArgumentException("suit 0..3");
        this.rank = rank;
        this.suit = suit;
    }

    public int getRank() { return rank; }
    public int getSuit() { return suit; }

    public String rankLabel() {
        if (rank <= 10) return String.valueOf(rank);
        String faces = "JQKA"; // Face cards
        return String.valueOf(faces.charAt(rank - 11));
    }

    public String suitSymbol() {
        String[] symbols = {"\u2660", "\u2665", "\u2666", "\u2663"};
        if (suit >= 0 && suit < symbols.length) {
            return symbols[suit];
        } else {
            return "?"; // Unknown suit
        }
    }

    @Override
    public String toString() {
        return rankLabel() + suitSymbol();
    }

    public static ArrayList<Card> newStandard52() {
        ArrayList<Card> deck = new ArrayList<>(52);
        for (int s = 0; s < 4; s++) { // Suit loop
            for (int r = 2; r <= 14; r++) { // Rank loop
                deck.add(new Card(r, s));
            }
        }
        return deck;
    }
}
