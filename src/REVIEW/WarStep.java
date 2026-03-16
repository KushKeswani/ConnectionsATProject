//Name: Kush Keswani
//Project Name: Create Custom Game review project 
//Date:9/15/2025
//Project Description: Create war card game with objects and arrays and meathods 

package REVIEW;
import java.util.ArrayList;
import java.util.Scanner;

public class WarStep {
    
    private static int totalRounds = 0;
    private static int totalWars = 0;
    private static boolean gameQuit = false;
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== WAR CARD GAME ===");
        System.out.println("Higher card wins. Ties = WAR!");
        System.out.println("Press ENTER for each round\n");
        
        System.out.print("Enter your name: ");
        String playerName = input.nextLine().trim();
        if (playerName.isEmpty()) {
            playerName = "Player";
        }
        
        ArrayList<Card> deck = createDeck();
        shuffleDeck(deck);
        
        ArrayList<Card> player1 = new ArrayList<>();
        ArrayList<Card> player2 = new ArrayList<>();
        dealCards(deck, player1, player2);
        
        System.out.println("Press ENTER to start...\n");
        input.nextLine();
        
        while (!player1.isEmpty() && !player2.isEmpty() && totalRounds < 1000 && !gameQuit) {
            totalRounds++;
            playRound(player1, player2, playerName, input);
        }
        
        displayGameResults(player1, player2, playerName);
        
        input.close();
    }
    //create the deck
    public static ArrayList<Card> createDeck() {
        return Card.newStandard52();
    }
    //shuffle the deck
    public static void shuffleDeck(ArrayList<Card> deck) {
        for (int i = deck.size() - 1; i > 0; i--) {
            int j = (int)(Math.random() * (i + 1));
            Card temp = deck.get(i);
            deck.set(i, deck.get(j));
            deck.set(j, temp);
        }
    }
    //deal cards to player 1 and player 2
    public static void dealCards(ArrayList<Card> deck, ArrayList<Card> player1, ArrayList<Card> player2) {
        for (int i = 0; i < deck.size(); i++) {
            if (i % 2 == 0) {
                player1.add(deck.get(i));
            } else {
                player2.add(deck.get(i));
            }
        }
    }
    
    public static void playRound(ArrayList<Card> player1, ArrayList<Card> player2, String playerName, Scanner input) {
        if (player1.isEmpty() || player2.isEmpty()) return;
        
        Card card1 = player1.remove(0);
        Card card2 = player2.remove(0);
        
        System.out.println("\nRound " + totalRounds + ": " + playerName + " " + formatCard(card1) + " vs Computer " + formatCard(card2));
        
        ArrayList<Card> pot = new ArrayList<>();
        pot.add(card1);
        pot.add(card2);
        
        int comparison = compareCards(card1, card2);
        
        if (comparison > 0) {
            player1.addAll(pot);
            System.out.println(playerName + " wins!");
        } else if (comparison < 0) {
            player2.addAll(pot);
            System.out.println("Computer wins!");
        } else {
            System.out.println("WAR!");
            playWar(player1, player2, pot, playerName, input);
        }
        System.out.println();
        
        // Pause between rounds
        System.out.print("Continue? (y/n): ");
        String response = input.nextLine().trim();
        if (response.equalsIgnoreCase("n")) {
            System.out.println("Game quit by player.");
            gameQuit = true;
            return;
        }
    }
    //play war
    public static void playWar(ArrayList<Card> player1, ArrayList<Card> player2, ArrayList<Card> pot, String playerName, Scanner input) {
        totalWars++;
        //if player 1 or player 2 has less than 4 cards, then the player with the most cards gets all the cards
        if (player1.size() < 4 || player2.size() < 4) {
            if (player1.size() < 4) {
                player2.addAll(player1);
                player1.clear();
            } else {
                player1.addAll(player2);
                player2.clear();
            }
            return;
        }
        
        System.out.print("Continue war? (y/n): ");
        String warResponse = input.nextLine().trim();
        if (warResponse.equalsIgnoreCase("n")) {
            System.out.println("Game quit by player.");
            gameQuit = true;
            return;
        }
        
        //add 3 cards to the pot
        for (int i = 0; i < 3; i++) {
            pot.add(player1.remove(0));
            pot.add(player2.remove(0));
        }
        
        Card warCard1 = player1.remove(0);
        Card warCard2 = player2.remove(0);
        pot.add(warCard1);
        pot.add(warCard2);
        
        System.out.println("War: " + playerName + " " + formatCard(warCard1) + " vs Computer " + formatCard(warCard2));
        
        int warComparison = compareCards(warCard1, warCard2);
        
        if (warComparison > 0) {
            player1.addAll(pot);
            System.out.println(playerName + " wins war!");
        } else if (warComparison < 0) {
            player2.addAll(pot);
            System.out.println("Computer wins war!");
        } else {
            playWar(player1, player2, pot, playerName, input);
        }
    }
    //compare cards
    public static int compareCards(Card card1, Card card2) {
        return Integer.compare(card1.getRank(), card2.getRank());
    }
    //format card
    public static String formatCard(Card card) {
        String cardStr = card.toString();
        if (cardStr.length() == 2) {
            cardStr = " " + cardStr;
        }
        return cardStr;
    }
    //display game results
    public static void displayGameResults(ArrayList<Card> player1, ArrayList<Card> player2, String playerName) {
        System.out.println("\n=== GAME OVER ===");
        
        if (player1.isEmpty()) {
            System.out.println("Computer wins!");
        } else if (player2.isEmpty()) {
            System.out.println(playerName + " wins!");
        } else {
            System.out.println("Game ended - too many rounds");
        }
        
        System.out.println("Rounds: " + totalRounds + " | Wars: " + totalWars);
    }
}
