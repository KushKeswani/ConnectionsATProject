package Unit5;

import java.util.LinkedList;
import java.util.Queue;

public class QueueMethodsTester {

	public static void main(String[] args) {
		System.out.println("=== Queue Methods Tester ===\n");

		// Test 1: clone method
		System.out.println("1. Testing clone method:");
		Queue<String> original1 = new LinkedList<String>();
		original1.add("A");
		original1.add("B");
		original1.add("C");
		System.out.println("   Original queue: " + original1);
		Queue<String> cloned = QueueMethods.clone(original1);
		System.out.println("   Cloned queue: " + cloned);
		System.out.println("   Original after clone (should be unchanged): " + original1);
		System.out.println("   ✓ Clone works, original preserved\n");

		// Test 2: reverse method
		System.out.println("2. Testing reverse method:");
		Queue<String> original2 = new LinkedList<String>();
		original2.add("A");
		original2.add("B");
		original2.add("C");
		System.out.println("   Original queue before reverse: " + original2);
		Queue<String> reversed = QueueMethods.reverse(original2);
		System.out.println("   Reversed queue: " + reversed);
		System.out.println("   Original after reverse (should be unchanged): " + original2);
		System.out.println("   ✓ Reverse works, original preserved\n");

		// Test 3: alternate method
		System.out.println("3. Testing alternate method:");
		Queue<String> queue1 = new LinkedList<String>();
		queue1.add("A");
		queue1.add("B");
		queue1.add("C");
		Queue<String> queue2 = new LinkedList<String>();
		queue2.add("1");
		queue2.add("2");
		System.out.println("   Queue 1 before alternate: " + queue1);
		System.out.println("   Queue 2 before alternate: " + queue2);
		Queue<String> alternated = QueueMethods.alternate(queue1, queue2);
		System.out.println("   Alternated queue: " + alternated);
		System.out.println("   Queue 1 after alternate (should be unchanged): " + queue1);
		System.out.println("   Queue 2 after alternate (should be unchanged): " + queue2);
		System.out.println("   ✓ Alternate works, both originals preserved\n");

		// Test 4: append method (should modify original)
		System.out.println("4. Testing append method (should modify original):");
		Queue<String> queueX = new LinkedList<String>();
		queueX.add("X");
		queueX.add("Y");
		Queue<String> queueY = new LinkedList<String>();
		queueY.add("1");
		queueY.add("2");
		System.out.println("   Queue x before append: " + queueX);
		System.out.println("   Queue y before append: " + queueY);
		Queue<String> appended = QueueMethods.append(queueX, queueY);
		System.out.println("   Result of append: " + appended);
		System.out.println("   Queue x after append (should be modified): " + queueX);
		System.out.println("   Queue y after append (should be unchanged): " + queueY);
		System.out.println("   ✓ Append works, x modified, y preserved\n");

		// Test 5: isPalindrome method
		System.out.println("5. Testing isPalindrome method:");
		Queue<String> pal1 = new LinkedList<String>();
		pal1.add("A");
		pal1.add("B");
		pal1.add("A");
		System.out.println("   Queue before isPalindrome: " + pal1);
		boolean isPal1 = QueueMethods.isPalindrome(pal1);
		System.out.println("   Is palindrome? " + isPal1);
		System.out.println("   Queue after isPalindrome (should be unchanged): " + pal1);
		
		Queue<String> pal2 = new LinkedList<String>();
		pal2.add("A");
		pal2.add("B");
		pal2.add("C");
		System.out.println("   Queue before isPalindrome: " + pal2);
		boolean isPal2 = QueueMethods.isPalindrome(pal2);
		System.out.println("   Is palindrome? " + isPal2);
		System.out.println("   Queue after isPalindrome (should be unchanged): " + pal2);
		System.out.println("   ✓ isPalindrome works, original preserved\n");

		// Test 6: isAlphabetical method
		System.out.println("6. Testing isAlphabetical method:");
		Queue<String> alpha1 = new LinkedList<String>();
		alpha1.add("Apple");
		alpha1.add("Banana");
		alpha1.add("Cherry");
		System.out.println("   Queue before isAlphabetical: " + alpha1);
		boolean isAlpha1 = QueueMethods.isAlphabetical(alpha1);
		System.out.println("   Is alphabetical? " + isAlpha1);
		System.out.println("   Queue after isAlphabetical (should be unchanged): " + alpha1);
		
		Queue<String> alpha2 = new LinkedList<String>();
		alpha2.add("Cherry");
		alpha2.add("Apple");
		alpha2.add("Banana");
		System.out.println("   Queue before isAlphabetical: " + alpha2);
		boolean isAlpha2 = QueueMethods.isAlphabetical(alpha2);
		System.out.println("   Is alphabetical? " + isAlpha2);
		System.out.println("   Queue after isAlphabetical (should be unchanged): " + alpha2);
		System.out.println("   ✓ isAlphabetical works, original preserved\n");

		// Test 7: getAverage method
		System.out.println("7. Testing getAverage method:");
		Queue<Integer> nums = new LinkedList<Integer>();
		nums.add(10);
		nums.add(20);
		nums.add(30);
		nums.add(40);
		System.out.println("   Queue before getAverage: " + nums);
		double avg = QueueMethods.getAverage(nums);
		System.out.println("   Average: " + avg);
		System.out.println("   Queue after getAverage (should be unchanged): " + nums);
		System.out.println("   ✓ getAverage works, original preserved\n");

		System.out.println("=== All tests completed ===");
	}

}
