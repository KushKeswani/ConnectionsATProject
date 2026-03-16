package LinkedList.Dlink;

public class DLinkedListTester {
	public static void main(String[] args) {
		DLinkedList<Integer> list = new DLinkedList<>();

		System.out.println("Start: " + list + " size=" + list.size());

		list.addFirst(2);
		System.out.println("After addFirst(2): " + list);

		list.addFirst(1);
		System.out.println("After addFirst(1): " + list);

		list.addLast(3);
		System.out.println("After addLast(3): " + list);

		list.addLast(4);
		System.out.println("After addLast(4): " + list);

		System.out.println("First element: " + list.getFirst());
		System.out.println("Last element: " + list.getLast());

		System.out.println("remove(3): " + list.remove(3));
		System.out.println("List now: " + list);

		System.out.println("removeFirst(): " + list.removeFirst());
		System.out.println("List now: " + list);

	
	}
}

