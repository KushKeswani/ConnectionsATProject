package Wrestler;

import java.util.HashMap;
import java.util.Map;

public class TeamMap {
	private final HashMap<Integer, TeamSet> groups;

	public TeamMap() {
		groups = new HashMap<>();
	}

	private TeamSet getOrCreateTeamSet(int weightGroup) {
		TeamSet ts = groups.get(weightGroup);
		if (ts == null) {
			ts = new TeamSet();
			groups.put(weightGroup, ts);
		}
		return ts;
	}

	private void removeWrestlerFromAll(Wrestler w) {
		for (TeamSet ts : groups.values()) {
			ts.removeWrestler(w);
		}
	}

	public void addWrestler(Wrestler w) {
		removeWrestlerFromAll(w);
		int g = Wrestler.weightGroupFor(w.getWeight());
		getOrCreateTeamSet(g).addWrestler(w);
	}

	public void changeWeightGroup(Wrestler w, int newGroup) {
		int minGroup = Wrestler.weightGroupFor(w.getWeight());
		if (newGroup < minGroup) {
			return;
		}
		removeWrestlerFromAll(w);
		getOrCreateTeamSet(newGroup).addWrestler(w);
	}

	public void changeWeight(Wrestler w, int newWeight) {
		removeWrestlerFromAll(w);
		w.setWeight(newWeight);
		getOrCreateTeamSet(Wrestler.weightGroupFor(newWeight)).addWrestler(w);
	}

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
		String result = "";
		for (int g = 0; g <= 9; g++) {
			TeamSet ts = groups.get(g);
			if (ts != null && !ts.isEmpty()) {
				result += "Group " + g + ": " + ts + "\n";
			}
		}
		return result;
	}
}
