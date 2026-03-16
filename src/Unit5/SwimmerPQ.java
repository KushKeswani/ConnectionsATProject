package Unit5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

public class SwimmerPQ {

	private PriorityQueue<Swimmer> pQueue;

	public SwimmerPQ() {
		pQueue = new PriorityQueue<>();
	}

	public void add(Swimmer obj) {
		pQueue.add(obj);
	}

	public Object getMin() {
		return pQueue.peek();
	}

	public Object removeMin() {
		return pQueue.poll();
	}

	public String getNaturalOrder() {
		PriorityQueue<Swimmer> tempQueue = new PriorityQueue<>(pQueue);
		String output = "";
		while (!tempQueue.isEmpty()) {
			if (output.length() > 0) output += "  ";
			output += tempQueue.poll().toString();
		}
		return output;
	}

	@Override
	public String toString() {
		PriorityQueue<Swimmer> tempQueue = new PriorityQueue<>(pQueue);
		String result = "[";
		boolean first = true;
		while (!tempQueue.isEmpty()) {
			if (!first) result += " , ";
			result += tempQueue.poll().toString();
			first = false;
		}
		result += "]";
		return result;
	}
	}

