package Sets;

import java.util.Set;
import java.util.TreeSet;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class UniquesDupes
{
	public static Set<String> getUniques(String input)
	{
		Set<String> uniques = new TreeSet<String>();
		
		String[] words = input.split(" ");
		
		uniques.addAll(Arrays.asList(words));

		return uniques;
	}

	public static Set<String> getDupes(String input)
	{
		Set<String> dupes = new TreeSet<String>();
		Set<String> seen = new TreeSet<String>();
		
		String[] words = input.split(" ");
		
		List<String> list = new ArrayList<String>(Arrays.asList(words));
		
		for (String word : list)
		{
			if (seen.contains(word))
			{
				dupes.add(word);
			}
			else
			{
				seen.add(word);
			}
		}
		
		return dupes;
	}
}