package Unit4Stacks.SHUFFLE;

public class DeckTester{
public static void main(String[] args) {
      	
  		Deck a = new Deck();
  		Deck b = new Deck();
  		
  		System.out.println("Display A after DECK CONSTRUCTION \n" + a + "\n\n");
  		
  		b.reverse();
  		System.out.println("Display B after REVERSE \n" + b + "\n\n");
  		
  		
  		a.bridgeShuffle();
  		System.out.println("Display A after BRIDGE SHUFFLE \n" + a + "\n\n");
  		
  		a.cut();
  		System.out.println("Display A after CUT \n" + a + "\n\n");
  		
  		a.completeShuffle();
  		System.out.println("Display A after COMPLETE SHUFFLE \n" + a + "\n\n");
  		
  		a.combineDecks(b.deck);
  		System.out.println("Display after COMBINE DECK \n" + a + "\n\n");
  		
  		System.out.println("Display TOP CARD \n" + a.deal() + "\n\n");  		
	
  		}
}
