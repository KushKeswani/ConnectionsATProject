package Unit5;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * A queue as a circular array.
 */
public class CircularArrayQueue<E>  {

	private int front; // the index # of the element in the front of the line
	private int end; // the index # where the next element will be added
	private int queueSize; // # of elements in queue. Changes when we offer or poll
	private E[] data; 

	/**
	 * Constructs a CircularArrayQueue object.
	 * 
	 * @param capacity the size of the array container
	 */
	public CircularArrayQueue(int capacity) {

		data = (E[]) new Object[capacity];
		front = 0;
		end = 0;
		queueSize = 0;
	}

	/**
	 * Adds an item to the end of the queue. Change the end index.
	 * 
	 * @param x the item to add.
	 * 
	 * if the array is full, call the resize() method the doubly the
	 * capacity of the array and rearrange the elements in the new array.
	 */
	public boolean offer(E x) {
		if (queueSize == data.length) {
			resize();
		}
		data[end] = x;
		end = (end + 1) % data.length;
		queueSize++;
		return true;
	}

	
	/**
	 * Helper method to use when adding to a full array Double the size of the
	 * array. Change front and end to rearrange the elements so that the front is at
	 * the zero element and all other elements remain in order.
	 */

	private void resize() {
		int newCapacity = data.length * 2;
		E[] newData = (E[]) new Object[newCapacity];
		for (int i = 0; i < queueSize; i++) {
			newData[i] = data[(front + i) % data.length];
		}
		data = newData;
		front = 0;
		end = queueSize;
	}

	/**
	 * Test if the queue is logically empty.
	 * 
	 * @return true if empty, false otherwise.
	 */
	public boolean isEmpty() {
		return (queueSize == 0);
	}




/**
	 * Removes an item from the front of the queue. change the front index
	 * 
	 * @return the removed item
	 * 
	 * throw a NoSuchElementException if queue has no elements
	 */
	public E poll() {
		if (!isEmpty()) {
			E result = data[front];
			data[front] = null; 
			front = (front + 1) % data.length;
			queueSize--;
			return result;
		}	
	
	throw new NoSuchElementException();
	}

	/**
	 * @return the element from the front of the queue.
	 * 
	 * throw a NoSuchElementException if queue has no elements
	 */
	public E peek() {
		if (!isEmpty()) {
			return data[front];
		}
		throw new NoSuchElementException();
	}


	/**
	 * Gets the number of items in the queue.
	 * 
	 * @return the size
	 */
	public int size() {
		return queueSize;
			}
	
	/**
	 * @return a String representation of the queue similar to Java�s toString
	 */
	public String toString() {
		String result = "[";
		for (int i = 0; i < queueSize; i++) {
			if (i > 0) {
				result += ", ";
			}
			result += data[(front + i) % data.length];
		}
		result += "]";
		return result;
	}

	/**
	 * Helper method for troubleshooting. Use this to ensure that the array is
	 * functioning circularly.
	 * 
	 * @return a String representation of the contents of the array
	 */

	public String toString2() {
		String result = "";
		for (int i = 0; i < data.length; i++) {
			if (i > 0) {
				result += ", ";
			}
			result += data[i];
		}
		return result;
	}

	
	public String arrayOutput() {
		return "[" + toString2() + "]";
	}

	



	public static void main(String[] args) {
		CircularArrayQueue<Integer> a = new CircularArrayQueue<Integer>(10);
		a.offer(1);
		a.offer(2);
		a.offer(3);
		a.offer(4);
		a.offer(5);
		a.offer(6);
		a.offer(7);
		a.offer(8);
		a.offer(9);
		printState(a);

		System.out.println("NEXT: " + a.poll());
		System.out.println("NEXT: " + a.poll());
		System.out.println("NEXT: " + a.poll());
		printState(a);
		System.out.println();

		a.offer(10);
		printState(a);
		System.out.println();

		a.offer(11);
		printState(a);
		System.out.println();

		a.offer(12);
		printState(a);
		System.out.println("NEXT: " + a.poll());
		printState(a);
		System.out.println();

		a.offer(13);
		printState(a);
		System.out.println();
		System.out.println();

		a.offer(14);
		printState(a);
		System.out.println();

		System.out.println("*Note that when I resize I copy elements over in the order of the queue");
		a.offer(15);
		printState(a);
		System.out.println();

		System.out.println("NEXT: " + a.poll());
		printState(a);
	}

	private static void printState(CircularArrayQueue<Integer> q) {
		System.out.println("Array output: " + q.arrayOutput());
		System.out.println("Queue output: " + q.toString());
	}

}
