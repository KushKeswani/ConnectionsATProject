package Wrestler;

import java.util.HashSet;

public class TeamSet {
	private HashSet<Wrestler> wrestSet;

	public TeamSet() {
		wrestSet = new HashSet<>();
	}

	public void addWrestler(Wrestler w) {
		wrestSet.add(w);
	}

	public boolean removeWrestler(Wrestler w) {
		return wrestSet.remove(w);
	}

	public boolean containsWrestler(Wrestler w) {
		return wrestSet.contains(w);
	}

	public boolean isEmpty() {
		return wrestSet.isEmpty();
	}

	public double avgWeight() {
		if (wrestSet.isEmpty()) {
			return 0;
		}
		int sum = 0;
		for (Wrestler w : wrestSet) {
			sum += w.getWeight();
		}
		return (double) sum / wrestSet.size();
	}

	/** Wrestlers who weigh less than 120 pounds. */
	public HashSet<Wrestler> lightweight() {
		HashSet<Wrestler> light = new HashSet<>();
		for (Wrestler w : wrestSet) {
			if (w.getWeight() < 120) {
				light.add(w);
			}
		}
		return light;
	}

	/** Exposes the backing set so {@link TeamMap} can move wrestlers between groups. */
	public HashSet<Wrestler> getWrestSet() {
		return wrestSet;
	}

	@Override
	public String toString() {
		return wrestSet.toString();
	}
}
