package Unit5.LiverTransplant;

import java.util.ArrayList;


public class LiverTransplantQueue implements PriorityQueue {

	private ArrayList<Object> list;

	public LiverTransplantQueue() {
		list = new ArrayList<>();
	}

	public boolean isEmpty() {
		return list.isEmpty();
	}

	public void add(Object x) {
		list.add(x);
	}

	public Object poll() {
		if (list.isEmpty()) {
			return null;
		}
		int indexOfMin = minPriority();
		return list.remove(indexOfMin);
	}

	public Object peek() {
		if (list.isEmpty()) {
			return null;
		}
		int indexOfMin = minPriority();
		return list.get(indexOfMin);
	}

	public int size() {
		return list.size();
	}

	
	private int minPriority() {
		int bestIndex = 0;
		Patient best = (Patient) list.get(0);
		for (int i = 1; i < list.size(); i++) {
			Patient p = (Patient) list.get(i);
			if (p.hasHigherPriorityThan(best)) {
				best = p;
				bestIndex = i;
			}
		}
		return bestIndex;
	}

	public String toString() {
		return list.toString();
	}

	public static void main(String[] args) {
		LiverTransplantQueue pq = new LiverTransplantQueue();
		pq.add(new Patient("Smith", 45, 100, 30));
		pq.add(new Patient("Chen", 32, 50, 60));
		pq.add(new Patient("Jones", 45, 100, 90));
		pq.add(new Patient("Wong", 60, 25, 20));
		pq.add(new Patient("Gupta", 32, 50, 45));
		pq.add(new Patient("Garcia", 28, 200, 15));
		pq.add(new Patient("Brown", 45, 80, 30));
		System.out.println("The list is");
		System.out.println(pq);
		while (pq.size() > 0) {
			System.out.println("The next patient for the liver transplant is");
			System.out.println(pq.poll());
		}
	}
}
