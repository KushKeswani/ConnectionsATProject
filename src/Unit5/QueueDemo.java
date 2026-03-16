package Unit5;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
	public static void main(String args[]) {
		Queue<Integer> queue;
		queue = new LinkedList<Integer>();
		
		// //Note that add places items at the end of the array output
		// queue.add(11);
		// queue.add(7);
		// System.out.println(queue);
		// System.out.println(queue.peek());
		
		// //Remove not pop, note that you can use a print statement to display what is removed
		// System.out.println(queue.remove());
		
		// //Peek displays the element at front, the next one to be removed
		// System.out.println(queue.peek());
		// queue.remove();
		// System.out.println(queue);
		
		//How do I empty the queue?
		queue.add(4);
		queue.add(8);
		queue.add(15);
		queue.add(16);
		queue.add(23);
		queue.add(42);		
		while (!queue.isEmpty()) {
			queue.remove();
		}
		
		//How do I access an element that is not in front?
		queue.add(1);
		queue.add(2);
		queue.add(3);
		queue.add(4);
		queue.add(5);
		while (!queue.isEmpty()) {
			int n = queue.remove();
			if (n == 3) {
				queue.remove();
			} else {
				queue.add(n);
			}
		}
		System.out.println(queue);

	}
	
}
