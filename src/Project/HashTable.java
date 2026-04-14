package Project;

import java.util.LinkedList;

public class HashTable
{
	private LinkedList[] table;

	public HashTable()
	{
		table = new LinkedList[10];
		for (int i = 0; i < table.length; i++) {
			table[i] = new LinkedList();
		}
	}

	public void add(Word w)
	{
		int index = w.hashCode();
		LinkedList bucket = table[index];
		if (!bucket.contains(w)) {
			bucket.add(w);
		}
	}

	public String toString()
	{
		String output = "HASHTABLE\n";
		for (int i = 0; i < table.length; i++) {
			output += "bucket " + i;
			LinkedList bucket = table[i];
			for (int j = 0; j < bucket.size(); j++) {
				output += " " + bucket.get(j).toString();
			}
			output += "\n";
		}
		return output;
	}
}
