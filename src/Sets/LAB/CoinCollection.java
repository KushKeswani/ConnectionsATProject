package Sets.LAB;

import java.util.Collection;

public class CoinCollection {
	private MySet<Coin> coins;

	public CoinCollection(Collection<Coin> coinsToAdd) {
		coins = new MySet<>();
		if (coinsToAdd != null) {
			for (Coin c : coinsToAdd) {
				coins.add(c);
			}
		}
	}

	
	public String toString() {
		String result = "COIN COLLECTION CONTENTS\n";
		for (int i = 0; i < coins.size(); i++) {
			result += coins.get(i) + "\n";
		}
		return result;
	}
}
