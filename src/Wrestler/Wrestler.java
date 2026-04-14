package Wrestler;

import java.util.Objects;

public class Wrestler {
	private String name;
	private int weight;

	public Wrestler(String theName, int theWeight) {
		name = theName;
		weight = theWeight;
	}

	public String getName() {
		return name;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int newWeight) {
		weight = newWeight;
	}

	public static int weightGroupFor(int w) {
		if (w < 100) {
			return 0;
		}
		if (w >= 200) {
			return 9;
		}
		return (w - 100) / 10;
	}


	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Wrestler wrestler = (Wrestler) o;
		return weight == wrestler.weight && Objects.equals(name, wrestler.name);
	}


	public int hashCode() {
		return Objects.hash(name, weight);
	}

	
	public String toString() {
		return "[" + name + ", " + weight + "]";
	}
}
