package Unit4Stacks;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<Integer> s;
		s = new Stack<Integer>();
		s.push(88);
		s.push(23);
		s.push(11);
		System.out.println(s);

		//use pop to remove, remove also returns the value
		//System.out.println(s.pop());
		
		//use peek to see what the current top element is
		System.out.println(s.peek());
		//How do I empty the stack?
	

		while (s.isEmpty() != true) {
			s.pop();

			
		}
		System.out.println(s);
		//How do I access an element that is not on top?
		Stack<Integer> one = new Stack<Integer>();
		one.push(88);
		one.push(23);
		one.push(11);
		
		one.pop();
		System.out.print(one.peek());

	}
	
}
