package Unit4Stacks.SHUFFLE;

import java.util.*;

public class Deck {
    Stack<Card> deck;

    public Deck() {
        deck = new Stack<>();
        loadDeck();
    }

    public Stack<Card> getDeck() {
        return deck;
    }

   // Load the stack with 52 cards in order
    public void loadDeck() {
        for (int suit = 1; suit <= 4; suit++) {


            for (int value = 2; value <= 14; value++) 
                deck.push(new Card(suit, value));
            
        }
    }

    // Print the stack - for uniformity,
    // make 13 rows in four columns, filling
    // in each row from left to right
    public String toString() {
        Stack<Card> t= (Stack<Card>) deck.clone();
    	String out = "";
        for (int i = 0; i < deck.size(); i++) {
            out += t.pop().toString();
            if ((i + 1) % 4 == 0) 
                out += "\n";
            else 
                out += " ";
            
        }
        return out;
    }

    // Return and remove the top card
    public Card deal() {
         if (deck.isEmpty()) {
            return null;
        }
        return deck.pop();
    
    }

    // Take the top half of the deck (26 cards) and alternate card by card with
    // the bottom half
    public void bridgeShuffle() {
        Stack<Card> top = new Stack<>();
        Stack<Card> bot = new Stack<>();
        int mid = deck.size() / 2;
        for (int i = 0; i < mid; i++) 
            bot.push(deck.pop());
        while (!deck.isEmpty()) 
            top.push(deck.pop());

        while (!bot.isEmpty() || !top.isEmpty()) {
            if (!top.isEmpty()) deck.push(top.pop());
            if (!bot.isEmpty()) deck.push(bot.pop());
        }

    
    }

    // Split the deck at a random spot making a new stack of cards with everything up to that spot.
    // Place the remaining cards in a second new stack and place it on top of the first stack to restore the deck.
    // You can use a similar approach to bridge except you would use a random spot rather than the midpoint.
    public void cut() {
    Random ra = new Random();
        int mid = ra.nextInt(deck.size());
        Stack<Card> top = new Stack<>();
        Stack<Card> bot = new Stack<>();

        for (int i = 0; i < mid; i++) 
            bot.push(deck.pop());
        
        while (!deck.isEmpty()) 
            top.push(deck.pop());
        

        
        while (!bot.isEmpty()) 
            if (!bot.isEmpty()) deck.push(bot.pop());
        
        
        while (!top.isEmpty()) 
            if (!top.isEmpty()) deck.push(top.pop());
        
    }

    // Complete a bridge shuffle and then cut the deck. Repeat 7 times
    public void completeShuffle() {
      for (int i = 0; i < 7; i++) {
            bridgeShuffle();
            cut();
        }
    }

    // Reverse the order of the cards in the deck
    public void reverse() {
         Stack<Card> rev = reverse(deck);
        deck.clear();
        deck.addAll(rev);
    }

    // Given a Stack of cards as an explicit parameter,
    // reverse the order of the cards in the deck
    // Trust me you want this so that you can create the reverse without changing the original
    public Stack<Card> reverse(Stack<Card> x) {
          Stack<Card> rev = new Stack<>();
        while (!x.isEmpty()) {
            rev.push(x.pop());
        }
        return rev;
        
    }

    // Combine two decks, one calling the method as the implicit parameter, 
    // the other as the explicit parameter
    // Place explicit onto implicit
    public void combineDecks(Stack<Card> other) {
    while (!other.isEmpty()) {
            deck.push(other.pop());
        }
    }

    }
