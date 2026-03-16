package Unit5;

import java.util.LinkedList;

public class LLQueue implements MyQueue{
	LinkedList<Integer> myList= new LinkedList<Integer>();
	
	
	public boolean offer(Object o) {
		return myList.add((Integer)o);
	}
	
	public Integer poll() {
		if (myList.isEmpty()) {
			return null;
		}
		return myList.removeFirst();
	}
	
	public Integer peek() {
		if (myList.isEmpty()) {
			return null;
		}
		return myList.getFirst();
	}
	
	public boolean isEmpty() {
		return myList.isEmpty();
	}
	
	public String toString() {
		return myList.toString();
	}
	
	/*
	Adds q to the end of the current queue. Make sure q is not cleared
	*/
	public void append(LLQueue q)
	{
		for (int k = 0; k < q.myList.size(); k++) {
			myList.add(q.myList.get(k));
		}

	
	
	}
	
	/* 
	 * Inserts q to the current queue alternately.
	*  Make sure q is not cleared
	*  Be sure to return a new copy of the resulting queue and avoid duplicate references
	*/
	public LLQueue alternate(LLQueue q)
	{
		LLQueue result = new LLQueue();
		int size1 = myList.size();
		int size2 = q.myList.size();
		int minSize = Math.min(size1, size2);
		for (int k = 0; k < minSize; k++) {
			result.offer(myList.get(k));
			result.offer(q.myList.get(k));
		}
		if (size1 > size2) {
			for (int k = minSize; k < size1; k++) {
				result.offer(myList.get(k));
			}
		} else {
			for (int k = minSize; k < size2; k++) {
				result.offer(q.myList.get(k));
			}
		}
		return result;
	}
	
	

	public static void main(String[] args) {
		LLQueue queue = new LLQueue();
		for (int k = 1; k <= 5; k++)
			queue.offer(k);
		
		LLQueue queue2 = new LLQueue();
		for (int k = 11; k <= 15; k++)
			queue2.offer(k);
		
		LLQueue queue3 = new LLQueue();
		for (int k = 21; k <= 27; k++)
			queue3.offer(k);
		
		queue.append(queue3);
		System.out.println(queue);
		while (!(queue.isEmpty())) {
			System.out.print(queue.poll() + " ");
		}
		
		LLQueue queue4 = queue3.alternate(queue2);
		System.out.println("Alternate");
		System.out.println(queue4);
		LLQueue queue5 = queue3.alternate(queue4);
		System.out.println("Alternate");
		System.out.println(queue5);
		}
}
