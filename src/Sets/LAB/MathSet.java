package Sets.LAB;

public class MathSet
{
	private MySet<Integer> one;
	private MySet<Integer> two;

	public MathSet()
	{
		one = new MySet<>();
		two = new MySet<>();
	}

	public MathSet(String o, String t)
	{
		one = parseSet(o);
		two = parseSet(t);
	}

	private MySet<Integer> parseSet(String s)
	{
		MySet<Integer> set = new MySet<>();
		if (s == null || s.trim().isEmpty())
			return set;
		String[] parts = s.trim().split("\\s+");
		for (String part : parts)
		{
			if (part.matches("-?\\d+"))
				set.add(Integer.parseInt(part));
		}
		return set;
	}

	public MySet<Integer> union()
	{
		MySet<Integer> result = new MySet<>(one);
		result.addAll(two);
		return result;
	}

	public MySet<Integer> intersection()
	{
		MySet<Integer> result = new MySet<>(one);
		result.retainAll(two);
		return result;
	}

	public MySet<Integer> differenceAMinusB()
	{
		MySet<Integer> result = new MySet<>(one);
		result.removeAll(two);
		return result;
	}

	public MySet<Integer> differenceBMinusA()
	{
		MySet<Integer> result = new MySet<>(two);
		result.removeAll(one);
		return result;
	}

	public MySet<Integer> symmetricDifference()
	{
		MySet<Integer> result = union();
		result.removeAll(intersection());
		return result;
	}

	public String toString()
	{
		return "Set one " + one + "\n" + "Set two " + two + "\n";
	}
}
