//Name:Kush Keswani
//Project Name: DLinkedList
//Date:11/19/25



package LinkedList.Dlink;

import java.util.NoSuchElementException;

public class DLinkedList<E> implements DoubleList<E> {
	private DListNode firstNode;
	private DListNode lastNode;

	/**
	 * Construct an empty list
	 */
	public DLinkedList() {
		firstNode = null;
		lastNode = null;
	}

	public void addLast(Object o) {
		DListNode newNode = new DListNode(o, null, lastNode);
		if (lastNode == null) {
			firstNode = newNode;
		} else {
			lastNode.setNext(newNode);
		}
		lastNode = newNode;
	}

	public void addFirst(Object o) {
		DListNode newNode = new DListNode(o, firstNode, null);
		if (firstNode == null) {
			lastNode = newNode;
		} else {
			firstNode.setPrevious(newNode);
		}
		firstNode = newNode;
	}

	public void clear() {
		firstNode = null;
		lastNode = null;
	}

	public Object getLast() {
		if (lastNode == null) {
			throw new NoSuchElementException();
		}
		return lastNode.getValue();
	}

	public Object getFirst() {
		if (firstNode == null) {
			throw new NoSuchElementException();
		}
		return firstNode.getValue();
	}

	public Object removeFirst() {
		if (firstNode == null) {
			throw new NoSuchElementException();
		}
		Object value = firstNode.getValue();
		firstNode = firstNode.getNext();
		if (firstNode == null) {
			lastNode = null;
		} else {
			firstNode.setPrevious(null);
		}
		return value;
	}

	public Object removeLast() {
		if (lastNode == null) {
			throw new NoSuchElementException();
		}
		Object value = lastNode.getValue();
		lastNode = lastNode.getPrevious();
		if (lastNode == null) {
			firstNode = null;
		} else {
			lastNode.setNext(null);
		}
		return value;
	}

	public String toString() {
		String result = "[";
		DListNode current = firstNode;
		boolean first = true;
		while (current != null) {
			if (!first) {
				result += ", ";
			}
			result += current.getValue();
			first = false;
			current = current.getNext();
		}
		result += "]";
		return result;
	}

	public int size() {
		int count = 0;
		DListNode current = firstNode;
		while (current != null) {
			count++;
			current = current.getNext();
		}
		return count;
	}

	public boolean isEmpty() {
		return firstNode == null;
	}

	public boolean remove(Object o) {
		DListNode current = firstNode;
		while (current != null) {
			Object value = current.getValue();
			boolean matches = false;
			if (o == null) {
				matches = (value == null);
			} else if (value != null) {
				matches = o.equals(value);
			}
			if (matches) {
				DListNode prev = current.getPrevious();
				DListNode next = current.getNext();
				if (prev == null) {
					firstNode = next;
				} else {
					prev.setNext(next);
				}
				if (next == null) {
					lastNode = prev;
				} else {
					next.setPrevious(prev);
				}
				return true;
			}
			current = current.getNext();
		}
		return false;
	}
}

