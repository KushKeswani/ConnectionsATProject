package Sets.LAB;

public class Coin {
	private int year;
	private String denomination;

	public Coin(int year, String denomination) {
		this.year = year;
		this.denomination = denomination;
	}

	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Coin other = (Coin) o;
		return denomination.equals(other.denomination)
				&& getDecade() == other.getDecade();
	}



	private int getDecade() {
		return year / 10 * 10;
	}

	public String toString() {
		return year + ", " + denomination;
	}
}
