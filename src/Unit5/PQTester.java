package Unit5;

import java.util.Arrays;
import java.util.PriorityQueue;

public class PQTester
{
	private PriorityQueue<String> pQueue;

	public PQTester()
	{
		pQueue = new PriorityQueue<String>();
	}

	public PQTester(String list)
	{
		pQueue = new PriorityQueue<String>();
		setPQ(list);
	}

	public void setPQ(String list)
	{
		pQueue.clear();
		if (list != null && !list.trim().isEmpty()) {
			String[] words = list.trim().split("\\s+");
			for (String word : words) {
				pQueue.add(word);
			}
		}
	}
	
	public Object getMin()
	{
		return pQueue.peek();
	}
	
	public String getNaturalOrder()
	{
		String[] arr = pQueue.toArray(new String[0]);
		Arrays.sort(arr);
		return String.join(" ", arr);
	}

	public String toString()
	{
		return pQueue.toString();
	}
}