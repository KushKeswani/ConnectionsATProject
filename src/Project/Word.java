package Project;

public class Word
{
	private String theValue;

	public Word(String value)
	{
		theValue = value;
	}

	public String getValue()
	{
		return theValue;
	}

	public boolean equals(Object obj)
	{
		if (!(obj instanceof Word)) {
			return false;
		}
		Word other = (Word) obj;
		return theValue.equals(other.theValue);
	}

	// Part 2: weight each char by its 1-based index, sum, then mod 10 (so position matters)
	public int hashCode()
	{
		int sum = 0;
		for (int i = 0; i < theValue.length(); i++) {
			sum += theValue.charAt(i) * (i + 1);
		}
		return Math.floorMod(sum, 10);
	}

	public String toString()
	{
		return theValue;
	}
}
