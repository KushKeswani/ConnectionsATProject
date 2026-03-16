package Unit5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;
import java.util.Stack;

public class QueueMethods {

	// Returns a new queue that is the clone of one.
	public static Queue<String> clone(Queue<String> one) {
		Queue<String> clone = new LinkedList<String>();
		clone.addAll(one);
		return clone;
	}

	
	public static Queue<String> reverse(Queue<String> x) {
		Queue<String> reverse = new LinkedList<String>();
		Stack<String> stack = new Stack<String>();
		Queue<String> temp = new LinkedList<String>();
		
		while (!x.isEmpty()) {
			String element = x.remove();
			stack.push(element);
			temp.add(element);
		}
		
		while (!temp.isEmpty()) {
			x.add(temp.remove());
		}
		
		while (!stack.isEmpty()) {
			reverse.add(stack.pop());
		}
		return reverse;
	}

	public static Queue<String> alternate(Queue<String> one, Queue<String> two) {
		Queue<String> alternate = new LinkedList<String>();
		Queue<String> tempOne = new LinkedList<String>();
		Queue<String> tempTwo = new LinkedList<String>();
		
		while (!one.isEmpty() || !two.isEmpty()) {
			if (!one.isEmpty()) {
				String element = one.remove();
				alternate.add(element);
				tempOne.add(element);
			}
			if (!two.isEmpty()) {
				String element = two.remove();
				alternate.add(element);
				tempTwo.add(element);
			}
		}
		
		while (!tempOne.isEmpty()) {
			one.add(tempOne.remove());
		}
		while (!tempTwo.isEmpty()) {
			two.add(tempTwo.remove());
		}
		
		return alternate;
	}

	// add Queue y to the end of Queue x+
	public static Queue<String> append(Queue<String> x, Queue<String> y) {
		Queue<String> yCopy = new LinkedList<String>();
		yCopy.addAll(y);
		
		while (!yCopy.isEmpty()) {
			x.add(yCopy.remove());
		}
		
		return x;
	}

	public static boolean isPalindrome(Queue<String> x) {
		Queue<String> original = clone(x);
		Queue<String> reversed = reverse(original);
		
		boolean result = true;
		Queue<String> temp = new LinkedList<String>();
		
		while (!original.isEmpty() && !reversed.isEmpty()) {
			String orig = original.remove();
			String rev = reversed.remove();
			temp.add(orig);
			if (!orig.equals(rev)) {
				result = false;
			}
		}
		
		if (!original.isEmpty() || !reversed.isEmpty()) {
			result = false;
		}
		
		return result;
	}

	public static boolean isAlphabetical(Queue<String> x) {
		Queue<String> temp = new LinkedList<String>();
		boolean isAlpha = true;
		if (x.isEmpty()) {
			return true;
		}
		String previous = x.remove();
		temp.add(previous);
		while (!x.isEmpty()) {
			String current = x.remove();
			temp.add(current);
			if (previous.compareTo(current) > 0) {
				isAlpha = false;
			}
			previous = current;
		}
		while (!temp.isEmpty()) {
			x.add(temp.remove());
		}
		return isAlpha;
	}

	
	public static double getAverage(Queue<Integer> one) {
		double sum = 0;
		int count = 0;
		Queue<Integer> temp = new LinkedList<Integer>();
		while (!one.isEmpty()) {
			int element = one.remove();
			sum += element;
			count++;
			temp.add(element);
		}
		while (!temp.isEmpty()) {
			one.add(temp.remove());
		}
		return sum / count;
	}

	public static String generateBinary(int n) {
		Queue<String> queue = new LinkedList<String>();
		queue.offer("1");
		String result = "";
		
		for (int i = 0; i < n; i++) {
			String front = queue.poll();
			result += front + " ";
			queue.offer(front + "0");
			queue.offer(front + "1");
		}
		
		return result.trim();
	}

	public static int getTapPosition(int count) {
		Queue<Integer> queue = new LinkedList<Integer>();
		for (int i = 1; i <= count; i++) {
			queue.offer(i);
		}
		
		while (queue.size() > 1) {
			queue.offer(queue.poll());
			queue.offer(queue.poll());
			queue.offer(queue.poll());
			queue.poll();
		}
		
		return queue.poll();
	}

	public static void main(String[] args) {
		Queue<String> q1 = new LinkedList<String>();
		q1.add("A"); q1.add("B"); q1.add("C");
		System.out.println("Clone: " + clone(q1) + ", Original: " + q1);
		
		Queue<String> q2 = new LinkedList<String>();
		q2.add("A"); q2.add("B"); q2.add("C");
		System.out.println("Reverse: " + reverse(q2) + ", Original: " + q2);
		
		Queue<String> q3 = new LinkedList<String>();
		q3.add("A"); q3.add("B"); q3.add("C");
		Queue<String> q4 = new LinkedList<String>();
		q4.add("1"); q4.add("2");
		System.out.println("Alternate: " + alternate(q3, q4) + ", Originals: " + q3 + ", " + q4);
		
		Queue<String> q5 = new LinkedList<String>();
		q5.add("X"); q5.add("Y");
		Queue<String> q6 = new LinkedList<String>();
		q6.add("1"); q6.add("2");
		append(q5, q6);
		System.out.println("Append: " + q5 + ", Y unchanged: " + q6);
		
		Queue<String> q7 = new LinkedList<String>();
		q7.add("A"); q7.add("B"); q7.add("A");
		System.out.println("isPalindrome [A,B,A]: " + isPalindrome(q7) + ", Original: " + q7);
		
		Queue<String> q8 = new LinkedList<String>();
		q8.add("Apple"); q8.add("Banana"); q8.add("Cherry");
		System.out.println("isAlphabetical: " + isAlphabetical(q8) + ", Original: " + q8);
		
		Queue<Integer> q9 = new LinkedList<Integer>();
		q9.add(10); q9.add(20); q9.add(30); q9.add(40);
		System.out.println("getAverage: " + getAverage(q9) + ", Original: " + q9);
		
		System.out.println("generateBinary(8): " + generateBinary(8));
		System.out.println("getTapPosition(7): " + getTapPosition(7));
	}

}
