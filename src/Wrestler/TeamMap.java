package Wrestler;

import java.util.HashMap;
import java.util.Map;

public class TeamMap {
	private final HashMap<Integer, TeamSet> groups;

	public TeamMap() {
		groups = new HashMap<>();
	}

	private TeamSet getOrCreateTeamSet(int weightGroup) {
		return groups.computeIfAbsent(weightGroup, k -> new TeamSet());
	}

	private void removeWrestlerFromAll(Wrestler w) {
		for (TeamSet ts : groups.values()) {
			ts.removeWrestler(w);
		}
	}

	/** Adds the wrestler to the {@link TeamSet} for their body-weight group. */
	public void addWrestler(Wrestler w) {
		removeWrestlerFromAll(w);
		int g = Wrestler.weightGroupFor(w.getWeight());
		getOrCreateTeamSet(g).addWrestler(w);
	}

	/**
	 * Moves the wrestler to {@code newGroup} if allowed: cannot move to a group
	 * index lower than {@link Wrestler#weightGroupFor(int)} for their current weight.
	 */
	public void changeWeightGroup(Wrestler w, int newGroup) {
		int minGroup = Wrestler.weightGroupFor(w.getWeight());
		if (newGroup < minGroup) {
			return;
		}
		removeWrestlerFromAll(w);
		getOrCreateTeamSet(newGroup).addWrestler(w);
	}

	/** Updates weight and reassigns the wrestler to the correct weight group. */
	public void changeWeight(Wrestler w, int newWeight) {
		removeWrestlerFromAll(w);
		w.setWeight(newWeight);
		getOrCreateTeamSet(Wrestler.weightGroupFor(newWeight)).addWrestler(w);
	}

	/** Returns the weight group index containing this wrestler, or -1 if not found. */
	public int getWeightGroup(Wrestler w) {
		for (Map.Entry<Integer, TeamSet> e : groups.entrySet()) {
			if (e.getValue().containsWrestler(w)) {
				return e.getKey();
			}
		}
		return -1;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (int g = 0; g <= 9; g++) {
			TeamSet ts = groups.get(g);
			if (ts != null && !ts.isEmpty()) {
				sb.append("Group ").append(g).append(": ").append(ts).append("\n");
			}
		}
		return sb.toString();
	}
}
