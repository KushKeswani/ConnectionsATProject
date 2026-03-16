package Maps.Acronym;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Acronyms
{
	private Map<String,String> acronymTable;

	public Acronyms()
	{
		acronymTable = new HashMap<>();
	}

	public void putEntry(String entry)
	{
		int dash = entry.indexOf(" - ");
		if (dash != -1) {
			String acronym = entry.substring(0, dash).trim();
			String meaning = entry.substring(dash + 3).trim();
			acronymTable.put(acronym, meaning);
		}
	}

	public String convert(String sent)
	{
		Scanner chop = new Scanner(sent);
		String output = "";

		while (chop.hasNext()) {
			String word = chop.next();
			String trailing = "";
			int i = word.length() - 1;
			while (i >= 0 && !Character.isLetter(word.charAt(i))) {
				trailing = word.charAt(i) + trailing;
				i--;
			}
			String clean = word.substring(0, i + 1);
			String replacement = acronymTable.getOrDefault(clean, clean);
			output += replacement + trailing;
			if (chop.hasNext()) output += " ";
		}





		return output;
	}

	public String convertBack(String sent)
	{
		String[] words = sent.split(" ");
		String result = "";
		int i = 0;

		while (i < words.length)
		{
			String bestAcronym = null;
			int bestLength = 0;
			String bestTrailing = "";

			for (Map.Entry<String, String> entry : acronymTable.entrySet())
			{
				String[] exprWords = entry.getValue().split(" ");

				if (i + exprWords.length > words.length)
					continue;

				boolean match = true;
				String trailing = "";

				for (int j = 0; j < exprWords.length; j++)
				{
					String sentWord = words[i + j];
					String exprWord = exprWords[j];

					if (j == exprWords.length - 1)
					{
						int k = sentWord.length() - 1;
						while (k >= 0 && !Character.isLetter(sentWord.charAt(k)))
							k--;
						trailing = sentWord.substring(k + 1);
						sentWord = sentWord.substring(0, k + 1);
					}

					if (!sentWord.equalsIgnoreCase(exprWord))
					{
						match = false;
						break;
					}
				}

				if (match && exprWords.length > bestLength)
				{
					bestLength = exprWords.length;
					bestAcronym = entry.getKey();
					bestTrailing = trailing;
				}
			}

			if (bestAcronym != null)
			{
				if (!result.isEmpty()) result += " ";
				result += bestAcronym + bestTrailing;
				i += bestLength;
			}
			else
			{
				if (!result.isEmpty()) result += " ";
				result += words[i];
				i++;
			}
		}

		return result;
	}

	public String toString()
	{
		return acronymTable.toString();
	}
}